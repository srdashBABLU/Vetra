package com.truelokal.vetra.presentation.components.messages.model

enum class MessageEvent {
    None,
    Reply,
    Forward,
    Edit,
    Delete,
    UserJoined,
    UserLeft,
    UserRemoved,
    UserPromoted,
    UserDemoted,
    GroupCreated,
    GroupNameChanged,
    GroupImageChanged,
    Notification
}