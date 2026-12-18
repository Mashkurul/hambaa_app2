package com.example.hambaaapp.data

import kotlinx.serialization.json.Json
import okhttp3.Interceptor
import okhttp3.MediaType.Companion.toMediaType
import okhttp3.OkHttpClient
import okhttp3.logging.HttpLoggingInterceptor
import retrofit2.Retrofit
import retrofit2.converter.kotlinx.serialization.asConverterFactory

object NetworkModule {
    private const val BASE_URL = "https://hambaa.sgp.appwrite.run/"
    private var authToken: String? = null

    private val json = Json {
        ignoreUnknownKeys = true
        coerceInputValues = true
    }

    fun setAuthToken(token: String?) {
        authToken = token
    }

    private val authInterceptor = Interceptor { chain ->
        val original = chain.request()
        val builder = original.newBuilder()
        authToken?.let {
            builder.header("Authorization", "Bearer $it")
        }
        chain.proceed(builder.build())
    }

    private val loggingInterceptor = HttpLoggingInterceptor().apply {
        level = HttpLoggingInterceptor.Level.BODY
    }

    private val okHttpClient = OkHttpClient.Builder()
        .addInterceptor(authInterceptor)
        .addInterceptor(loggingInterceptor)
        .build()

    private val retrofit = Retrofit.Builder()
        .baseUrl(BASE_URL)
        .client(okHttpClient)
        .addConverterFactory(json.asConverterFactory("application/json".toMediaType()))
        .build()

    val authApi: AuthApi = retrofit.create(AuthApi::class.java)
    val dashboardApi: DashboardApi = retrofit.create(DashboardApi::class.java)
    val cowsApi: CowsApi = retrofit.create(CowsApi::class.java)
    val milkApi: MilkApi = retrofit.create(MilkApi::class.java)
    val feedsApi: FeedsApi = retrofit.create(FeedsApi::class.java)
    val feedingApi: FeedingApi = retrofit.create(FeedingApi::class.java)
    val healthApi: HealthApi = retrofit.create(HealthApi::class.java)
    val cleaningApi: CleaningApi = retrofit.create(CleaningApi::class.java)
    val watchmanApi: WatchmanApi = retrofit.create(WatchmanApi::class.java)
    val salesApi: SalesApi = retrofit.create(SalesApi::class.java)
    val employeesApi: EmployeesApi = retrofit.create(EmployeesApi::class.java)
}
