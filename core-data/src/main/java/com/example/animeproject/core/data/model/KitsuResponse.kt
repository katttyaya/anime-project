package com.example.animeproject.core.data.model

import com.google.gson.annotations.SerializedName

data class KitsuResponse(
    val data: List<KitsuAnime>
)

data class KitsuAnime(
    val id: String,
    val attributes: KitsuAttributes
)

data class KitsuAttributes(
    @SerializedName("canonicalTitle") val title: String = "",
    @SerializedName("synopsis") val synopsis: String? = null,
    @SerializedName("averageRating") val rating: String? = null,
    @SerializedName("episodeCount") val episodes: Int? = null,
    @SerializedName("subtype") val type: String = "",
    @SerializedName("status") val status: String = "",
    @SerializedName("posterImage") val posterImage: PosterImage? = null,
    @SerializedName("titles") val titles: Titles? = null
)

data class PosterImage(
    @SerializedName("medium") val medium: String? = null,
    @SerializedName("small") val small: String? = null,
    @SerializedName("large") val large: String? = null,
    @SerializedName("original") val original: String? = null
)

data class Titles(
    @SerializedName("en") val en: String? = null,
    @SerializedName("en_jp") val enJp: String? = null,
    @SerializedName("ja_jp") val jaJp: String? = null
)