package com.future.beeper.data.repository

import android.content.Context
import com.future.beeper.config.ApiConfig
import com.future.beeper.data.api.BeeperApi
import okhttp3.Interceptor
import okhttp3.OkHttpClient
import okhttp3.logging.HttpLoggingInterceptor
import retrofit2.Retrofit
import retrofit2.converter.gson.GsonConverterFactory
import java.util.concurrent.TimeUnit

/**
 * Singleton service for Beeper API configuration
 */
object ApiService {
    
    private var retrofit: Retrofit? = null
    private var httpClient: OkHttpClient? = null
    
    /**
     * Initialize API service with context
     */
    fun initialize(context: Context) {
        ApiConfig.initializeDefaultConfig(context)
        createRetrofitInstance(context)
    }
    
    /**
     * Create HTTP client with current configuration
     */
    private fun createHttpClient(context: Context): OkHttpClient {
        val apiKey = ApiConfig.getApiKey(context)
        val baseUrl = ApiConfig.getBaseUrl(context)
        
        // HTTP Logging interceptor
        val loggingInterceptor = HttpLoggingInterceptor().apply {
            level = HttpLoggingInterceptor.Level.BODY
        }
        
        // Headers interceptor for API requests with API Key
        val headersInterceptor = Interceptor { chain ->
            val request = chain.request().newBuilder()
                .addHeader("Content-Type", "application/json")
                .addHeader("Accept", "application/json")
                .addHeader("Authorization", "Bearer $apiKey")
                .addHeader("X-API-Key", apiKey)
                .addHeader("User-Agent", "BeeperWearOS/1.0")
                .build()
            chain.proceed(request)
        }
        
        return OkHttpClient.Builder()
            .addInterceptor(headersInterceptor)
            .addInterceptor(loggingInterceptor)
            .connectTimeout(30, TimeUnit.SECONDS)
            .readTimeout(30, TimeUnit.SECONDS)
            .writeTimeout(30, TimeUnit.SECONDS)
            .build()
    }
    
    /**
     * Create Retrofit instance with current configuration
     */
    private fun createRetrofitInstance(context: Context) {
        val baseUrl = ApiConfig.getBaseUrl(context)
        httpClient = createHttpClient(context)
        
        retrofit = Retrofit.Builder()
            .baseUrl(baseUrl)
            .client(httpClient!!)
            .addConverterFactory(GsonConverterFactory.create())
            .build()
    }
    
    /**
     * Create BeeperApi instance
     */
    fun createBeeperApi(context: Context): BeeperApi {
        if (retrofit == null) {
            createRetrofitInstance(context)
        }
        return retrofit!!.create(BeeperApi::class.java)
    }
    
    /**
     * Update API Key dynamically
     */
    fun updateApiKey(context: Context, newApiKey: String) {
        ApiConfig.setApiKey(context, newApiKey)
        createRetrofitInstance(context) // Recreate with new API key
    }
    
    /**
     * Update Base URL dynamically
     */
    fun updateBaseUrl(context: Context, newBaseUrl: String) {
        ApiConfig.setBaseUrl(context, newBaseUrl)
        createRetrofitInstance(context) // Recreate with new base URL
    }
    
    /**
     * Get current API Key
     */
    fun getCurrentApiKey(context: Context): String {
        return ApiConfig.getApiKey(context)
    }
    
    /**
     * Get current Base URL
     */
    fun getCurrentBaseUrl(context: Context): String {
        return ApiConfig.getBaseUrl(context)
    }
}
