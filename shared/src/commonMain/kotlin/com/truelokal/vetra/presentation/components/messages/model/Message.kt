package com.truelokal.vetra.presentation.components.messages.model

data class Message(
    val id: String,
    val senderId: String,
    val senderName: String,
    val senderAvatar: String? = null,
    val isMine: Boolean,
    val type: MessageType,
    val event: MessageEvent = MessageEvent.None,
    val status: MessageStatus = MessageStatus.Sent,
    val text: String? = null,
    val mediaUrl: String? = null,
    val thumbnail: String? = null,
    val fileName: String? = null,
    val fileSize: Long? = null,
    val mimeType: String? = null,
    val createdAt: String
)