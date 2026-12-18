package com.example.hambaaapp.data

import kotlinx.serialization.json.JsonObject
import retrofit2.Response
import retrofit2.http.*

interface MilkApi {
    @POST("api/milk")
    suspend fun createMilkRecord(@Body body: JsonObject): Response<JsonObject>

    @GET("api/milk")
    suspend fun getMilkRecords(
        @Query("cowId") cowId: String? = null,
        @Query("page") page: Int? = null,
        @Query("limit") limit: Int? = null,
        @Query("session") session: String? = null,
        @Query("date") date: String? = null,
        @Query("startDate") startDate: String? = null,
        @Query("endDate") endDate: String? = null
    ): Response<JsonObject>

    @GET("api/milk/{id}")
    suspend fun getMilkRecordById(@Path("id") id: String): Response<JsonObject>

    @GET("api/milk/summary/daily")
    suspend fun getDailyMilkSummary(@Query("date") date: String): Response<JsonObject>

    @GET("api/milk/summary/monthly")
    suspend fun getMonthlyMilkSummary(
        @Query("year") year: String,
        @Query("month") month: String
    ): Response<JsonObject>
}
