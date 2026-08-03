package com.truelokal.vetra.presentation.components.buttons

import androidx.compose.foundation.BorderStroke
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
    enabled : Boolean = true,
    status: FollowStatus = FollowStatus.Follow,
    onClick : () -> Unit = {},
    horizontalPaddingValues: Dp = 0.dp,
    verticalPaddingValues: Dp = 4.dp,
    height: Dp = 34.dp,
    fontFamily: FontFamily = urbanist_fontFamily(),
    fontWeight: FontWeight = FontWeight.Bold,
    fontSize : TextUnit = 14.sp,
    lineHeight : TextUnit = 14.sp,
    text : String = when(status){
        FollowStatus.Follow -> "Follow"
        FollowStatus.Following -> "Following"
        FollowStatus.Requested -> "Requested"
    },
    textColor : Color = when(status){
        FollowStatus.Follow -> MaterialTheme.colorScheme.onPrimary
        FollowStatus.Following -> MaterialTheme.colorScheme.onBackground
        FollowStatus.Requested -> MaterialTheme.colorScheme.onPrimary.copy(0.6f)
    },
    backgroundColor : Color = when(status){
        FollowStatus.Follow -> MaterialTheme.colorScheme.primary
        FollowStatus.Following -> MaterialTheme.colorScheme.background
        FollowStatus.Requested -> MaterialTheme.colorScheme.primary.copy(0.6f)
    },
    shape: RoundedCornerShape = RoundedCornerShape(6.dp),
    borderStroke: BorderStroke = BorderStroke(0.7.dp, MaterialTheme.colorScheme.onBackground.copy(0.6f))
){
    Button(
        modifier = Modifier.padding(horizontal = horizontalPaddingValues, vertical =  verticalPaddingValues).height(height),
        enabled = enabled,
        onClick = onClick,
        colors = ButtonDefaults.buttonColors(backgroundColor),
        shape = shape,
        border = borderStroke
    ){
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

enum class FollowStatus{
    Follow,
    Following,
    Requested
}