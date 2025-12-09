package com.future.beeper.presentation.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.future.beeper.data.model.Chat
import com.future.beeper.data.repository.BeeperRepository
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch
import javax.inject.Inject

/**
 * ViewModel for managing chat list state
 */
@HiltViewModel
class ChatListViewModel @Inject constructor(
    private val repository: BeeperRepository
) : ViewModel() {
    
    private val _uiState = MutableStateFlow(ChatListUiState())
    val uiState: StateFlow<ChatListUiState> = _uiState.asStateFlow()
    
    init {
        loadChats()
    }
    
    /**
     * Load all chats from repository
     */
    fun loadChats() {
        viewModelScope.launch {
            _uiState.value = _uiState.value.copy(
                isLoading = true,
                error = null
            )
            
            repository.getChats().fold(
                onSuccess = { chats ->
                    _uiState.value = _uiState.value.copy(
                        chats = chats,
                        isLoading = false,
                        error = null
                    )
                },
                onFailure = { exception ->
                    _uiState.value = _uiState.value.copy(
                        isLoading = false,
                        error = exception.message ?: "Unknown error"
                    )
                }
            )
        }
    }
    
    /**
     * Refresh chats
     */
    fun refreshChats() {
        loadChats()
    }
}

/**
 * UI state for chat list
 */
data class ChatListUiState(
    val chats: List<Chat> = emptyList(),
    val isLoading: Boolean = false,
    val error: String? = null
)
