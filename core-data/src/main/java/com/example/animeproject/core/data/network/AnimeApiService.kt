package com.example.animeproject.core.data.network

import com.example.animeproject.core.data.model.KitsuResponse
import retrofit2.http.GET
import retrofit2.http.Path
import retrofit2.http.Query

interface AnimeApiService {

    @GET("anime")
    suspend fun getAnimeList(
        @Query("filter[status]") status: String? = null,
        @Query("filter[text]") searchQuery: String? = null,
        @Query("page[limit]") limit: Int = 20,
        @Query("sort") sort: String = "-averageRating"
    ): KitsuResponse

    @GET("anime/{id}")
    suspend fun getAnimeById(@Path("id") id: String): KitsuResponse
}