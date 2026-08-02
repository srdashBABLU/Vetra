package com.truelokal.vetra.presentation.components.chips

import androidx.compose.foundation.clickable
import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.outlined.Badge
import androidx.compose.material.icons.outlined.EmojiEvents
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.scale
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.compose.ui.unit.times
import com.truelokal.vetra.data.manager.urbanist_fontFamily
import com.truelokal.vetra.presentation.theme.VetraMainColors

@Composable
@Preview(showBackground = true)
fun ReputationChip(
    data: String = "68",
    onClick : () -> Unit = {},
    horizontalPaddingValues: Dp = 2.dp,
    verticalPaddingValues: Dp = 6.dp,
    width : Dp = if(data.length > 2){
        60.dp + data.length*5.dp + verticalPaddingValues
    } else {
        60.dp
    },
    color : Color = if (isSystemInDarkTheme()) VetraMainColors.Green300 else VetraMainColors.Green700
){
    Card(
        modifier = Modifier
            .height(30.dp)
            .clip(RoundedCornerShape(6.dp))
            .clickable(onClick = onClick),
        colors = CardDefaults.cardColors(
            if (isSystemInDarkTheme()) VetraMainColors.Green950 else VetraMainColors.Green200
        ),
        shape = RoundedCornerShape(6.dp),
        elevation = CardDefaults.cardElevation(2.dp)
    ) {
        Row(
            modifier = Modifier
                .fillMaxHeight()
                .width(width)
                .padding(horizontal = horizontalPaddingValues, vertical = verticalPaddingValues),
            horizontalArrangement = Arrangement.Center,
            verticalAlignment = Alignment.CenterVertically
        ) {
            Icon(
                imageVector = Icons.Outlined.EmojiEvents,
                contentDescription = "Reputation Badge",
                modifier = Modifier.scale(0.8f),
                tint = color
            )
            Spacer(Modifier.width(2.dp))
            Text(
                text = data,
                fontFamily = urbanist_fontFamily(),
                fontWeight = FontWeight.SemiBold,
                fontSize = 14.sp,
                lineHeight = 14.sp,
                maxLines = 1,
                softWrap = true,
                modifier = Modifier,
                color = color
            )
        }
    }
}