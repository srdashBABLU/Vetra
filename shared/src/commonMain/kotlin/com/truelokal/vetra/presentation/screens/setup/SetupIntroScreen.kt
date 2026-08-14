package com.truelokal.vetra.presentation.screens.setup

import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.outlined.BusinessCenter
import androidx.compose.material.icons.outlined.Camera
import androidx.compose.material.icons.outlined.CameraFront
import androidx.compose.material.icons.outlined.Check
import androidx.compose.material.icons.outlined.Groups
import androidx.compose.material.icons.outlined.LeaveBagsAtHome
import androidx.compose.material.icons.outlined.Person
import androidx.compose.material.icons.outlined.SupervisedUserCircle
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavController
import androidx.navigation.compose.rememberNavController
import com.truelokal.vetra.data.manager.urbanist_fontFamily
import com.truelokal.vetra.navigation.navGraph
import com.truelokal.vetra.navigation.route
import com.truelokal.vetra.presentation.theme.VetraMainColors

@Composable
@Preview(showBackground = true)
fun SetupIntroScreen(
    innerPaddingValues: PaddingValues = PaddingValues(0.dp),
    navController: NavController = rememberNavController()
){
    Column(
        modifier = Modifier.fillMaxSize().padding(innerPaddingValues).padding(16.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center
    ) {
        Spacer(Modifier.width(1.dp).weight(1f))
        Card(
            modifier = Modifier.size(100.dp),
            colors = CardDefaults.cardColors(if (isSystemInDarkTheme()) VetraMainColors.blue950 else VetraMainColors.blue100),
            shape = CircleShape
        ) {
            Row(
                modifier = Modifier.fillMaxSize(),
                horizontalArrangement = Arrangement.Center,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Icon(
                    imageVector = Icons.Outlined.SupervisedUserCircle,
                    contentDescription = null,
                    modifier = Modifier.size(60.dp)
                )
            }
        }
        Spacer(Modifier.height(36.dp))
        Text(
            text = "Now, let's get to know about you.",
            fontWeight = FontWeight.SemiBold,
            fontFamily = urbanist_fontFamily(),
            fontSize = 28.sp,
            lineHeight = 28.sp,
            maxLines = 2,
            softWrap = true,
            overflow = TextOverflow.Ellipsis,
            textAlign = TextAlign.Center
        )
        Spacer(Modifier.height(8.dp))
        Text(
            text = "Just a few details about who you are, your background, and what you're looking for. It takes about 3 minutes.",
            fontSize = 18.sp,
            fontFamily = urbanist_fontFamily(),
            fontWeight = FontWeight.Normal,
            textAlign = TextAlign.Center,
            modifier = Modifier.padding(start = 8.dp, end = 8.dp)
        )
        Spacer(Modifier.height(32.dp))
        Row(
            modifier = Modifier.fillMaxWidth().padding(start = 8.dp, end = 8.dp),
            horizontalArrangement = Arrangement.SpaceEvenly,
            verticalAlignment = Alignment.CenterVertically
        ) {
            Column(
                horizontalAlignment = Alignment.CenterHorizontally,
                verticalArrangement = Arrangement.Center
            ) {
                Icon(
                    imageVector = Icons.Outlined.Person,
                    contentDescription = null,
                    tint = if(isSystemInDarkTheme()) VetraMainColors.blue400 else VetraMainColors.blue700
                )
                Text(
                    text = "Basics",
                    fontSize = 14.sp,
                    maxLines = 1,
                    softWrap = true,
                    fontFamily = urbanist_fontFamily(),
                    fontWeight = FontWeight.SemiBold
                )
            }
            Column(
                horizontalAlignment = Alignment.CenterHorizontally,
                verticalArrangement = Arrangement.Center
            ) {
                Icon(
                    imageVector = Icons.Outlined.Groups,
                    contentDescription = null,
                    tint = if(isSystemInDarkTheme()) VetraMainColors.blue400 else VetraMainColors.blue700
                )
                Text(
                    text = "Community",
                    fontSize = 14.sp,
                    maxLines = 1,
                    softWrap = true,
                    fontFamily = urbanist_fontFamily(),
                    fontWeight = FontWeight.SemiBold
                )
            }
            Column(
                horizontalAlignment = Alignment.CenterHorizontally,
                verticalArrangement = Arrangement.Center
            ) {
                Icon(
                    imageVector = Icons.Outlined.BusinessCenter,
                    contentDescription = null,
                    tint = if(isSystemInDarkTheme()) VetraMainColors.blue400 else VetraMainColors.blue700
                )
                Text(
                    text = "Career",
                    fontSize = 14.sp,
                    maxLines = 1,
                    softWrap = true,
                    fontFamily = urbanist_fontFamily(),
                    fontWeight = FontWeight.SemiBold
                )
            }
            Column(
                horizontalAlignment = Alignment.CenterHorizontally,
                verticalArrangement = Arrangement.Center
            ) {
                Icon(
                    imageVector = Icons.Outlined.CameraFront,
                    contentDescription = null,
                    tint = if(isSystemInDarkTheme()) VetraMainColors.blue400 else VetraMainColors.blue700
                )
                Text(
                    text = "Photo",
                    fontSize = 14.sp,
                    maxLines = 1,
                    softWrap = true,
                    fontFamily = urbanist_fontFamily(),
                    fontWeight = FontWeight.SemiBold
                )
            }
        }
        Spacer(Modifier.width(1.dp).weight(0.8f))
        Button(
            onClick = {
                navController.navigate(navGraph.SetUpScreen.route){
                    popUpTo(navGraph.SetUpScreen.route) {
                        inclusive = true
                    }
                }
            },
            modifier = Modifier.fillMaxWidth().height(50.dp),
            colors = ButtonDefaults.buttonColors(MaterialTheme.colorScheme.onBackground)
        ){
            Text(
                text = "Let's begin",
                fontFamily = urbanist_fontFamily(),
                fontWeight = FontWeight.SemiBold,
                fontSize = 16.sp,
                softWrap = true,
                color = MaterialTheme.colorScheme.background
            )
        }
    }
}