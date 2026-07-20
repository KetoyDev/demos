package dev.ketoy.hoichoi.data

import dev.ketoy.hoichoi.data.tvmaze.TvEpisode
import dev.ketoy.hoichoi.data.tvmaze.TvMazeClient
import dev.ketoy.hoichoi.data.tvmaze.TvShow
import kotlinx.coroutines.sync.Mutex
import kotlinx.coroutines.sync.withLock

/**
 * Turns TVMaze data into the flat primitive-list records the KBC capability
 * layer exposes (KBC can't read host data-class fields, so every screen is fed
 * `List<String>` / `List<List<String>>` records indexed positionally).
 *
 * Record layouts (documented once, honoured by both the capabilities and the
 * KBC screens that index them):
 * - **featured**: `[imageUrl, title, meta, id]`
 * - **rail item**: `[imageUrl, title, id]`
 * - **detail info**: `[bannerUrl, title, meta, description]`
 * - **episode**: `[badge (S#E#), thumbUrl, title, duration, description]`
 * - **cast**: `[imageUrl, name, role]`
 * - **upcoming**: `[imageUrl, title, genre, description]`
 */
class HoichoiRepository(private val api: TvMazeClient) {
    private val mutex = Mutex()
    private var cachedShows: List<TvShow> = emptyList()
    private val detailCache = mutableMapOf<Int, TvShow>()

    private suspend fun shows(): List<TvShow> =
        mutex.withLock {
            if (cachedShows.isEmpty()) {
                cachedShows =
                    runCatching { api.shows(0) }
                        .getOrDefault(emptyList())
                        .filter { it.image?.medium != null }
            }
            cachedShows
        }

    private suspend fun detail(id: Int): TvShow? =
        mutex.withLock { detailCache[id] } ?: runCatching { api.showWithCast(id) }
            .getOrNull()
            ?.also { mutex.withLock { detailCache[id] = it } }

    // ── Home ────────────────────────────────────────────────────────────

    suspend fun featured(): List<String> {
        val show = shows().firstOrNull() ?: return listOf("", "hoichoi", "", "")
        return listOf(
            show.image?.original ?: show.image?.medium ?: "",
            show.name,
            metaLine(show),
            show.id.toString(),
        )
    }

    /**
     * The featured carousel: the top [FEATURED_COUNT] shows, each as the parallel
     * `[image, title, meta, id]` tuple the KBC hero pager renders per page.
     */
    suspend fun featuredList(): List<List<String>> =
        shows().take(FEATURED_COUNT).map { show ->
            listOf(
                show.image?.original ?: show.image?.medium ?: "",
                show.name,
                metaLine(show),
                show.id.toString(),
            )
        }

    /**
     * Rails as (title, shows). Each rail gets a DISTINCT slice of the catalogue so
     * no show repeats across rails (skip the featured carousel, then chunk the rest).
     */
    private suspend fun rails(): List<Pair<String, List<TvShow>>> {
        val all = shows().drop(FEATURED_COUNT) // the first shows are the featured carousel
        if (all.isEmpty()) return emptyList()
        return RAIL_TITLES.mapIndexedNotNull { i, title ->
            val slice = all.drop(i * RAIL_LENGTH).take(RAIL_LENGTH)
            if (slice.isEmpty()) null else title to slice
        }
    }

    suspend fun railTitles(): List<String> = rails().map { it.first }

    // Parallel per-rail lists (index-aligned): railImages[r][c] / railItemTitles[r][c] /
    // railItemIds[r][c]. The KBC render iterates each rail with `forEachIndexed` and reads
    // `titles[c]` / `ids[c]` — correct now that COMPOSABLE_CALL freezes the register file
    // at the call site (so the loop index `c` is captured per-iteration, not post-loop).
    suspend fun railImages(): List<List<String>> = rails().map { rail -> rail.second.map { it.image?.medium ?: "" } }

    suspend fun railItemTitles(): List<List<String>> = rails().map { rail -> rail.second.map { it.name } }

    suspend fun railItemIds(): List<List<String>> = rails().map { rail -> rail.second.map { it.id.toString() } }

    // ── Detail ──────────────────────────────────────────────────────────

    suspend fun detailInfo(id: String): List<String> {
        val show = id.toIntOrNull()?.let { detail(it) } ?: return listOf("", "", "", "")
        return listOf(
            show.image?.original ?: show.image?.medium ?: "",
            show.name,
            metaLine(show),
            stripHtml(show.summary),
        )
    }

