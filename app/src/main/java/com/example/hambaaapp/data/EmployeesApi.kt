package com.example.hambaaapp.data

import kotlinx.serialization.json.JsonObject
import retrofit2.Response
import retrofit2.http.*

interface EmployeesApi {
    @POST("api/employees")
    suspend fun createEmployee(@Body body: JsonObject): Response<JsonObject>

    @GET("api/employees")
    suspend fun getEmployees(
        @Query("page") page: Int? = null,
        @Query("limit") limit: Int? = null,
        @Query("role") role: String? = null,
        @Query("status") status: String? = null,
        @Query("search") search: String? = null
    ): Response<JsonObject>

    @GET("api/employees/{id}")
    suspend fun getEmployeeById(@Path("id") id: String): Response<JsonObject>

    @PUT("api/employees/{id}")
    suspend fun updateEmployee(@Path("id") id: String, @Body body: JsonObject): Response<JsonObject>

    @PATCH("api/employees/{id}/reset-password")
    suspend fun resetEmployeePassword(@Path("id") id: String, @Body body: JsonObject): Response<JsonObject>

    @PATCH("api/employees/{id}/status")
    suspend fun updateEmployeeStatus(@Path("id") id: String, @Body body: JsonObject): Response<JsonObject>

    @DELETE("api/employees/{id}")
    suspend fun archiveEmployee(@Path("id") id: String): Response<JsonObject>
}
