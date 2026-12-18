package com.example.hambaaapp.data

import kotlinx.serialization.json.JsonObject
import retrofit2.Response
import retrofit2.http.*

interface FeedingApi {
    @POST("api/feeding")
    suspend fun createFeedingRecord(@Body body: JsonObject): Response<JsonObject>

    @GET("api/feeding")
    suspend fun getFeedingRecords(
        @Query("cowId") cowId: String? = null,
        @Query("page") page: Int? = null,
        @Query("limit") limit: Int? = null,
        @Query("feedId") feedId: String? = null,
        @Query("date") date: String? = null,
        @Query("startDate") startDate: String? = null,
        @Query("endDate") endDate: String? = null
    ): Response<JsonObject>

    @GET("api/feeding/{id}")
    suspend fun getFeedingRecordById(@Path("id") id: String): Response<JsonObject>

    @GET("api/feeding/summary/daily")
    suspend fun getDailyFeedingSummary(@Query("date") date: String): Response<JsonObject>
}
