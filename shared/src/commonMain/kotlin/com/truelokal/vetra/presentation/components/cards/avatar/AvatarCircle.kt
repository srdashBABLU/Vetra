package com.truelokal.vetra.presentation.components.cards.avatar

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.outlined.PersonOutline
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.TextUnit
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.truelokal.vetra.data.manager.urbanist_fontFamily
import com.truelokal.vetra.data.util.getInitials
import io.kamel.image.KamelImage
import io.kamel.image.asyncPainterResource
import org.jetbrains.compose.resources.DrawableResource
import vetra.shared.generated.resources.Res
import vetra.shared.generated.resources.compose_multiplatform

@Composable
@Preview(showBackground = true)
fun AvatarCircle(
    imageUrl : String? = null,
    name: String = "Deepak Samal",
    type: AvatarCircleType = AvatarCircleType.Medium,
    imageSize : Dp = when(type){
        AvatarCircleType.Small -> 30.dp
        AvatarCircleType.Medium -> 40.dp
        AvatarCircleType.Large -> 70.dp
        AvatarCircleType.ExtraLarge -> 90.dp
    },
    fontSize : TextUnit = when(type){
        AvatarCircleType.Small -> 14.sp
        AvatarCircleType.Medium -> 16.sp
        AvatarCircleType.Large -> 22.sp
        AvatarCircleType.ExtraLarge -> 28.sp
    },
    onClick : () -> Unit = {}
){
    Box(
        modifier = Modifier
            .size(imageSize)
            .clip(CircleShape)
            .background(MaterialTheme.colorScheme.primaryContainer)
            .clickable(onClick = onClick),
        contentAlignment = Alignment.Center
    ) {
        if (!imageUrl.isNullOrBlank()) {

            KamelImage(
                resource = {
                    asyncPainterResource(imageUrl)
                },
                contentDescription = name,
                modifier = Modifier.fillMaxSize(),
                contentScale = ContentScale.Crop,
                onLoading = {
                    CircularProgressIndicator(
                        modifier = Modifier.size(18.dp),
                        strokeWidth = 2.dp
                    )
                },
                onFailure = {
                    Text(
                        text = getInitials(name),
                        fontSize = fontSize,
                        fontFamily = urbanist_fontFamily(),
                        fontWeight = FontWeight.Bold,
                        lineHeight = fontSize,
                        maxLines = 1,
                        softWrap = true,
                        modifier = Modifier,
                        color = MaterialTheme.colorScheme.onBackground
                    )
                }
            )

        } else {
            Text(
                text = getInitials(name),
                fontSize = fontSize,
                fontFamily = urbanist_fontFamily(),
                fontWeight = FontWeight.Bold,
                lineHeight = fontSize,
                maxLines = 1,
                softWrap = true,
                modifier = Modifier,
                color = MaterialTheme.colorScheme.onBackground
            )
        }
    }
}

enum class AvatarCircleType{
    Small,
    Medium,
    Large,
    ExtraLarge
}