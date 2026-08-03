package com.truelokal.vetra.presentation.components.dialogues.unfollow

import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.rounded.PersonRemove
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import com.truelokal.vetra.presentation.components.cards.avatar.AvatarCircle
import com.truelokal.vetra.presentation.components.cards.avatar.AvatarCircleType

@Composable
@Preview(showBackground = true)
fun UnfollowDialogue(
    onConfirm: () -> Unit = {},
    onDismiss: () -> Unit = {},
    userName: String = "Deepak Samal"
) {
    AlertDialog(
        onDismissRequest = onDismiss,
        icon = {
            AvatarCircle(type = AvatarCircleType.Large, imageUrl = "https://plus.unsplash.com/premium_photo-1683121366070-5ceb7e007a97?fm=jpg&q=60&w=3000&auto=format&fit=crop&ixlib=rb-4.1.0&ixid=M3wxMjA3fDB8MHxzZWFyY2h8MXx8dXNlcnxlbnwwfHwwfHx8MA%3D%3D"){}
        },
        title = {
            Text(
                text = "Unfollow $userName?",
                style = MaterialTheme.typography.titleLarge
            )
        },
        text = {
            Text(
                text = "You will no longer see posts, reels, and stories from $userName in your feed. You can follow them again at any time.",
                style = MaterialTheme.typography.bodyMedium,
                textAlign = TextAlign.Center
            )
        },
        dismissButton = {
            OutlinedButton(
                onClick = onDismiss
            ) {
                Text("Cancel")
            }
        },
        confirmButton = {
            Button(
                onClick = onConfirm,
                colors = ButtonDefaults.buttonColors(
                    containerColor = MaterialTheme.colorScheme.error
                )
            ) {
                Text("Unfollow")
            }
        }
    )
}

@Preview(showBackground = true)
@Composable
fun UnfollowDialoguePreview() {
    MaterialTheme {
        var state by remember { mutableStateOf(false) }
        Button(
            onClick = {
                state = true
            }
        ){
            Text(
                text = "Open Dialogue"
            )
        }
        if(state){
            UnfollowDialogue(
                onDismiss = {
                    state = false
                },
                onConfirm = {
                    state = false
                }
            )
        }
    }
}