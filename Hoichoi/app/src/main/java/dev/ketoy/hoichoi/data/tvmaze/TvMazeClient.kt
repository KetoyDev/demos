package dev.ketoy.hoichoi.data.tvmaze

import io.ktor.client.HttpClient
import io.ktor.client.call.body
import io.ktor.client.engine.okhttp.OkHttp
import io.ktor.client.plugins.HttpTimeout
import io.ktor.client.plugins.contentnegotiation.ContentNegotiation
import io.ktor.client.request.get
import io.ktor.client.request.parameter
import io.ktor.serialization.kotlinx.json.json
import kotlinx.serialization.json.Json

/**
 * Thin Ktor wrapper over the free TVMaze API. All calls hit `api.tvmaze.com`
 * over HTTPS; the lenient [Json] tolerates the fields we don't model.
 */
class TvMazeClient(
    private val client: HttpClient =
        HttpClient(OkHttp) {
            install(ContentNegotiation) {
                json(
                    Json {
                        ignoreUnknownKeys = true
                        isLenient = true
                        coerceInputValues = true
                    },
                )
            }
            install(HttpTimeout) {
                requestTimeoutMillis = 20_000
                connectTimeoutMillis = 10_000
            }
        },
) {
    private suspend inline fun <reified T> get(
        path: String,
        params: Map<String, String> = emptyMap(),
    ): T =
        client
            .get("$BASE_URL$path") {
                params.forEach { (k, v) -> parameter(k, v) }
            }.body()

    /** A page of shows (250 per page). TVMaze index endpoint. */
    suspend fun shows(page: Int = 0): List<TvShow> = get("/shows", mapOf("page" to page.toString()))

    /** Show detail with cast + seasons embedded in one round-trip. */
    suspend fun showWithCast(id: Int): TvShow =
        client
            .get("$BASE_URL/shows/$id") {
                parameter("embed[]", "cast")
                parameter("embed[]", "seasons")
            }.body()

    suspend fun seasonEpisodes(seasonId: Int): List<TvEpisode> = get("/seasons/$seasonId/episodes")

    suspend fun searchShows(query: String): List<TvSearchResult> = get("/search/shows", mapOf("q" to query))

    private companion object {
        const val BASE_URL = "https://api.tvmaze.com"
    }
}
