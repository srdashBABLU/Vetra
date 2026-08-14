package com.truelokal.vetra.data.manager

import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.drawBehind
import androidx.compose.ui.geometry.CornerRadius
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.PaintingStyle.Companion.Stroke
import androidx.compose.ui.graphics.PathEffect
import androidx.compose.ui.graphics.drawscope.Stroke
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp

fun Modifier.dashedCircleBorder(
    width: Dp = 2.dp,
    color: Color = Color.Gray,
    dashLength: Dp = 10.dp,
    gapLength: Dp = 6.dp
) = drawBehind {
    drawCircle(
        color = color,
        style = Stroke(
            width = width.toPx(),
            pathEffect = PathEffect.dashPathEffect(
                floatArrayOf(
                    dashLength.toPx(),
                    gapLength.toPx()
                )
            )
        )
    )
}

fun Modifier.dashedBorder(
    width: Dp = 2.dp,
    color: Color = Color.Gray,
    cornerRadius: Dp = 16.dp,
    dashLength: Dp = 10.dp,
    gapLength: Dp = 6.dp
) = drawBehind {

    drawRoundRect(
        color = color,
        style = Stroke(
            width = width.toPx(),
            pathEffect = PathEffect.dashPathEffect(
                floatArrayOf(
                    dashLength.toPx(),
                    gapLength.toPx()
                )
            )
        ),
        cornerRadius = CornerRadius(cornerRadius.toPx())
    )
}