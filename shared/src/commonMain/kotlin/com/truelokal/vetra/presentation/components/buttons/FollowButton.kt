package com.truelokal.vetra.presentation.components.buttons

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.TextUnit
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.truelokal.vetra.data.manager.urbanist_fontFamily
import com.truelokal.vetra.presentation.theme.VetraMainColors

@Composable
@Preview(showBackground = true)
fun FollowButton(
    enabled: Boolean = true,
    status: FollowStatus = FollowStatus.Follow,
    onClick: () -> Unit = {},
    horizontalPaddingValues: Dp = 0.dp,
    verticalPaddingValues: Dp = 4.dp,
    height: Dp = 34.dp,
    fontFamily: FontFamily = urbanist_fontFamily(),
    fontWeight: FontWeight = FontWeight.Bold,
    fontSize: TextUnit = 14.sp,
    lineHeight: TextUnit = 14.sp,
    text: String = when (status) {
        FollowStatus.Follow -> "Follow"
        FollowStatus.Following -> "Following"
        FollowStatus.Requested -> "Requested"
    },
    textColor: Color = when (status) {
        FollowStatus.Follow -> MaterialTheme.colorScheme.onBackground
        FollowStatus.Following -> MaterialTheme.colorScheme.onBackground
        FollowStatus.Requested -> MaterialTheme.colorScheme.onBackground
    },
    backgroundColor: Color = when (status) {
        FollowStatus.Follow -> if(!isSystemInDarkTheme()) VetraMainColors.starDust200 else VetraMainColors.starDust800
        FollowStatus.Following -> if(!isSystemInDarkTheme()) VetraMainColors.starDust300 else VetraMainColors.starDust700
        FollowStatus.Requested -> if(!isSystemInDarkTheme()) VetraMainColors.starDust300 else VetraMainColors.starDust700
    },
    shape: RoundedCornerShape = RoundedCornerShape(6.dp),
    borderStroke: BorderStroke = BorderStroke(
        0.dp,
        MaterialTheme.colorScheme.onBackground
    )
) {
    Button(
        modifier = Modifier.padding(
            horizontal = horizontalPaddingValues,
            vertical = verticalPaddingValues
        ).height(height),
        enabled = enabled,
        onClick = onClick,
        colors = ButtonDefaults.buttonColors(backgroundColor),
        shape = shape,
//        border = borderStroke
    ) {
        Text(
            text = text,
            color = textColor,
            fontFamily = fontFamily,
            fontWeight = fontWeight,
            fontSize = fontSize,
            lineHeight = lineHeight
        )
    }
}

enum class FollowStatus {
    Follow,
    Following,
    Requested
}