package com.truelokal.vetra.presentation.screens.verification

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
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.outlined.Timer
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.remember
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
import com.russhwolf.settings.Settings
import com.truelokal.vetra.data.app.AppSettings
import com.truelokal.vetra.data.manager.urbanist_fontFamily
import com.truelokal.vetra.navigation.navGraph
import com.truelokal.vetra.navigation.route
import com.truelokal.vetra.presentation.theme.VetraMainColors

@Composable
@Preview(showBackground = true)
fun VerificationSubmittedScreen(
    innerPaddingValues: PaddingValues = PaddingValues(0.dp),
    navController: NavController = rememberNavController(),
    appSettings : AppSettings = AppSettings(remember {
        Settings()
    })
) {
    Column(
        modifier = Modifier.fillMaxSize().padding(innerPaddingValues)
            .padding(start = 12.dp, end = 12.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center
    ) {
        Spacer(Modifier.height(36.dp))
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
                    imageVector = Icons.Outlined.Timer,
                    contentDescription = null,
                    modifier = Modifier.size(60.dp)
                )
            }
        }
        Spacer(Modifier.height(36.dp))
        Text(
            text = "Verification submitted.",
            fontWeight = FontWeight.SemiBold,
            fontFamily = urbanist_fontFamily(),
            fontSize = 28.sp,
            lineHeight = 28.sp,
            maxLines = 2,
            softWrap = true,
            overflow = TextOverflow.Ellipsis,
            textAlign = TextAlign.Center
        )
        Spacer(Modifier.height(14.dp))
        Text(
            text = "Your ID, selfie, and linked profile are being reviewed. This usually takes 24 to 48 hours — we'll notify you as soon as it's done.",
            fontSize = 18.sp,
            fontFamily = urbanist_fontFamily(),
            fontWeight = FontWeight.Normal,
            textAlign = TextAlign.Center,
            modifier = Modifier.padding(start = 8.dp, end = 8.dp)
        )
        Spacer(Modifier.height(12.dp))
        Text(
            text = "You can explore the app while your profile is under review — some features unlock once you're verified.",
            fontSize = 14.sp,
            fontFamily = urbanist_fontFamily(),
            fontWeight = FontWeight.Normal,
            textAlign = TextAlign.Center,
            modifier = Modifier.padding(start = 16.dp, end = 16.dp)
        )
        Spacer(Modifier.height(30.dp))
        Button(
            onClick = {
                appSettings.setVerificationCompleted(true)
                navController.navigate(navGraph.Home.route) {
                    popUpTo(0) {
                        inclusive = true
                    }

                    launchSingleTop = true
                }
            },
            modifier = Modifier.fillMaxWidth().height(50.dp),
            colors = ButtonDefaults.buttonColors(MaterialTheme.colorScheme.onBackground)
        ) {
            Text(
                text = "Continue",
                fontFamily = urbanist_fontFamily(),
                fontWeight = FontWeight.SemiBold,
                fontSize = 16.sp,
                softWrap = true,
                color = MaterialTheme.colorScheme.background
            )
        }
        Spacer(Modifier.height(12.dp))
    }
}