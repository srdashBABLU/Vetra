package com.truelokal.vetra.presentation.screens.main.components.message_items

import androidx.compose.foundation.clickable
import androidx.compose.foundation.combinedClickable
import androidx.compose.foundation.interaction.MutableInteractionSource
import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.aspectRatio
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.outlined.AccountCircle
import androidx.compose.material.icons.outlined.BrokenImage
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavController
import androidx.navigation.compose.rememberNavController
import coil3.compose.AsyncImage
import coil3.compose.LocalPlatformContext
import coil3.compose.SubcomposeAsyncImage
import coil3.request.ImageRequest
import com.truelokal.vetra.data.manager.HapticManager
import com.truelokal.vetra.data.manager.dashedCircleBorder
import com.truelokal.vetra.data.manager.rememberPlatformContext
import com.truelokal.vetra.data.manager.urbanist_fontFamily
import com.truelokal.vetra.data.util.formatNumber
import com.truelokal.vetra.navigation.navGraph
import com.truelokal.vetra.navigation.route
import com.truelokal.vetra.presentation.theme.VetraMainColors
import io.kamel.image.KamelImage
import io.kamel.image.asyncPainterResource

@Composable
@Preview(showBackground = true)
fun MessageListItem(
    navController: NavController = rememberNavController(),
    name : String = "Sarah Jenkins",
    lastMessage : String = "hey lets go out sometime.",
    lastMessageTime : String = "10:42 AM",
    unreadMessagesCount : Int = 10,
    isLast : Boolean = false
){
    val interactionSource = remember { MutableInteractionSource() }
    Row(
        modifier = Modifier.fillMaxWidth().clickable(
            onClick = {
                navController.navigate(navGraph.ChatScreen.route)
            },
            interactionSource = interactionSource,
            indication = null
        ).padding(bottom = 6.dp, top = 6.dp),
        horizontalArrangement = Arrangement.SpaceBetween,
        verticalAlignment = Alignment.CenterVertically
    ) {
        Row(
            horizontalArrangement = Arrangement.Start,
            verticalAlignment = Alignment.CenterVertically
        ) {
            PersonCircle(navController, onClick = {})
            Spacer(Modifier.width(6.dp))
            Column(
                horizontalAlignment = Alignment.Start,
                verticalArrangement = Arrangement.Center
            ) {
                Text(
                    text = name,
                    fontFamily = urbanist_fontFamily(),
                    fontWeight = FontWeight.SemiBold,
                    fontSize = 18.sp,
                    lineHeight = 18.sp,
                    maxLines = 1,
                    softWrap = true
                )
                Text(
                    text = lastMessage.take(32),
                    fontFamily = urbanist_fontFamily(),
                    fontWeight = FontWeight.SemiBold,
                    fontSize = 14.sp,
                    lineHeight = 14.sp,
                    maxLines = 1,
                    softWrap = true
                )
            }
        }
        Column(
            horizontalAlignment = Alignment.End
        ) {
            Text(
                text = lastMessageTime,
                fontFamily = urbanist_fontFamily(),
                fontWeight = FontWeight.SemiBold,
                fontSize = 10.sp,
                lineHeight = 10.sp,
                maxLines = 1,
                softWrap = true
            )
            if(unreadMessagesCount > 0){
                Card(
                    modifier = Modifier,
                    colors = CardDefaults.cardColors(if(isSystemInDarkTheme()) VetraMainColors.blue700 else VetraMainColors.blue300),
                    shape = RoundedCornerShape(18.dp)
                ) {
                    Text(
                        text = formatNumber(unreadMessagesCount),
                        fontFamily = urbanist_fontFamily(),
                        fontWeight = FontWeight.SemiBold,
                        fontSize = 10.sp,
                        lineHeight = 10.sp,
                        maxLines = 1,
                        softWrap = true,
                        modifier = Modifier.padding(start = 6.dp, end = 6.dp, top = 2.dp, bottom = 2.dp)
                    )
                }
            }
        }
    }
    if(!isLast){
        HorizontalDivider()
    }
}

@Composable
@Preview(showBackground = true)
fun PersonCircle(
    navController: NavController = rememberNavController(),
    imageUrl : String = "https://images.ctfassets.net/h6goo9gw1hh6/2sNZtFAWOdP1lmQ33VwRN3/24e953b920a9cd0ff2e1d587742a2472/1-intro-photo-final.jpg?w=1200&h=992&fl=progressive&q=70&fm=jpg",
    hasStatus : Boolean = true,
    borderColor: Color = if(hasStatus) VetraMainColors.blue600 else VetraMainColors.starDust300,
    borderWidth : Dp = 2.dp,
    height : Dp = 56.dp,
    onClick : () -> Unit = {}
){
    val context = rememberPlatformContext()
    Card(
        modifier = Modifier
            .height(height)
            .aspectRatio(1f)
            .clip(CircleShape)
            .combinedClickable(
                onClick = onClick,
                onLongClick = {
                    HapticManager.vibrate(context)
                    navController.navigate(navGraph.ChatProfileScreen.route)
                }
            )
            .dashedCircleBorder(width = borderWidth, color = borderColor, dashLength = 4.dp, gapLength = 0.dp)
            .padding(3.dp),
        shape = CircleShape,
        colors = CardDefaults.cardColors()
    ) {
        SubcomposeAsyncImage(
            model = ImageRequest.Builder(
                LocalPlatformContext.current
            )
                .data(imageUrl)
                .build(),

            contentDescription = null,

            modifier = Modifier.fillMaxSize(),

            contentScale = ContentScale.Crop,

            loading = {
                CircularProgressIndicator(
                    modifier = Modifier.size(18.dp)
                )
            },

            error = {
                Icon(
                    imageVector = Icons.Outlined.AccountCircle,
                    contentDescription = "Failed to load image"
                )
            }
        )
    }
}