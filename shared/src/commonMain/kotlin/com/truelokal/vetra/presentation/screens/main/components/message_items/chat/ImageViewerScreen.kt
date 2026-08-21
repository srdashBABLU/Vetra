package com.truelokal.vetra.presentation.screens.main.components.message_items.chat

import androidx.compose.animation.core.FastOutSlowInEasing
import androidx.compose.animation.core.animateFloatAsState
import androidx.compose.animation.core.tween
import androidx.compose.foundation.background
import androidx.compose.foundation.gestures.detectTapGestures
import androidx.compose.foundation.gestures.detectTransformGestures
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.rounded.ArrowBack
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.graphicsLayer
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.input.pointer.pointerInput
import androidx.compose.ui.unit.dp
import androidx.navigation.NavController
import coil3.compose.AsyncImage
import com.truelokal.vetra.presentation.components.buttons.IconBackButton

@Composable
fun ImageViewerScreen(
    innerPaddingValues: PaddingValues,
    imageUrl: String,
    onBack: () -> Unit
) {
    var scale by remember { mutableFloatStateOf(1f) }
    var offset by remember { mutableStateOf(Offset.Zero) }

    val animatedScale by animateFloatAsState(
        targetValue = scale,
        animationSpec = tween(
            durationMillis = 200,
            easing = FastOutSlowInEasing
        ),
        label = "image_scale"
    )

    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(Color.Black)
            .pointerInput(Unit) {

                detectTransformGestures { _, pan, zoom, _ ->

                    // Zoom
                    scale = (scale * zoom)
                        .coerceIn(1f, 5f)

                    // Pan only when zoomed
                    if (scale > 1f) {
                        offset += pan
                    } else {
                        offset = Offset.Zero
                    }
                }
            }
            .pointerInput(Unit) {

                detectTapGestures(
                    onDoubleTap = {

                        scale = if (scale > 1f) {
                            1f
                        } else {
                            2.5f
                        }

                        if (scale == 1f) {
                            offset = Offset.Zero
                        }
                    }
                )
            }
    ) {

        AsyncImage(
            model = imageUrl,
            contentDescription = "Full screen image",

            modifier = Modifier
                .fillMaxSize()
                .graphicsLayer {
                    scaleX = animatedScale
                    scaleY = animatedScale

                    translationX = offset.x
                    translationY = offset.y
                },
            contentScale = ContentScale.Fit
        )

        // Back button
//        IconButton(
//            onClick = onBack,
//            modifier = Modifier
//                .padding(16.dp)
//                .align(Alignment.TopStart)
//                .background(
//                    color = Color.Black.copy(alpha = 0.45f),
//                    shape = CircleShape
//                )
//        ) {
//
//            Icon(
//                imageVector = Icons.AutoMirrored.Rounded.ArrowBack,
//                contentDescription = "Back",
//                tint = Color.White
//            )
//        }

        Row(
            modifier = Modifier.fillMaxWidth().padding(innerPaddingValues).padding(start = 16.dp, end = 16.dp)
        ) {
            IconBackButton(
                onClick = onBack,
                invert = true
            )
        }
    }
}