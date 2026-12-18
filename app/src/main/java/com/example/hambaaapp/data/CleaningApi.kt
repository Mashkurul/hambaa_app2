package com.example.hambaaapp.data

import kotlinx.serialization.json.JsonObject
import retrofit2.Response
import retrofit2.http.*

interface CleaningApi {
    @POST("api/cleaning/tasks")
    suspend fun createCleaningTask(@Body body: JsonObject): Response<JsonObject>

    @GET("api/cleaning/tasks")
    suspend fun getCleaningTasks(
        @Query("page") page: Int? = null,
        @Query("limit") limit: Int? = null,
        @Query("status") status: String? = null,
        @Query("area") area: String? = null,
        @Query("priority") priority: String? = null,
        @Query("assignedTo") assignedTo: String? = null,
        @Query("fromDate") fromDate: String? = null,
        @Query("toDate") toDate: String? = null
    ): Response<JsonObject>

    @GET("api/cleaning/tasks/{id}")
    suspend fun getCleaningTaskById(@Path("id") id: String): Response<JsonObject>

    @PUT("api/cleaning/tasks/{id}")
    suspend fun updateCleaningTask(@Path("id") id: String, @Body body: JsonObject): Response<JsonObject>

    @PATCH("api/cleaning/tasks/{id}/status")
    suspend fun updateCleaningTaskStatus(@Path("id") id: String, @Body body: JsonObject): Response<JsonObject>

    @POST("api/cleaning/reports")
    suspend fun submitSanitationReport(@Body body: JsonObject): Response<JsonObject>

    @GET("api/cleaning/reports")
    suspend fun getSanitationReports(
        @Query("page") page: Int? = null,
        @Query("limit") limit: Int? = null,
        @Query("area") area: String? = null,
        @Query("fromDate") fromDate: String? = null,
        @Query("toDate") toDate: String? = null
    ): Response<JsonObject>

    @GET("api/cleaning/summary")
    suspend fun getCleaningSummary(): Response<JsonObject>

    @DELETE("api/cleaning/tasks/{id}")
    suspend fun archiveCleaningTask(@Path("id") id: String): Response<JsonObject>
}
