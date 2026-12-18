package com.example.hambaaapp.data

import kotlinx.serialization.json.JsonObject
import retrofit2.Response
import retrofit2.http.*

interface WatchmanApi {
    @POST("api/watchman/attendance/check-in")
    suspend fun checkIn(): Response<JsonObject>

    @PATCH("api/watchman/attendance/check-out")
    suspend fun checkOut(@Body body: JsonObject): Response<JsonObject>

    @GET("api/watchman/attendance")
    suspend fun getAttendance(
        @Query("page") page: Int? = null,
        @Query("limit") limit: Int? = null,
        @Query("date") date: String? = null,
        @Query("watchmanId") watchmanId: String? = null
    ): Response<JsonObject>

    @POST("api/watchman/visitors")
    suspend fun createVisitor(@Body body: JsonObject): Response<JsonObject>

    @GET("api/watchman/visitors")
    suspend fun getVisitors(
        @Query("page") page: Int? = null,
        @Query("limit") limit: Int? = null,
        @Query("active") active: Boolean? = null,
        @Query("fromDate") fromDate: String? = null,
        @Query("toDate") toDate: String? = null
    ): Response<JsonObject>

    @PATCH("api/watchman/visitors/{id}/exit")
    suspend fun exitVisitor(@Path("id") id: String): Response<JsonObject>

    @POST("api/watchman/vehicles")
    suspend fun createVehicle(@Body body: JsonObject): Response<JsonObject>

    @GET("api/watchman/vehicles")
    suspend fun getVehicles(
        @Query("page") page: Int? = null,
        @Query("limit") limit: Int? = null,
        @Query("active") active: Boolean? = null,
        @Query("fromDate") fromDate: String? = null,
        @Query("toDate") toDate: String? = null
    ): Response<JsonObject>

    @PATCH("api/watchman/vehicles/{id}/exit")
    suspend fun exitVehicle(@Path("id") id: String): Response<JsonObject>

    @POST("api/watchman/deliveries")
    suspend fun createDelivery(@Body body: JsonObject): Response<JsonObject>

    @GET("api/watchman/deliveries")
    suspend fun getDeliveries(
        @Query("page") page: Int? = null,
        @Query("limit") limit: Int? = null,
        @Query("fromDate") fromDate: String? = null,
        @Query("toDate") toDate: String? = null
    ): Response<JsonObject>

    @POST("api/watchman/incidents")
    suspend fun createIncident(@Body body: JsonObject): Response<JsonObject>

    @GET("api/watchman/incidents")
    suspend fun getIncidents(
        @Query("page") page: Int? = null,
        @Query("limit") limit: Int? = null,
        @Query("status") status: String? = null,
        @Query("severity") severity: String? = null,
        @Query("fromDate") fromDate: String? = null,
        @Query("toDate") toDate: String? = null
    ): Response<JsonObject>

    @PATCH("api/watchman/incidents/{id}/review")
    suspend fun reviewIncident(@Path("id") id: String, @Body body: JsonObject): Response<JsonObject>

    @GET("api/watchman/summary")
    suspend fun getWatchmanSummary(): Response<JsonObject>
}
