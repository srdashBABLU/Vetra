package com.truelokal.vetra.presentation.screens.main.components.message_items.chat

import androidx.compose.animation.AnimatedVisibility
import androidx.compose.animation.core.FastOutLinearInEasing
import androidx.compose.animation.core.FastOutSlowInEasing
import androidx.compose.animation.core.tween
import androidx.compose.animation.fadeIn
import androidx.compose.animation.fadeOut
import androidx.compose.animation.scaleIn
import androidx.compose.animation.scaleOut
import androidx.compose.animation.slideInHorizontally
import androidx.compose.animation.slideOutHorizontally
import androidx.compose.foundation.clickable
import androidx.compose.foundation.interaction.MutableInteractionSource
import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.ime
import androidx.compose.foundation.layout.imePadding
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.lazy.rememberLazyListState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.outlined.Add
import androidx.compose.material.icons.rounded.Add
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Text
import androidx.compose.material3.TextField
import androidx.compose.material3.TextFieldDefaults
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateListOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavController
import androidx.navigation.compose.rememberNavController
import com.truelokal.vetra.data.manager.urbanist_fontFamily
import com.truelokal.vetra.navigation.navGraph
import com.truelokal.vetra.navigation.route
import com.truelokal.vetra.presentation.components.buttons.IconBackButton
import com.truelokal.vetra.presentation.theme.VetraMainColors
import io.github.vinceglb.filekit.dialogs.FileKitType
import io.github.vinceglb.filekit.dialogs.compose.rememberFilePickerLauncher
import org.jetbrains.compose.resources.painterResource
import vetra.shared.generated.resources.Res
import vetra.shared.generated.resources.share

