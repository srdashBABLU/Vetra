package com.truelokal.vetra.presentation.screens.main.components.message_items.chat

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.offset
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Card
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.truelokal.vetra.data.manager.urbanist_fontFamily

@Composable
@Preview(showBackground = true)
fun ChatBubble(
    type : MessageType = MessageType.Sent,
    message : String = "Hello",
    timeStamp : String = "10:20 am"
){
    val receivedShape = RoundedCornerShape(topEnd = 12.dp, topStart = 12.dp, bottomEnd = 12.dp, bottomStart = 0.dp)
    val sentShape = RoundedCornerShape(topEnd = 12.dp, topStart = 12.dp, bottomEnd = 0.dp, bottomStart = 12.dp)

    Column(
        modifier = Modifier.fillMaxWidth(),
        horizontalAlignment = if(type == MessageType.Received) Alignment.Start else Alignment.End,
        verticalArrangement = Arrangement.Center
    ) {
        Card(
            modifier = if(message.length > 32) Modifier.fillMaxWidth(0.82f) else Modifier,
            shape = if(type == MessageType.Received) receivedShape else sentShape
        ) {
            Text(
                text = message,
                fontSize = 16.sp,
                fontFamily = urbanist_fontFamily(),
                fontWeight = FontWeight.Normal,
                lineHeight = 18.sp,
                softWrap = true,
                textAlign = TextAlign.Start,
                modifier = Modifier.padding(top = 6.dp, bottom = 6.dp, start = 10.dp, end = 10.dp)
            )
        }
        Text(
            text = timeStamp,
            fontSize = 10.sp,
            fontFamily = urbanist_fontFamily(),
            fontWeight = FontWeight.Normal,
            lineHeight = 10.sp,
            softWrap = true,
            textAlign = TextAlign.Start,
            modifier = Modifier.padding(end = 10.dp)
        )
    }
}

enum class MessageType{
    Received,
    Sent
}