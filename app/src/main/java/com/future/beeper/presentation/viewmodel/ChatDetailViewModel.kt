package com.future.beeper.presentation.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.future.beeper.data.model.Chat
import com.future.beeper.data.model.Message
import com.future.beeper.data.repository.BeeperRepository
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.async
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch
import javax.inject.Inject

/**
 * ViewModel for managing individual chat state
 */
@HiltViewModel
class ChatDetailViewModel @Inject constructor(
    private val repository: BeeperRepository
) : ViewModel() {
    
    private val _uiState = MutableStateFlow(ChatDetailUiState())
    val uiState: StateFlow<ChatDetailUiState> = _uiState.asStateFlow()
    
    private var currentChatId: String = ""
    
/**
 * Load messages and chat details for a specific chat
 */
fun loadMessages(chatId: String) {
    currentChatId = chatId
    viewModelScope.launch {
        _uiState.value = _uiState.value.copy(
            isLoading = true,
            error = null
        )

        try {
            // Load chat details and messages in parallel
            val chatDetailsDeferred = async { repository.getChatDetails(chatId) }
            val messagesDeferred = async { repository.getMessages(chatId) }

            val chatDetailsResult = chatDetailsDeferred.await()
            val messagesResult = messagesDeferred.await()

            val chatDetails = chatDetailsResult.getOrNull()
            val messages = messagesResult.getOrNull()
            val error = chatDetailsResult.exceptionOrNull()?.message ?: messagesResult.exceptionOrNull()?.message

            _uiState.value = _uiState.value.copy(
                messages = messages ?: emptyList(),
                chatDetails = chatDetails,
                isLoading = false,
                error = error ?: if (messages == null && chatDetails == null) "Unknown error" else null
            )
        } catch (e: Exception) {
            _uiState.value = _uiState.value.copy(
                messages = emptyList(),
                chatDetails = null,
                isLoading = false,
                error = e.message ?: "Unknown error"
            )
        }
    }
}
    
    /**
     * Send a new message
     */
    fun sendMessage(content: String) {
        if (content.isBlank() || currentChatId.isEmpty()) return
        
        viewModelScope.launch {
            repository.sendMessage(currentChatId, content).fold(
                onSuccess = { message ->
                    // Add the new message to the current list
                    val currentMessages = _uiState.value.messages
                    _uiState.value = _uiState.value.copy(
                        messages = currentMessages + message,
                        error = null
                    )
                },
                onFailure = { exception ->
                    _uiState.value = _uiState.value.copy(
                        error = exception.message ?: "Failed to send message"
                    )
                }
            )
        }
    }
    
    /**
     * Refresh messages
     */
    fun refreshMessages() {
        if (currentChatId.isNotEmpty()) {
            loadMessages(currentChatId)
        }
    }
}

/**
 * UI state for chat detail
 */
data class ChatDetailUiState(
    val messages: List<Message> = emptyList(),
    val chatDetails: Chat? = null,
    val isLoading: Boolean = false,
    val error: String? = null
)
