package com.example.hambaaapp.data

import kotlinx.serialization.json.JsonObject
import retrofit2.Response
import retrofit2.http.*

interface HealthApi {
    @GET("api/health")
    suspend fun healthCheck(): Response<JsonObject>

    @POST("api/health/issues")
    suspend fun createHealthIssue(@Body body: JsonObject): Response<JsonObject>

    @GET("api/health/issues")
    suspend fun getHealthIssues(
        @Query("page") page: Int? = null,
        @Query("limit") limit: Int? = null,
        @Query("cowId") cowId: String? = null,
        @Query("status") status: String? = null,
        @Query("severity") severity: String? = null
    ): Response<JsonObject>

    @PATCH("api/health/issues/{id}/review")
    suspend fun reviewHealthIssue(@Path("id") id: String, @Body body: JsonObject): Response<JsonObject>

    @POST("api/health/records")
    suspend fun createHealthRecord(@Body body: JsonObject): Response<JsonObject>

    @GET("api/health/records")
    suspend fun getHealthRecords(
        @Query("cowId") cowId: String? = null,
        @Query("page") page: Int? = null,
        @Query("limit") limit: Int? = null,
        @Query("type") type: String? = null,
        @Query("startDate") startDate: String? = null,
        @Query("endDate") endDate: String? = null
    ): Response<JsonObject>

    @GET("api/health/records/{id}")
    suspend fun getHealthRecordById(@Path("id") id: String): Response<JsonObject>
}
