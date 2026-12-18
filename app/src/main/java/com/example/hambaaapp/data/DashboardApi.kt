package com.example.hambaaapp.data

import kotlinx.serialization.json.JsonObject
import retrofit2.Response
import retrofit2.http.GET

interface DashboardApi {
    @GET("api/dashboard/owner")
    suspend fun getOwnerDashboard(): Response<JsonObject>

    @GET("api/dashboard/worker")
    suspend fun getWorkerDashboard(): Response<JsonObject>

    @GET("api/dashboard/cleaner")
    suspend fun getCleanerDashboard(): Response<JsonObject>

    @GET("api/dashboard/watchman")
    suspend fun getWatchmanDashboard(): Response<JsonObject>

    @GET("api/dashboard/salesman")
    suspend fun getSalesmanDashboard(): Response<JsonObject>
}
