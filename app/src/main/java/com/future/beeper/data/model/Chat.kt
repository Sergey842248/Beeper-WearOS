package com.future.beeper.data.model

import com.google.gson.annotations.SerializedName

/**
 * Data class representing a chat/conversation in the Beeper API
 * Updated to match actual Beeper API structure
 */
data class Chat(
    @SerializedName("id")
    val id: String,
    
    @SerializedName("localChatID")
    val localChatID: String,
    
    @SerializedName("accountID")
    val accountID: String,
    
    @SerializedName("network")
    val network: String,
    
    @SerializedName("title")
    val title: String,
    
    @SerializedName("type")
    val type: String,
    
    @SerializedName("participants")
    val participants: Participants,
    
    @SerializedName("lastActivity")
    val lastActivity: String,
    
    @SerializedName("unreadCount")
    val unreadCount: Int = 0,
    
    @SerializedName("lastReadMessageSortKey")
    val lastReadMessageSortKey: Long,
    
    @SerializedName("isArchived")
    val isArchived: Boolean,
    
    @SerializedName("isMuted")
    val isMuted: Boolean,
    
    @SerializedName("isPinned")
    val isPinned: Boolean,
    
    @SerializedName("preview")
    val preview: MessagePreview?
)

/**
 * Data class representing participants structure in Beeper API
 */
data class Participants(
    @SerializedName("items")
    val items: List<Participant>,
    
    @SerializedName("hasMore")
    val hasMore: Boolean,
    
    @SerializedName("total")
    val total: Int
)

/**
 * Data class representing a participant in a chat
 * Updated to match actual Beeper API structure
 */
data class Participant(
    @SerializedName("id")
    val id: String,
    
    @SerializedName("fullName")
    val fullName: String,
    
    @SerializedName("imgURL")
    val imgURL: String?,
    
    @SerializedName("isVerified")
    val isVerified: Boolean,
    
    @SerializedName("cannotMessage")
    val cannotMessage: Boolean,
    
    @SerializedName("isSelf")
    val isSelf: Boolean,
    
    @SerializedName("isAdmin")
    val isAdmin: Boolean,
    
    @SerializedName("isNetworkBot")
    val isNetworkBot: Boolean,
    
    @SerializedName("isPending")
    val isPending: Boolean,
    
    @SerializedName("hasExited")
    val hasExited: Boolean,
    
    @SerializedName("phoneNumber")
    val phoneNumber: String?,
    
    @SerializedName("username")
    val username: String?
)

/**
 * Data class representing a message preview
 */
data class MessagePreview(
    @SerializedName("id")
    val id: String,
    
    @SerializedName("chatID")
    val chatID: String,
    
    @SerializedName("accountID")
    val accountID: String,
    
    @SerializedName("senderID")
    val senderID: String,
    
    @SerializedName("senderName")
    val senderName: String,
    
    @SerializedName("timestamp")
    val timestamp: String,
    
    @SerializedName("sortKey")
    val sortKey: Long,
    
    @SerializedName("text")
    val text: String,
    
    @SerializedName("isSender")
    val isSender: Boolean,
    
    @SerializedName("isUnread")
    val isUnread: Boolean
)
