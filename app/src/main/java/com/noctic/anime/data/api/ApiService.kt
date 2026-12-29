package com.noctic.anime.data.api

import com.noctic.anime.data.model.AnimeItem
import com.noctic.anime.data.model.EpisodeItem
import com.noctic.anime.data.model.ExtractResponse
import retrofit2.http.GET
import retrofit2.http.Path
import retrofit2.http.Query

interface ApiService {
    @GET("api/catalog")
    suspend fun getCatalog(): List<AnimeItem>

    @GET("api/episodes/{id}")
    suspend fun getEpisodes(@Path("id") animeId: String): List<EpisodeItem>

    @GET("api/extract")
    suspend fun extractStream(@Query("url") sourceUrl: String): ExtractResponse
}
