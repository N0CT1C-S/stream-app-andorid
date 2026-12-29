package com.noctic.anime.data.model

data class AnimeItem(
    val id: String,
    val title: String,
    val poster: String,
    val episodeCount: Int = 0,
    val status: String = ""
)

data class EpisodeItem(
    val id: String,
    val number: Int,
    val title: String,
    val url: String
)

data class ExtractResponse(
    val url: String,
    val isHls: Boolean,
    val referer: String? = null
)
