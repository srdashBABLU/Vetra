package com.truelokal.vetra.presentation.components.badge

import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.TextUnit
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.truelokal.vetra.data.manager.urbanist_fontFamily

@Composable
@Preview(showBackground = true)
fun VerifiedBadgeWithText(
    verified : Boolean = true,
    onClick : () -> Unit = {},
    scale: Float = 1f,
    fontFamily: FontFamily = urbanist_fontFamily(),
    fontWeight: FontWeight = FontWeight.SemiBold,
    fontSize : TextUnit = 16.sp,
    lineHeight : TextUnit = 16.sp
){
    Card(
        modifier = Modifier
            .width(if(verified) 100.dp else 150.dp)
            .height(30.dp)
            .clip(RoundedCornerShape(6.dp))
            .clickable(onClick = onClick),
        colors = CardDefaults.cardColors(Color.Transparent),
        shape = RoundedCornerShape(6.dp)
    ) {
        Row(
            modifier = Modifier.fillMaxSize(),
            horizontalArrangement = Arrangement.Center,
            verticalAlignment = Alignment.CenterVertically
        ) {
            VerifiedBadge(
                verified = verified,
                scale = scale
            )
            Spacer(Modifier.width(2.dp))
            Text(
                text = if(verified) "Verified" else "Not Verified",
                color = if(verified) MaterialTheme.colorScheme.primary else Color.Gray.copy(0.7f),
                fontFamily = fontFamily,
                fontWeight = fontWeight,
                fontSize = fontSize,
                lineHeight = lineHeight
            )
        }
    }
}