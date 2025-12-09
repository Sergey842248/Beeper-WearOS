package com.future.beeper.data.api

import com.future.beeper.data.model.*
import retrofit2.Response
import retrofit2.http.*

/**
 * Retrofit API interface for Beeper communication
 */
interface BeeperApi {
    
    /**
     * Get all chats
     */
    @GET("chats")
    suspend fun getChats(): Response<ChatListResponse>
    
    /**
     * Get messages for a specific chat
     */
    @GET("chats/{chatId}/messages")
    suspend fun getMessages(
        @Path("chatId") chatId: String
    ): Response<MessageListResponse>
    
    /**
     * Send a new message
     */
    @POST("messages")
    suspend fun sendMessage(
        @Body request: SendMessageRequest
    ): Response<MessageResponse>
    
    /**
     * Get chat details
     */
    @GET("chats/{chatId}")
    suspend fun getChatDetails(
        @Path("chatId") chatId: String
    ): Response<Chat>
}
