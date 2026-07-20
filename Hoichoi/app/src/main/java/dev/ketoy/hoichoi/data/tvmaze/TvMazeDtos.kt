package dev.ketoy.hoichoi.data.tvmaze

import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable

/**
 * TVMaze REST DTOs (https://www.tvmaze.com/api). Only the fields Hoichoi renders
 * are modelled; everything else is ignored by the lenient JSON decoder.
 */
@Serializable
data class TvShow(
    val id: Int,
    val name: String = "",
    val genres: List<String> = emptyList(),
    val premiered: String? = null,
    val rating: TvRating? = null,
    val runtime: Int? = null,
    val averageRuntime: Int? = null,
    val summary: String? = null,
    val image: TvImage? = null,
    @SerialName("_embedded") val embedded: TvEmbedded? = null,
)

@Serializable
data class TvRating(val average: Double? = null)

@Serializable
data class TvImage(val medium: String? = null, val original: String? = null)

@Serializable
data class TvEmbedded(
    val cast: List<TvCastMember> = emptyList(),
    val episodes: List<TvEpisode> = emptyList(),
    val seasons: List<TvSeason> = emptyList(),
)

@Serializable
data class TvCastMember(val person: TvPerson? = null, val character: TvCharacter? = null)

@Serializable
data class TvPerson(val name: String = "", val image: TvImage? = null)

@Serializable
data class TvCharacter(val name: String = "")

@Serializable
data class TvSeason(
    val id: Int,
    val number: Int = 0,
    val name: String = "",
    val image: TvImage? = null,
)

@Serializable
data class TvEpisode(
    val id: Int,
    val name: String = "",
    val season: Int = 0,
    val number: Int = 0,
    val runtime: Int? = null,
    val summary: String? = null,
    val image: TvImage? = null,
)

/** `/search/shows?q=` wraps each show in a `{ score, show }` envelope. */
@Serializable
data class TvSearchResult(val show: TvShow)
