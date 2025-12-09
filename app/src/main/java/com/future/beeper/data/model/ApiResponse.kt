package com.future.beeper.data.model

import com.google.gson.annotations.SerializedName

/**
 * API response wrapper for Beeper API - matches actual API structure
 */
data class ChatListResponse(
    @SerializedName("items")
    val items: List<Chat>?,
    
    @SerializedName("hasMore")
    val hasMore: Boolean,
    
    @SerializedName("oldestCursor")
    val oldestCursor: String?,
    
    @SerializedName("newestCursor")
    val newestCursor: String?
)

/**
 * Response wrapper for message lists
 */
data class MessageListResponse(
    @SerializedName("items")
    val items: List<Message>?,
    
    @SerializedName("hasMore")
    val hasMore: Boolean,
    
    @SerializedName("oldestCursor")
    val oldestCursor: String?,
    
    @SerializedName("newestCursor")
    val newestCursor: String?
)

/**
 * Generic API response wrapper
 */
data class ApiResponse<T>(
    @SerializedName("success")
    val success: Boolean,
    
    @SerializedName("data")
    val data: T?,
    
    @SerializedName("error")
    val error: String?
)

/**
 * API error response
 */
data class ApiError(
    @SerializedName("success")
    val success: Boolean = false,
    
    @SerializedName("error")
    val error: String,
    
    @SerializedName("message")
    val message: String? = null
)
