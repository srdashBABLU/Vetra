package com.truelokal.vetra.presentation.screens

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.navigation.NavController
import androidx.navigation.compose.rememberNavController
import com.truelokal.vetra.presentation.theme.VetraMainColors
import kotlinx.coroutines.delay
import kotlin.time.Duration.Companion.milliseconds

@Composable
@Preview(showBackground = true)
fun SplashScreen(
    navController: NavController = rememberNavController(),
    innerPaddingValues: PaddingValues = PaddingValues(0.dp)
){
    LaunchedEffect(Unit){
        delay(300.milliseconds)
        navController.navigate("Home")
    }
    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(VetraMainColors.Mud100)
            .padding(innerPaddingValues),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center
    ) {
        Text(
            text = "Welcome to Vetra"
        )
    }
}