package com.truelokal.vetra.presentation.components.pills

import androidx.compose.foundation.clickable
import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.capitalize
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
fun StatusPill(
    status: UserStatus = UserStatus.ACTIVE,
    width : Dp = if(status.toString().length > 2){
        60.dp + status.toString().length*5.dp
    } else {
        60.dp
    },
    color: Color = if(isSystemInDarkTheme()){
        when(status){
            UserStatus.ACTIVE -> VetraMainColors.Green950
            UserStatus.IN_REVIEW -> VetraMainColors.Orange950
            UserStatus.SUSPENDED -> VetraMainColors.red950
            UserStatus.NOT_STARTED -> VetraMainColors.starDust950
            UserStatus.DELETED -> VetraMainColors.red950
            UserStatus.DISABLED -> VetraMainColors.Orange950
        }
    } else {
        when(status){
            UserStatus.ACTIVE -> VetraMainColors.Green100
            UserStatus.IN_REVIEW -> VetraMainColors.Orange100
            UserStatus.SUSPENDED -> VetraMainColors.red100
            UserStatus.NOT_STARTED -> VetraMainColors.starDust100
            UserStatus.DELETED -> VetraMainColors.red100
            UserStatus.DISABLED -> VetraMainColors.Orange100
        }
    },
    textColor : Color =  if(!isSystemInDarkTheme()){
        when(status){
            UserStatus.ACTIVE -> VetraMainColors.Green950
            UserStatus.IN_REVIEW -> VetraMainColors.Orange950
            UserStatus.SUSPENDED -> VetraMainColors.red950
            UserStatus.NOT_STARTED -> VetraMainColors.starDust950
            UserStatus.DELETED -> VetraMainColors.red950
            UserStatus.DISABLED -> VetraMainColors.Orange950
        }
    } else {
        when(status){
            UserStatus.ACTIVE -> VetraMainColors.Green100
            UserStatus.IN_REVIEW -> VetraMainColors.Orange100
            UserStatus.SUSPENDED -> VetraMainColors.red100
            UserStatus.NOT_STARTED -> VetraMainColors.starDust100
            UserStatus.DELETED -> VetraMainColors.red100
            UserStatus.DISABLED -> VetraMainColors.Orange100
        }
    },
    onClick : () -> Unit = {}
){
    Card(
        modifier = Modifier
            .height(30.dp)
            .width(width)
            .clip(RoundedCornerShape(32.dp))
            .clickable(onClick = onClick),
        shape = RoundedCornerShape(32.dp),
        colors = CardDefaults.cardColors(color)
    ) {
        Row(
            modifier = Modifier.fillMaxHeight().width(width),
            horizontalArrangement = Arrangement.Center,
            verticalAlignment = Alignment.CenterVertically
        ) {
            Text(
                text = status
                    .toString()
                    .lowercase()
                    .replaceFirstChar { if (it.isLowerCase()) it.titlecase() else it.toString() },
                fontSize = 14.sp,
                lineHeight = 14.sp,
                maxLines = 1,
                fontFamily = urbanist_fontFamily(),
                fontWeight = FontWeight.SemiBold,
                softWrap = true,
                color = textColor
            )
        }
    }
}

enum class UserStatus {
    ACTIVE,
    IN_REVIEW,
    SUSPENDED,
    NOT_STARTED,
    DELETED,
    DISABLED
}