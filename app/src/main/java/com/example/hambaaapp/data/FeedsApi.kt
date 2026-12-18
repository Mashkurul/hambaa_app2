package com.example.hambaaapp.data

import kotlinx.serialization.json.JsonObject
import retrofit2.Response
import retrofit2.http.*

interface FeedsApi {
    @POST("api/feeds")
    suspend fun createFeed(@Body body: JsonObject): Response<JsonObject>

    @GET("api/feeds")
    suspend fun getFeeds(
        @Query("page") page: Int? = null,
        @Query("limit") limit: Int? = null,
        @Query("search") search: String? = null,
        @Query("category") category: String? = null,
        @Query("lowStock") lowStock: Boolean? = null
    ): Response<JsonObject>

    @PUT("api/feeds/{id}")
    suspend fun updateFeed(@Path("id") id: String, @Body body: JsonObject): Response<JsonObject>

    @PATCH("api/feeds/{id}/restock")
    suspend fun restockFeed(@Path("id") id: String, @Body body: JsonObject): Response<JsonObject>

    @DELETE("api/feeds/{id}")
    suspend fun archiveFeed(@Path("id") id: String): Response<JsonObject>
}
