package com.truelokal.vetra.presentation.screens.main.components.message_items.chat

import androidx.compose.foundation.Image
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.heightIn
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.widthIn
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Card
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.ImageBitmap
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavController
import androidx.navigation.compose.rememberNavController
import coil3.compose.AsyncImage
import com.truelokal.vetra.data.manager.urbanist_fontFamily
import com.truelokal.vetra.navigation.navGraph
import com.truelokal.vetra.navigation.route

@Composable
@Preview(showBackground = true)
fun ImageBubble(
    navController: NavController = rememberNavController(),
    type: MessageType = MessageType.Sent,
    imageUrl: String? = null,
    caption: String? = "Check this out!",
    timeStamp: String = "10:20 AM"
) {
    val receivedShape = RoundedCornerShape(
        topEnd = 12.dp,
        topStart = 12.dp,
        bottomEnd = 12.dp,
        bottomStart = 0.dp
    )

    val sentShape = RoundedCornerShape(
        topEnd = 12.dp,
        topStart = 12.dp,
        bottomEnd = 0.dp,
        bottomStart = 12.dp
    )

    Column(
        modifier = Modifier.fillMaxWidth(),
        horizontalAlignment = if (
            type == MessageType.Received
        ) {
            Alignment.Start
        } else {
            Alignment.End
        },
        verticalArrangement = Arrangement.Center
    ) {

        Card(
            modifier = Modifier
                .widthIn(max = 280.dp).clip(
                    if (
                        type == MessageType.Received
                    ) {
                        receivedShape
                    } else {
                        sentShape
                    }
                ).clickable(onClick = {
                    navController.currentBackStackEntry
                        ?.savedStateHandle
                        ?.set(
                            "imageUrl",
                            imageUrl
                        )

                    navController.navigate(
                        navGraph.ImageViewerScreen.route
                    )
                }),
            shape = if (
                type == MessageType.Received
            ) {
                receivedShape
            } else {
                sentShape
            }
        ) {

            Column {

                if (!imageUrl.isNullOrBlank()) {

                    AsyncImage(
                        model = imageUrl,
                        contentDescription = "Image message",
                        modifier = Modifier
                            .fillMaxWidth()
                            .heightIn(
                                min = 150.dp,
                                max = 320.dp
                            ),
                        contentScale = ContentScale.Crop
                    )
                }

                if (!caption.isNullOrBlank()) {

                    Text(
                        text = caption,
                        fontSize = 16.sp,
                        fontFamily = urbanist_fontFamily(),
                        fontWeight = FontWeight.Normal,
                        lineHeight = 18.sp,
                        softWrap = true,
                        modifier = Modifier.padding(
                            start = 10.dp,
                            end = 10.dp,
                            top = 8.dp,
                            bottom = 8.dp
                        )
                    )
                }
            }
        }

        Text(
            text = timeStamp,
            fontSize = 10.sp,
            fontFamily = urbanist_fontFamily(),
            fontWeight = FontWeight.Normal,
            lineHeight = 10.sp,
            modifier = Modifier.padding(
                end = 10.dp
            )
        )
    }
}