@Composable
@Preview(showBackground = true)
fun ChatScreen(
    innerPaddingValues: PaddingValues = PaddingValues(0.dp),
    navController: NavController = rememberNavController(),
    name: String = "Ananya Thakur"
) {
    val messages = remember {
        mutableStateListOf(
            ChatMessage(
                id = 1,
                message = "Hey! How are you?",
                timestamp = "10:20 AM",
                type = MessageType.Received
            ),
            ChatMessage(
                id = 2,
                message = "I'm doing great! How about you?",
                timestamp = "10:21 AM",
                type = MessageType.Sent
            )
        )
    }
    val interactionSource = remember { MutableInteractionSource() }
    val listState = rememberLazyListState()
    var message by remember { mutableStateOf("") }

    val imagePicker = rememberFilePickerLauncher(
        type = FileKitType.Image
    ) { file ->

        if (file != null) {
            // Selected file
        }
    }

    // Scroll to the latest message when the screen opens
    LaunchedEffect(messages.size) {
        if (messages.isNotEmpty()) {
            listState.scrollToItem(messages.lastIndex)
        }
    }
    Column(
        modifier = Modifier
            .fillMaxSize().imePadding()
            .padding(innerPaddingValues)
            .padding(horizontal = 16.dp)
    ) {
        Row(
            modifier = Modifier.fillMaxWidth().padding(bottom = 6.dp),
            horizontalArrangement = Arrangement.Start,
            verticalAlignment = Alignment.CenterVertically
        ) {
            IconBackButton(
                onClick = {
                    navController.popBackStack()
                }
            )
            Spacer(
                Modifier.width(10.dp)
            )
            Text(
                text = name.take(26),
                fontFamily = urbanist_fontFamily(),
                fontWeight = FontWeight.SemiBold,
                fontSize = 20.sp,
                maxLines = 1,
                modifier = Modifier.clickable(
                    onClick = {
                        navController.navigate(navGraph.ChatProfileScreen.route)
                    },
                    interactionSource = interactionSource,
                    indication = null
                )
            )
        }
        LazyColumn(
            modifier = Modifier.fillMaxWidth().weight(1f),
            state = listState,
            verticalArrangement = Arrangement.spacedBy(6.dp),
            contentPadding = PaddingValues(
                top = 16.dp,
                bottom = 16.dp
            )
        ) {
            items(
                items = messages,
                key = { it.id }
            ) { message ->
                ChatBubble(
                    type = message.type,
                    message = message.message,
                    timeStamp = message.timestamp
                )
            }
            item{
                ImageBubble(
                    navController = navController,
                    imageUrl = "https://gratisography.com/wp-content/uploads/2025/05/gratisography-moon-robot-800x525.jpg"
                )
            }
            item {
                ImageBubble(
                    navController,
                    imageUrl = "https://img2.wallspic.com/crops/1/6/5/1/8/181561/181561-outcrop-outcrop_dispensary_red_rocks-open_front_crop_top-geology-t_shirt-7680x4320.jpg",
                    type = MessageType.Received
                )
            }
            item{
                TypingBubble()
            }
        }
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.spacedBy(6.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {

            // ADD BUTTON
            AnimatedVisibility(
                visible = message.isEmpty(),

                enter =
                    fadeIn(
                        animationSpec = tween(
                            durationMillis = 160,
                            delayMillis = 40,
                            easing = FastOutSlowInEasing
                        )
                    ) +
                            scaleIn(
                                initialScale = 0.85f,
                                animationSpec = tween(
                                    durationMillis = 180,
                                    delayMillis = 20,
                                    easing = FastOutSlowInEasing
                                )
                            ) +
                            slideInHorizontally(
                                initialOffsetX = { -it / 2 },
                                animationSpec = tween(
                                    durationMillis = 180,
                                    delayMillis = 20,
                                    easing = FastOutSlowInEasing
                                )
                            ),

                exit =
                    fadeOut(
                        animationSpec = tween(
                            durationMillis = 130,
                            easing = FastOutLinearInEasing
                        )
                    ) +
                            scaleOut(
                                targetScale = 0.85f,
                                animationSpec = tween(
                                    durationMillis = 130,
                                    easing = FastOutLinearInEasing
                                )
                            ) +
                            slideOutHorizontally(
                                targetOffsetX = { -it / 2 },
                                animationSpec = tween(
                                    durationMillis = 130,
                                    easing = FastOutLinearInEasing
                                )
                            )
            ) {
                Card(
                    modifier = Modifier
                        .size(40.dp)
                        .clip(CircleShape)
                        .clickable {
                            imagePicker.launch()
                        },
                    shape = CircleShape,
                    colors = CardDefaults.cardColors(
                        containerColor = Color.Transparent
                    )
                ) {
                    Box(
                        modifier = Modifier.fillMaxSize(),
                        contentAlignment = Alignment.Center
                    ) {
                        Icon(
                            imageVector = Icons.Rounded.Add,
                            contentDescription = "Add",
                            modifier = Modifier.size(24.dp)
                        )
                    }
                }
            }


            // TEXT FIELD
            OutlinedTextField(
                value = message,
                onValueChange = {
                    message = it
                },
                modifier = Modifier.weight(1f),
                shape = RoundedCornerShape(32.dp),
                placeholder = {
                    Text(
                        text = "message..",
                        fontFamily = urbanist_fontFamily(),
                        fontWeight = FontWeight.SemiBold,
                        fontSize = 16.sp,
                        lineHeight = 16.sp
                    )
                },
                singleLine = false,
                maxLines = 2,
                colors = TextFieldDefaults.colors(
                    focusedContainerColor =
                        if (isSystemInDarkTheme())
                            VetraMainColors.starDust900
                        else
                            VetraMainColors.starDust100,

                    unfocusedContainerColor =
                        if (isSystemInDarkTheme())
                            VetraMainColors.starDust900
                        else
                            VetraMainColors.starDust100
                )
            )


            // SEND BUTTON
            AnimatedVisibility(
                visible = message.isNotEmpty(),

                enter =
                    fadeIn(
                        animationSpec = tween(
                            durationMillis = 160,
                            delayMillis = 40,
                            easing = FastOutSlowInEasing
                        )
                    ) +
                            scaleIn(
                                initialScale = 0.85f,
                                animationSpec = tween(
                                    durationMillis = 180,
                                    delayMillis = 20,
                                    easing = FastOutSlowInEasing
                                )
                            ) +
                            slideInHorizontally(
                                initialOffsetX = { it / 2 },
                                animationSpec = tween(
                                    durationMillis = 180,
                                    delayMillis = 20,
                                    easing = FastOutSlowInEasing
                                )
                            ),

                exit =
                    fadeOut(
                        animationSpec = tween(
                            durationMillis = 130,
                            easing = FastOutLinearInEasing
                        )
                    ) +
                            scaleOut(
                                targetScale = 0.85f,
                                animationSpec = tween(
                                    durationMillis = 130,
                                    easing = FastOutLinearInEasing
                                )
                            ) +
                            slideOutHorizontally(
                                targetOffsetX = { it / 2 },
                                animationSpec = tween(
                                    durationMillis = 130,
                                    easing = FastOutLinearInEasing
                                )
                            )
            ) {
                Card(
                    modifier = Modifier
                        .size(40.dp)
                        .clip(CircleShape)
                        .clickable {
                            messages.add(
                                ChatMessage(
                                    id = messages[messages.size - 1].id + 1,
                                    message = message,
                                    timestamp = "10:20 AM",
                                    type = MessageType.Sent
                                )
                            )
                            message = ""
                        },
                    colors = CardDefaults.cardColors(
                        containerColor = MaterialTheme.colorScheme.onBackground
                    ),
                    shape = CircleShape
                ) {
                    Box(
                        modifier = Modifier.fillMaxSize(),
                        contentAlignment = Alignment.Center
                    ) {
                        Icon(
                            painter = painterResource(Res.drawable.share),
                            contentDescription = null,
                            tint = MaterialTheme.colorScheme.background
                        )
                    }
                }
            }
        }
    }

}