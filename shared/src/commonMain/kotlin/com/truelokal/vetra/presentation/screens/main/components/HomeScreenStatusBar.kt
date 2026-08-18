package com.truelokal.vetra.presentation.screens.main.components

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.clickable
import androidx.compose.foundation.combinedClickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.aspectRatio
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.outlined.BrokenImage
import androidx.compose.material.icons.rounded.Add
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavController
import androidx.navigation.compose.rememberNavController
import com.truelokal.vetra.data.manager.HapticManager
import com.truelokal.vetra.data.manager.dashedCircleBorder
import com.truelokal.vetra.data.manager.getPlatform
import com.truelokal.vetra.data.manager.rememberPlatformContext
import com.truelokal.vetra.data.manager.urbanist_fontFamily
import com.truelokal.vetra.presentation.theme.VetraMainColors
import io.kamel.image.KamelImage
import io.kamel.image.asyncPainterResource

@Composable
@Preview(showBackground = true)
fun HomeScreenStatusBar(
    navController: NavController = rememberNavController()
){
    LazyRow(
        modifier = Modifier.height(96.dp),
        horizontalArrangement = Arrangement.spacedBy(12.dp),
        verticalAlignment = Alignment.CenterVertically
    ) {
        item {
            YourStatus(navController = navController)
        }
        item {
            OtherStatus(navController = navController, name = "Subashini Snigdha", imageUrl = "https://encrypted-tbn0.gstatic.com/images?q=tbn:ANd9GcRroerK-GDVgI3XNQsbCNMqqC2_mOEvch2rFAVgDUrHRDuIXNs8CeDg35Td&s=10")
        }
        item {
            OtherStatus(navController = navController, name = "Ashok Mishra")
        }
        item {
            OtherStatus(navController = navController, name = "Kishor Khuntia")
        }
        item {
            OtherStatus(navController = navController, name = "Kshirodh Bhoi")
        }
        item {
            OtherStatus(navController = navController, name = "Kishan Thakur", imageUrl = "https://plus.unsplash.com/premium_photo-1690407617542-2f210cf20d7e?fm=jpg&q=60&w=3000&auto=format&fit=crop&ixlib=rb-4.1.0&ixid=M3wxMjA3fDB8MHxzZWFyY2h8NXx8cHJvZmlsZXxlbnwwfHwwfHx8MA%3D%3D")
        }
        item {
            OtherStatus(navController = navController, name = "Ananya Pandey", hasStatus = false, imageUrl = "https://encrypted-tbn0.gstatic.com/images?q=tbn:ANd9GcRroerK-GDVgI3XNQsbCNMqqC2_mOEvch2rFAVgDUrHRDuIXNs8CeDg35Td&s=10")
        }
        item {
            OtherStatus(navController = navController, hasStatus = false)
        }
        item {
            OtherStatus(navController = navController, hasStatus = false)
        }
        item {
            OtherStatus(navController = navController, hasStatus = false)
        }
        item {
            OtherStatus(navController = navController, hasStatus = false)
        }
    }
}

@Composable
@Preview(showBackground = true)
fun StatusCircle(
    navController: NavController = rememberNavController(),
    imageUrl : String = "",
    hasStatus : Boolean = true,
    borderColor: Color = if(hasStatus) VetraMainColors.blue500 else VetraMainColors.starDust500
){
    val context = rememberPlatformContext()
    Card(
        modifier = Modifier
            .height(78.dp)
            .aspectRatio(1f)
            .padding(3.dp)
            .clip(CircleShape)
            .combinedClickable(onLongClick = {
                HapticManager.vibrate(context)
            }, onClick = {}),
        shape = CircleShape,
        colors = CardDefaults.cardColors(),
        border = BorderStroke(2.dp, borderColor)
    ) {
        Row(
            modifier = Modifier.fillMaxSize(),
            horizontalArrangement = Arrangement.Center,
            verticalAlignment = Alignment.CenterVertically
        ){
            KamelImage(
                resource = {
                    asyncPainterResource(imageUrl)
                },
                contentDescription = null,
                modifier = Modifier,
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
        }
    }
}

@Composable
@Preview(showBackground = true)
fun YourStatusCircle(
    navController: NavController = rememberNavController()
){
    Card(
        modifier = Modifier
            .height(78.dp)
            .aspectRatio(1f)
            .clip(CircleShape)
            .clickable(onClick = {

            })
            .dashedCircleBorder(color = MaterialTheme.colorScheme.onBackground, dashLength = 4.dp, gapLength = 4.dp)
            .padding(3.dp),
        shape = CircleShape,
        colors = CardDefaults.cardColors(),
    ) {
        Row(
            modifier = Modifier.fillMaxSize(),
            horizontalArrangement = Arrangement.Center,
            verticalAlignment = Alignment.CenterVertically
        ){
            Icon(
                imageVector = Icons.Rounded.Add,
                contentDescription = null
            )
        }
    }
}

@Composable
@Preview(showBackground = true)
fun YourStatus(
    name : String = "Your status",
    navController: NavController = rememberNavController()
){
    val cutName = if(name.length > 12) name.take(12) + ".." else name
    Column(
        modifier = Modifier.fillMaxHeight(),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center
    ) {
        YourStatusCircle(navController)
        Spacer(Modifier.height(2.dp))
        Text(
            text = cutName,
            fontFamily = urbanist_fontFamily(),
            fontWeight = FontWeight.SemiBold,
            fontSize = 12.sp,
            lineHeight = 12.sp,
            maxLines = 1,
            softWrap = true
        )
    }
}

@Composable
@Preview(showBackground = true)
fun OtherStatus(
    name : String = "Others status",
    imageUrl: String = "",
    hasStatus: Boolean = true,
    navController: NavController = rememberNavController()
){
    val cutName = if(name.length > 12) name.take(12) + ".." else name
    Column(
        modifier = Modifier.fillMaxHeight(),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center
    ) {
        StatusCircle(navController = navController, imageUrl = imageUrl, hasStatus = hasStatus)
        Spacer(Modifier.height(2.dp))
        Text(
            text = cutName,
            fontFamily = urbanist_fontFamily(),
            fontWeight = FontWeight.SemiBold,
            fontSize = 12.sp,
            lineHeight = 12.sp,
            maxLines = 1,
            softWrap = true
        )
    }
}