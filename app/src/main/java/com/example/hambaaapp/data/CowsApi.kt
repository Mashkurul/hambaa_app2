package com.example.hambaaapp.data

import kotlinx.serialization.json.JsonObject
import retrofit2.Response
import retrofit2.http.*

interface CowsApi {
    @GET("api/cows")
    suspend fun getCows(
        @Query("status") status: String? = null,
        @Query("page") page: Int? = null,
        @Query("limit") limit: Int? = null,
        @Query("search") search: String? = null,
        @Query("breed") breed: String? = null
    ): Response<JsonObject>

    @POST("api/cows")
    suspend fun createCow(@Body body: JsonObject): Response<JsonObject>

    @GET("api/cows/{id}")
    suspend fun getCowById(@Path("id") id: String): Response<JsonObject>

    @PUT("api/cows/{id}")
    suspend fun updateCow(@Path("id") id: String, @Body body: JsonObject): Response<JsonObject>

    @DELETE("api/cows/{id}")
    suspend fun archiveCow(@Path("id") id: String): Response<JsonObject>
}
