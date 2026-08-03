package com.truelokal.vetra.presentation.components.messages

import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import com.truelokal.vetra.presentation.components.messages.model.Message
import com.truelokal.vetra.presentation.components.messages.model.MessageType
import com.truelokal.vetra.presentation.components.messages.types.TextMessage

@Composable
fun MessageBubble(
    message: Message,
    modifier: Modifier = Modifier
) {

    when (message.type) {

        MessageType.Text ->
            TextMessage(message = "", time = "09:30", isMine = true)

//        MessageType.Image ->
//            ImageMessage(message)
//
//        MessageType.Video ->
//            VideoMessage(message)
//
//        MessageType.Document ->
//            DocumentMessage(message)
//
//        MessageType.Voice ->
//            VoiceMessage(message)
//
//        MessageType.LinkPreview ->
//            LinkPreviewMessage(message)
//
        else ->
//            UnsupportedMessage(message)
            ""
    }
}