    suspend fun seasonLabels(id: String): List<String> {
        val seasons = id.toIntOrNull()?.let { detail(it) }?.embedded?.seasons.orEmpty()
        return seasons.map { "Season ${it.number}" }
    }

    /** Episodes of the [seasonIndex]-th season; each `[badge, thumb, title, duration, desc]`. */
    suspend fun episodes(
        id: String,
        seasonIndex: Int,
    ): List<List<String>> {
        val show = id.toIntOrNull()?.let { detail(it) } ?: return emptyList()
        val season = show.embedded?.seasons?.getOrNull(seasonIndex) ?: return emptyList()
        val eps = runCatching { api.seasonEpisodes(season.id) }.getOrDefault(emptyList())
        return eps.map { ep -> episodeRecord(ep) }
    }

    suspend fun cast(id: String): List<List<String>> {
        val members = id.toIntOrNull()?.let { detail(it) }?.embedded?.cast.orEmpty()
        return members.take(CAST_LIMIT).map { member ->
            listOf(
                member.person?.image?.medium ?: "",
                member.person?.name ?: "",
                member.character?.name ?: "Actor",
            )
        }
    }

    suspend fun recommended(id: String): List<List<String>> {
        val current = id.toIntOrNull()?.let { detail(it) }
        val genre = current?.genres?.firstOrNull()
        return shows()
            .filter { it.id.toString() != id && (genre == null || genre in it.genres) }
            .take(RAIL_LENGTH)
            .map { listOf(it.image?.medium ?: "", it.name, it.id.toString()) }
    }

    // ── Search / Upcoming ───────────────────────────────────────────────

    suspend fun popularSearches(): List<List<String>> =
        shows().take(POPULAR_LIMIT).map { listOf(it.image?.medium ?: "", it.name, it.id.toString()) }

    suspend fun search(query: String): List<List<String>> {
        if (query.isBlank()) return emptyList()
        val results = runCatching { api.searchShows(query) }.getOrDefault(emptyList())
        return results
            .map { it.show }
            .filter { it.image?.medium != null }
            .map { listOf(it.image?.medium ?: "", it.name, it.id.toString()) }
    }

    suspend fun upcoming(): List<List<String>> =
        shows().drop(UPCOMING_OFFSET).take(UPCOMING_LIMIT).map { show ->
            listOf(
                show.image?.original ?: show.image?.medium ?: "",
                show.name,
                "${show.genres.firstOrNull() ?: "Drama"}, ${ratingLabel(show)}",
                stripHtml(show.summary),
            )
        }

    // ── Helpers ─────────────────────────────────────────────────────────

    private fun episodeRecord(ep: TvEpisode): List<String> =
        listOf(
            "S${ep.season} E${ep.number}",
            ep.image?.medium ?: "",
            ep.name,
            ep.runtime?.let { "$it mins" } ?: "",
            stripHtml(ep.summary),
        )

    private fun metaLine(show: TvShow): String {
        val year = show.premiered?.take(YEAR_LENGTH)
        val genre = show.genres.firstOrNull()
        val runtime = show.runtime ?: show.averageRuntime
        val head = runtime?.let { "$it mins" } ?: show.embedded?.seasons?.size?.let { "$it Seasons" }
        return listOfNotNull(head, genre, year).joinToString(" • ")
    }

    private fun ratingLabel(show: TvShow): String = show.rating?.average?.let { "U/A ${it.toInt()}+" } ?: "U"

    private fun stripHtml(html: String?): String =
        html
            ?.replace(Regex("<[^>]*>"), "")
            ?.replace("&amp;", "&")
            ?.replace("&#39;", "'")
            ?.replace("&quot;", "\"")
            ?.trim()
            .orEmpty()

    private companion object {
        val RAIL_TITLES =
            listOf("New on hoichoi", "Trending Now", "Popular Shows", "Award Winning", "Binge Worthy", "Just Added")
        const val RAIL_LENGTH = 12
        const val FEATURED_COUNT = 6
        const val MAX_RAILS = 5
        const val MIN_RAIL_ITEMS = 4
        const val CAST_LIMIT = 12
        const val POPULAR_LIMIT = 10
        const val UPCOMING_OFFSET = 5
        const val UPCOMING_LIMIT = 8
        const val YEAR_LENGTH = 4
    }
}
