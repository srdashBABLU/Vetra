package com.truelokal.vetra.presentation.screens.main.components.posts

import androidx.compose.foundation.clickable
import androidx.compose.foundation.interaction.MutableInteractionSource
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.aspectRatio
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.rounded.Comment
import androidx.compose.material.icons.outlined.BrokenImage
import androidx.compose.material.icons.rounded.Comment
import androidx.compose.material.icons.rounded.Favorite
import androidx.compose.material.icons.rounded.Share
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.Icon
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.scale
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.truelokal.vetra.data.manager.urbanist_fontFamily
import com.truelokal.vetra.presentation.components.buttons.FollowButton
import com.truelokal.vetra.presentation.components.buttons.FollowStatus
import com.truelokal.vetra.presentation.components.cards.avatar.AvatarCircle
import com.truelokal.vetra.presentation.components.cards.avatar.AvatarCircleType
import com.truelokal.vetra.presentation.theme.VetraMainColors
import io.kamel.image.KamelImage
import io.kamel.image.asyncPainterResource
import io.ktor.sse.SPACE

@Composable
@Preview(showBackground = true)
fun HomeScreenSinglePost(
    name : String = "alisha02910",
    profileImageUrl : String = "https://encrypted-tbn0.gstatic.com/images?q=tbn:ANd9GcRroerK-GDVgI3XNQsbCNMqqC2_mOEvch2rFAVgDUrHRDuIXNs8CeDg35Td&s=10",
    verified : Boolean = true,
    infoShort : String = "Ai Content",
    postImage : String = "https://encrypted-tbn0.gstatic.com/images?q=tbn:ANd9GcTLl6NdZe3LMNsP1WlrZIHYyCmcxD9-lJFUjVeWDP_rvQ&s",
    likeCount : Int = 0,
    commentCount : Int = 0,
    shareCount : Int = 0,
    description : String = "Find & Download Free Graphic Resources for User profile Vectors, Stock Photos & PSD files. ✓ Free for commercial use ✓ High Quality Images",
    postedAgo : String = "1 hour ago"
){
    val shortDescription = if(description.length > 64) description.take(64)+".." else description
    var descriptionOpen by remember { mutableStateOf(false) }
    val interactionSource = remember { MutableInteractionSource() }

    Column(
        modifier = Modifier.fillMaxWidth().padding(bottom = 6.dp),
        horizontalAlignment = Alignment.Start,
        verticalArrangement = Arrangement.spacedBy(12.dp)
    ) {
        Row(
            modifier = Modifier.fillMaxWidth().padding(start = 8.dp, end = 8.dp),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically
        ){
            Row(
                horizontalArrangement = Arrangement.Start,
                verticalAlignment = Alignment.CenterVertically
            ) {
                AvatarCircle(
                    type = AvatarCircleType.Small,
                    imageUrl = profileImageUrl
                ) {  }
                Spacer(Modifier.width(4.dp))
                Column (
                    horizontalAlignment = Alignment.Start,
                    verticalArrangement = Arrangement.SpaceEvenly
                ){
                    Text(
                        text = name.take(32),
                        fontFamily = urbanist_fontFamily(),
                        fontSize = 16.sp,
                        lineHeight = 16.sp,
                        maxLines = 1,
                        fontWeight = FontWeight.SemiBold,
                        softWrap = true
                    )
                    Text(
                        text = infoShort.take(42),
                        fontFamily = urbanist_fontFamily(),
                        fontSize = 14.sp,
                        lineHeight = 14.sp,
                        maxLines = 1,
                        fontWeight = FontWeight.Normal,
                        softWrap = true
                    )
                }
            }
            Row {
                FollowButton(status = FollowStatus.Follow)
            }
        }
        KamelImage(
            resource = {
                asyncPainterResource(postImage)
            },
            contentDescription = null,
            modifier = Modifier.scale(1.05f).fillMaxWidth().aspectRatio(1f),
            onLoading = {
                CircularProgressIndicator()
            },
            onFailure = {
                Icon(
                    imageVector = Icons.Outlined.BrokenImage,
                    contentDescription = "Failed to load image"
                )
            },
            contentScale = ContentScale.Crop
        )
        Row(
            modifier = Modifier.fillMaxWidth().padding(top = 10.dp),
            horizontalArrangement = Arrangement.Start,
            verticalAlignment = Alignment.CenterVertically
        ) {
            Spacer(Modifier.width(4.dp))
            Icon(
                imageVector = Icons.Rounded.Favorite,
                contentDescription = null
            )
            Spacer(Modifier.width(10.dp))
            Icon(
                imageVector = Icons.AutoMirrored.Rounded.Comment,
                contentDescription = null
            )
            Spacer(Modifier.width(10.dp))
            Icon(
                imageVector = Icons.Rounded.Share,
                contentDescription = null
            )
        }
        Column {
            Text(
                text = if(descriptionOpen) description else shortDescription,
                fontFamily = urbanist_fontFamily(),
                fontSize = 14.sp,
                lineHeight = 14.sp,
                fontWeight = FontWeight.Normal,
                softWrap = true,
                modifier = Modifier.clickable(
                    onClick = { descriptionOpen = true },
                    interactionSource = interactionSource,
                    indication = null
                )
            )
            if(descriptionOpen){
                Text(
                    text = "hide",
                    fontFamily = urbanist_fontFamily(),
                    fontSize = 14.sp,
                    lineHeight = 14.sp,
                    fontWeight = FontWeight.Normal,
                    softWrap = true,
                    modifier = Modifier.clickable(
                        onClick = { descriptionOpen = false },
                        interactionSource = interactionSource,
                        indication = null,
                    ),
                    color = VetraMainColors.blue500
                )
            }
            Spacer(Modifier.height(4.dp))
            Text(
                text = postedAgo,
                fontFamily = urbanist_fontFamily(),
                fontSize = 14.sp,
                lineHeight = 14.sp,
                fontWeight = FontWeight.SemiBold,
                softWrap = true,
                color = VetraMainColors.starDust500
            )
        }
    }

}