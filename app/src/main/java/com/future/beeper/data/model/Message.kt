package com.future.beeper.data.model

import com.google.gson.annotations.SerializedName

/**
 * Data class representing a message in the Beeper API
 */
data class Message(
    @SerializedName("id")
    val id: String,
    
    @SerializedName("chat_id")
    val chatId: String,
    
    @SerializedName("sender_id")
    val senderId: String,
    
    @SerializedName("sender_name")
    val senderName: String,
    
    @SerializedName("text")
    val text: String?,
    
    @SerializedName("timestamp")
    val timestamp: String,
    
    @SerializedName("message_type")
    val messageType: String = "text",
    
    @SerializedName("status")
    val status: String = "sent"
)

/**
 * Data class for sending a new message
 */
data class SendMessageRequest(
    @SerializedName("chat_id")
    val chatId: String,
    
    @SerializedName("content")
    val content: String
)

/**
 * Data class representing the API response for messages
 */
data class MessageResponse(
    @SerializedName("success")
    val success: Boolean,
    
    @SerializedName("message")
    val message: Message?,
    
    @SerializedName("error")
    val error: String?
)
