package com.future.beeper.data.repository

import com.future.beeper.data.api.BeeperApi
import com.future.beeper.data.model.Chat
import com.future.beeper.data.model.Message
import com.future.beeper.data.model.SendMessageRequest
import com.future.beeper.data.model.MessageResponse
import com.future.beeper.data.model.ChatListResponse
import com.future.beeper.data.model.MessageListResponse
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext
import javax.inject.Inject
import javax.inject.Singleton

/**
 * Repository for managing Beeper data operations
 */
@Singleton
class BeeperRepository @Inject constructor(
    private val api: BeeperApi
) {
    
    /**
     * Get all chats from API
     */
    suspend fun getChats(): Result<List<Chat>> = withContext(Dispatchers.IO) {
        try {
            val response = api.getChats()
            if (response.isSuccessful) {
                val chatListResponse = response.body()
                if (chatListResponse?.items != null) {
                    Result.success(chatListResponse.items)
                } else {
                    Result.failure(Exception("No chats found in response"))
                }
            } else {
                Result.failure(Exception("API Error: ${response.code()} - ${response.message()}"))
            }
        } catch (e: Exception) {
            Result.failure(e)
        }
    }
    
    /**
     * Get messages for a specific chat
     */
    suspend fun getMessages(chatId: String): Result<List<Message>> = withContext(Dispatchers.IO) {
        try {
            val response = api.getMessages(chatId)
            if (response.isSuccessful) {
                val messageListResponse = response.body()
                if (messageListResponse?.items != null) {
                    Result.success(messageListResponse.items)
                } else {
                    Result.failure(Exception("No messages found in response"))
                }
            } else {
                Result.failure(Exception("API Error: ${response.code()} - ${response.message()}"))
            }
        } catch (e: Exception) {
            Result.failure(e)
        }
    }
    
    /**
     * Send a new message
     */
    suspend fun sendMessage(chatId: String, content: String): Result<Message> = withContext(Dispatchers.IO) {
        try {
            val request = SendMessageRequest(chatId, content)
            val response = api.sendMessage(request)
            if (response.isSuccessful) {
                val messageResponse = response.body()
                if (messageResponse?.success == true && messageResponse.message != null) {
                    Result.success(messageResponse.message)
                } else {
                    Result.failure(Exception(messageResponse?.error ?: "Failed to send message"))
                }
            } else {
                Result.failure(Exception("API Error: ${response.code()} - ${response.message()}"))
            }
        } catch (e: Exception) {
            Result.failure(e)
        }
    }
    
    /**
     * Get chat details
     */
    suspend fun getChatDetails(chatId: String): Result<Chat> = withContext(Dispatchers.IO) {
        try {
            val response = api.getChatDetails(chatId)
            if (response.isSuccessful) {
                Result.success(response.body() ?: throw Exception("Chat not found"))
            } else {
                Result.failure(Exception("API Error: ${response.code()} - ${response.message()}"))
            }
        } catch (e: Exception) {
            Result.failure(e)
        }
    }
}
