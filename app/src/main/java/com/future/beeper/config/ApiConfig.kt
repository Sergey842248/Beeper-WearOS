package com.future.beeper.config

import android.content.Context
import android.content.SharedPreferences

/**
 * Configuration for Beeper API
 */
object ApiConfig {
    private const val PREF_NAME = "beeper_api_config"
    private const val KEY_API_KEY = "api_key"
    private const val KEY_BASE_URL = "base_url"
    
    // Default values
    const val DEFAULT_BASE_URL = "http://YOUR_IP_ADDRESS:23373/v1/"
    const val DEFAULT_API_KEY = "YOUR_TOKEN"
    
    /**
     * Get API Key from SharedPreferences or return default
     */
    fun getApiKey(context: Context): String {
        val prefs: SharedPreferences = context.getSharedPreferences(PREF_NAME, Context.MODE_PRIVATE)
        return prefs.getString(KEY_API_KEY, DEFAULT_API_KEY) ?: DEFAULT_API_KEY
    }
    
    /**
     * Get Base URL from SharedPreferences or return default
     */
    fun getBaseUrl(context: Context): String {
        val prefs: SharedPreferences = context.getSharedPreferences(PREF_NAME, Context.MODE_PRIVATE)
        return prefs.getString(KEY_BASE_URL, DEFAULT_BASE_URL) ?: DEFAULT_BASE_URL
    }
    
    /**
     * Set API Key in SharedPreferences
     */
    fun setApiKey(context: Context, apiKey: String) {
        val prefs: SharedPreferences = context.getSharedPreferences(PREF_NAME, Context.MODE_PRIVATE)
        prefs.edit().putString(KEY_API_KEY, apiKey).apply()
    }
    
    /**
     * Set Base URL in SharedPreferences
     */
    fun setBaseUrl(context: Context, baseUrl: String) {
        val prefs: SharedPreferences = context.getSharedPreferences(PREF_NAME, Context.MODE_PRIVATE)
        prefs.edit().putString(KEY_BASE_URL, baseUrl).apply()
    }
    
    /**
     * Initialize API configuration with default values
     */
    fun initializeDefaultConfig(context: Context) {
        val prefs: SharedPreferences = context.getSharedPreferences(PREF_NAME, Context.MODE_PRIVATE)
        if (!prefs.contains(KEY_API_KEY)) {
            prefs.edit().putString(KEY_API_KEY, DEFAULT_API_KEY).apply()
        }
        if (!prefs.contains(KEY_BASE_URL)) {
            prefs.edit().putString(KEY_BASE_URL, DEFAULT_BASE_URL).apply()
        }
    }
}
