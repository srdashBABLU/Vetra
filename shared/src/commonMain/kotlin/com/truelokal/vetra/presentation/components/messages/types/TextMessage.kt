package com.truelokal.vetra.presentation.components.messages.types

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.truelokal.vetra.presentation.components.cards.avatar.AvatarCircle

@Composable
fun TextMessage(
    message: String,
    time: String,
    isMine: Boolean,
    modifier: Modifier = Modifier,
    sender: String? = null,
    avatarUrl: String? = null,
    showAvatar: Boolean = !isMine,
    showSender: Boolean = !isMine
) {
    Row(
        modifier = modifier.fillMaxWidth(),
        horizontalArrangement = if (isMine) {
            Arrangement.End
        } else {
            Arrangement.Start
        },
        verticalAlignment = Alignment.Top
    ) {

        if (!isMine) {

            if (showAvatar) {
                AvatarCircle(
                    imageUrl = avatarUrl,
                    name = sender ?: "U",
                    imageSize = 34.dp
                )
            } else {
                Spacer(Modifier.width(34.dp))
            }

            Spacer(Modifier.width(8.dp))
        }

        Surface(
            color = if (isMine)
                MaterialTheme.colorScheme.primary
            else
                MaterialTheme.colorScheme.surfaceVariant,

            shape = RoundedCornerShape(
                topStart = if (isMine) 18.dp else 4.dp,
                topEnd = if (isMine) 18.dp else 18.dp,
                bottomStart = 18.dp,
                bottomEnd = if (isMine) 4.dp else 18.dp
            )
        ) {

            Column(
                modifier = Modifier.padding(12.dp)
            ) {

                if (!isMine && showSender && sender != null) {

                    Text(
                        text = sender,
                        style = MaterialTheme.typography.labelMedium,
                        color = MaterialTheme.colorScheme.primary
                    )

                    Spacer(Modifier.height(4.dp))
                }

                Text(
                    text = message,
                    color = if (isMine)
                        MaterialTheme.colorScheme.onPrimary
                    else
                        MaterialTheme.colorScheme.onSurfaceVariant
                )

                Spacer(Modifier.height(6.dp))

                Text(
                    text = time,
                    style = MaterialTheme.typography.labelSmall,
                    color = if (isMine)
                        MaterialTheme.colorScheme.onPrimary.copy(alpha = .7f)
                    else
                        MaterialTheme.colorScheme.onSurfaceVariant.copy(alpha = .7f),
                    modifier = Modifier.align(Alignment.End)
                )
            }
        }
    }
}