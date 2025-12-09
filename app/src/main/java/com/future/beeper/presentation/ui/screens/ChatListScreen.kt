package com.future.beeper.presentation.ui.screens

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import androidx.hilt.navigation.compose.hiltViewModel
import androidx.wear.compose.material.*
import com.future.beeper.R
import com.future.beeper.data.model.Chat
import com.future.beeper.presentation.viewmodel.ChatListViewModel
import com.future.beeper.presentation.viewmodel.ChatListUiState

/**
 * Chat list screen for WearOS
 */
@Composable
fun ChatListScreen(
    onChatSelected: (String) -> Unit,
    viewModel: ChatListViewModel = hiltViewModel()
) {
    val uiState by viewModel.uiState.collectAsState()
    
    ChatListContent(
        uiState = uiState,
        onChatSelected = onChatSelected,
        onRefresh = { viewModel.refreshChats() }
    )
}

@Composable
fun ChatListContent(
    uiState: ChatListUiState,
    onChatSelected: (String) -> Unit,
    onRefresh: () -> Unit
) {
    Scaffold {
        Box(
            modifier = Modifier
                .fillMaxSize()
                .padding(16.dp)
        ) {
            when {
                uiState.isLoading -> {
                    CircularProgressIndicator(
                        modifier = Modifier.align(Alignment.Center)
                    )
                }
                
                uiState.error != null -> {
                    Column(
                        modifier = Modifier
                            .fillMaxSize(),
                        horizontalAlignment = Alignment.CenterHorizontally,
                        verticalArrangement = Arrangement.Center
                    ) {
                        Text(
                            text = "Error",
                            style = MaterialTheme.typography.title2
                        )
                        Spacer(modifier = Modifier.height(8.dp))
                        Text(
                            text = uiState.error,
                            style = MaterialTheme.typography.body2,
                            textAlign = androidx.compose.ui.text.style.TextAlign.Center
                        )
                        Spacer(modifier = Modifier.height(16.dp))
                        Button(
                            onClick = onRefresh
                        ) {
                            Text("Try Again")
                        }
                    }
                }
                
                uiState.chats.isEmpty() -> {
                    Column(
                        modifier = Modifier
                            .fillMaxSize(),
                        horizontalAlignment = Alignment.CenterHorizontally,
                        verticalArrangement = Arrangement.Center
                    ) {
                        Text(
                            text = "No Chats",
                            style = MaterialTheme.typography.title2
                        )
                        Spacer(modifier = Modifier.height(8.dp))
                        Text(
                            text = "Start a conversation!",
                            style = MaterialTheme.typography.body2,
                            textAlign = androidx.compose.ui.text.style.TextAlign.Center
                        )
                    }
                }
                
                else -> {
                    ChatList(
                        chats = uiState.chats,
                        onChatSelected = onChatSelected
                    )
                }
            }
        }
    }
}

@Composable
fun ChatList(
    chats: List<Chat>,
    onChatSelected: (String) -> Unit
) {
    LazyColumn(
        modifier = Modifier.fillMaxSize(),
        contentPadding = PaddingValues(vertical = 8.dp),
        verticalArrangement = Arrangement.spacedBy(4.dp)
    ) {
        items(chats) { chat ->
            ChatItem(
                chat = chat,
                onClick = { onChatSelected(chat.id) }
            )
        }
    }
}

@Composable
fun ChatItem(
    chat: Chat,
    onClick: () -> Unit
) {
    Card(
        onClick = onClick,
        modifier = Modifier.fillMaxWidth(),
    ) {
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .padding(12.dp)
        ) {
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Text(
                    text = chat.title,
                    style = MaterialTheme.typography.title3,
                    modifier = Modifier.weight(1f),
                    maxLines = 1,
                    overflow = TextOverflow.Ellipsis
                )
                
                if (chat.unreadCount > 0) {
                    Text(
                        text = chat.unreadCount.toString(),
                        style = MaterialTheme.typography.caption2,
                        color = MaterialTheme.colors.primary
                    )
                }
            }
            
            Spacer(modifier = Modifier.height(4.dp))
            
            // Show preview text if available
            if (chat.preview != null) {
                val preview = chat.preview
                Text(
                    text = "${preview.senderName}: ${preview.text}",
                    style = MaterialTheme.typography.body2,
                    maxLines = 1,
                    overflow = TextOverflow.Ellipsis,
                    color = MaterialTheme.colors.onSurfaceVariant
                )
            }
        }
    }
}
