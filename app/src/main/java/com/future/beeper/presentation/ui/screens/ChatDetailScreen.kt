package com.future.beeper.presentation.ui.screens

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.LazyListState
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.lazy.rememberLazyListState
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import androidx.hilt.navigation.compose.hiltViewModel
import androidx.wear.compose.material.*
import com.future.beeper.data.model.Chat
import com.future.beeper.data.model.Message
import com.future.beeper.presentation.viewmodel.ChatDetailViewModel
import com.future.beeper.presentation.viewmodel.ChatDetailUiState
import java.text.SimpleDateFormat
import java.util.*

/**
 * Chat detail screen for WearOS
 */
@Composable
fun ChatDetailScreen(
    chatId: String,
    chatName: String,
    onBackClick: () -> Unit,
    viewModel: ChatDetailViewModel = hiltViewModel()
) {
    val uiState by viewModel.uiState.collectAsState()
    
    LaunchedEffect(chatId) {
        viewModel.loadMessages(chatId)
    }
    
    ChatDetailContent(
        uiState = uiState,
        chatName = chatName,
        onBackClick = onBackClick,
        onSendMessage = { message -> viewModel.sendMessage(message) },
        onRefresh = { viewModel.refreshMessages() }
    )
}

@Composable
fun ChatDetailContent(
    uiState: ChatDetailUiState,
    chatName: String,
    onBackClick: () -> Unit,
    onSendMessage: (String) -> Unit,
    onRefresh: () -> Unit
) {
    var messageText by remember { mutableStateOf("") }
    val listState = rememberLazyListState()

    // Track scroll position to show/hide input field
    val showInputField by derivedStateOf {
        // Show input field only when at the bottom (first visible item is 0)
        listState.firstVisibleItemIndex == 0
    }

    Scaffold {
        Box(
            modifier = Modifier
                .fillMaxSize()
                .padding(horizontal = 8.dp) // Reduced horizontal padding, no vertical padding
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

                else -> {
                    Column(
                        modifier = Modifier
                            .fillMaxSize()
                    ) {
                        // Header with chat name - reduced bottom padding
                        Text(
                            text = chatName,
                            style = MaterialTheme.typography.title3,
                            maxLines = 1,
                            overflow = TextOverflow.Ellipsis,
                            modifier = Modifier.padding(bottom = 8.dp)
                        )

                        // Messages list with scroll state
                        MessagesList(
                            messages = uiState.messages,
                            chatDetails = uiState.chatDetails,
                            modifier = Modifier
                                .weight(1f)
                                .fillMaxWidth(),
                            listState = listState
                        )

                        // Message input area - positioned directly below messages, only shown when at bottom
                        if (showInputField) {
                            Column(
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .padding(vertical = 4.dp) // Minimal vertical padding
                            ) {
                                // Message input using Text
                                Text(
                                    text = "Tap to type...",
                                    style = MaterialTheme.typography.body2,
                                    color = MaterialTheme.colors.onSurface.copy(alpha = 0.6f),
                                    modifier = Modifier
                                        .fillMaxWidth()
                                        .padding(vertical = 2.dp) // Minimal padding
                                )

                                // Send message button
                                Button(
                                    onClick = {
                                        // For demo purposes, send a simple message
                                        onSendMessage("Hello from WearOS!")
                                    },
                                    modifier = Modifier
                                        .fillMaxWidth()
                                ) {
                                    Text("Send quick message")
                                }
                            }
                        }
                    }
                }
            }
        }
    }
}

@Composable
fun MessagesList(
    messages: List<Message>,
    chatDetails: Chat?,
    modifier: Modifier = Modifier,
    listState: LazyListState = rememberLazyListState()
) {
    // Auto-scroll to bottom when new messages arrive
    LaunchedEffect(messages.size) {
        if (messages.isNotEmpty()) {
            listState.animateScrollToItem(messages.size - 1)
        }
    }

    LazyColumn(
        modifier = modifier,
        state = listState,
        contentPadding = PaddingValues(vertical = 4.dp),
        verticalArrangement = Arrangement.spacedBy(4.dp)
    ) {
        items(messages) { message ->
            MessageItem(message = message, chatDetails = chatDetails)
        }
    }
}

@Composable
fun MessageItem(
    message: Message,
    chatDetails: Chat?
) {
    val isOwn = message.senderId == "me" // Assume "me" is current user

    // Improved sender name resolution with better fallbacks
    val senderName = resolveSenderName(message, chatDetails, isOwn)

    Row(
        modifier = Modifier.fillMaxWidth(),
        horizontalArrangement = if (isOwn) Arrangement.End else Arrangement.Start
    ) {
        Card(
            modifier = Modifier
                .widthIn(max = 280.dp)
                .padding(horizontal = 8.dp),
            onClick = { }
        ) {
            Column(
                modifier = Modifier
                    .padding(8.dp)
            ) {
                // Sender name (only show for others)
                if (!isOwn) {
                    Text(
                        text = senderName,
                        style = MaterialTheme.typography.caption2,
                        color = MaterialTheme.colors.primary,
                        modifier = Modifier.padding(bottom = 2.dp)
                    )
                }

                // Message content with null safety
                Text(
                    text = message.text ?: "Loading message...",
                    style = MaterialTheme.typography.body2,
                    color = MaterialTheme.colors.onSurface
                )

                // Timestamp
                Text(
                    text = formatTimestamp(message.timestamp),
                    style = MaterialTheme.typography.caption2,
                    color = MaterialTheme.colors.onSurface.copy(alpha = 0.7f),
                    modifier = Modifier.padding(top = 4.dp)
                )
            }
        }
    }
}

/**
 * Improved sender name resolution function with multiple fallback levels
 */
private fun resolveSenderName(message: Message, chatDetails: Chat?, isOwn: Boolean): String {
    if (isOwn) {
        return "You"
    }
    
    if (!isOwn && chatDetails != null) {
        val participant = chatDetails.participants.items.find { it.id == message.senderId }
        
        if (participant != null) {
            if (!participant.fullName.isNullOrBlank()) {
                return participant.fullName
            }
            if (!participant.username.isNullOrBlank()) {
                return participant.username
            }
            if (!participant.phoneNumber.isNullOrBlank()) {
                return participant.phoneNumber
            }
        }
    }
    
    if (!message.senderName.isNullOrBlank()) {
        return message.senderName
    }
    
    if (message.senderId.isNotBlank()) {
        return "User ${message.senderId.take(8)}"
    }
    
    return "Unknown Sender"
}

private fun formatTimestamp(timestamp: String): String {
    return try {
        val inputFormat = SimpleDateFormat("yyyy-MM-dd'T'HH:mm:ss", Locale.getDefault())
        val outputFormat = SimpleDateFormat("HH:mm", Locale.getDefault())
        val date = inputFormat.parse(timestamp)
        outputFormat.format(date ?: Date())
    } catch (e: Exception) {
        "00:00"
    }
}
