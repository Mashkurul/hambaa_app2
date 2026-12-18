package com.example.hambaaapp.data

import kotlinx.serialization.json.JsonObject
import retrofit2.Response
import retrofit2.http.*

interface SalesApi {
    @POST("api/sales/products")
    suspend fun createProduct(@Body body: JsonObject): Response<JsonObject>

    @GET("api/sales/products")
    suspend fun getProducts(
        @Query("page") page: Int? = null,
        @Query("limit") limit: Int? = null,
        @Query("search") search: String? = null,
        @Query("category") category: String? = null,
        @Query("lowStock") lowStock: Boolean? = null
    ): Response<JsonObject>

    @PUT("api/sales/products/{id}")
    suspend fun updateProduct(@Path("id") id: String, @Body body: JsonObject): Response<JsonObject>

    @PATCH("api/sales/products/{id}/restock")
    suspend fun restockProduct(@Path("id") id: String, @Body body: JsonObject): Response<JsonObject>

    @DELETE("api/sales/products/{id}")
    suspend fun archiveProduct(@Path("id") id: String): Response<JsonObject>

    @POST("api/sales/customers")
    suspend fun createCustomer(@Body body: JsonObject): Response<JsonObject>

    @GET("api/sales/customers")
    suspend fun getCustomers(
        @Query("page") page: Int? = null,
        @Query("limit") limit: Int? = null,
        @Query("search") search: String? = null
    ): Response<JsonObject>

    @PUT("api/sales/customers/{id}")
    suspend fun updateCustomer(@Path("id") id: String, @Body body: JsonObject): Response<JsonObject>

    @POST("api/sales")
    suspend fun createSale(@Body body: JsonObject): Response<JsonObject>

    @GET("api/sales")
    suspend fun getSales(
        @Query("page") page: Int? = null,
        @Query("limit") limit: Int? = null,
        @Query("paymentStatus") paymentStatus: String? = null,
        @Query("receiptNumber") receiptNumber: String? = null,
        @Query("fromDate") fromDate: String? = null,
        @Query("toDate") toDate: String? = null
    ): Response<JsonObject>

    @GET("api/sales/{id}")
    suspend fun getSaleById(@Path("id") id: String): Response<JsonObject>

    @GET("api/sales/summary/daily")
    suspend fun getDailySalesSummary(@Query("date") date: String): Response<JsonObject>

    @GET("api/sales/summary/monthly")
    suspend fun getMonthlySalesSummary(@Query("month") month: String): Response<JsonObject>
}
