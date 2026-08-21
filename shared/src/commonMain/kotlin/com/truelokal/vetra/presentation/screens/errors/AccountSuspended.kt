package com.truelokal.vetra.presentation.screens.errors

import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.outlined.Lock
import androidx.compose.material.icons.outlined.WifiOff
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Card
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.max
import androidx.compose.ui.unit.sp
import com.truelokal.vetra.data.manager.urbanist_fontFamily

@Composable
@Preview(showBackground = true)
fun AccountSuspendedScreen(
    onRetry : () -> Unit = {},
    reason : String = "Repeated harassment reports.",
    reloading : Boolean = false
){
    Column(
        modifier = Modifier.fillMaxSize(),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center
    ) {
        Card(
            modifier = Modifier.size(70.dp),
            shape = CircleShape
        ) {
            Row(
                modifier = Modifier.fillMaxSize(),
                horizontalArrangement = Arrangement.Center,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Icon(
                    imageVector = Icons.Outlined.Lock,
                    contentDescription = "Account suspended",
                    modifier = Modifier.size(32.dp)
                )
            }
        }
        Spacer(Modifier.height(12.dp))
        Text(
            text = "Your account is temporarily suspended",
            fontFamily = urbanist_fontFamily(),
            fontWeight = FontWeight.SemiBold,
            fontSize = 26.sp,
            maxLines = 2,
            lineHeight = 26.sp,
            softWrap = true,
            textAlign = TextAlign.Center,
            modifier = Modifier.padding(start = 6.dp, end = 6.dp)
        )
        Text(
            text = "Reason: $reason",
            fontFamily = urbanist_fontFamily(),
            fontWeight = FontWeight.SemiBold,
            fontSize = 16.sp,
            lineHeight = 16.sp,
            maxLines = 2,
            softWrap = true,
            textAlign = TextAlign.Center,
            modifier = Modifier.padding(start = 6.dp, end = 6.dp)
        )
        Spacer(Modifier.height(16.dp))
        if (reloading){
            CircularProgressIndicator()
        } else {
            Button(
                onClick = onRetry,
                colors = ButtonDefaults.buttonColors(MaterialTheme.colorScheme.onBackground),
                shape = RoundedCornerShape(12.dp)
            ){
                Text(
                    text = "Appeal this decision",
                    fontWeight = FontWeight.SemiBold,
                    fontFamily = urbanist_fontFamily(),
                    fontSize = 16.sp,
                    maxLines = 1,
                    color = MaterialTheme.colorScheme.background
                )
            }
        }
        Text(
            text = "Contact support",
            fontWeight = FontWeight.SemiBold,
            fontFamily = urbanist_fontFamily(),
            fontSize = 14.sp,
            lineHeight = 14.sp,
            maxLines = 1,
            color = MaterialTheme.colorScheme.onBackground,
            modifier = Modifier.clickable(
                onClick = {}
            )
        )
    }
}