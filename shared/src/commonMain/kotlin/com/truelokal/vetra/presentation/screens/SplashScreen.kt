package com.truelokal.vetra.presentation.screens

import androidx.compose.animation.AnimatedVisibility
import androidx.compose.animation.core.Animatable
import androidx.compose.animation.core.FastOutSlowInEasing
import androidx.compose.animation.core.LinearEasing
import androidx.compose.animation.core.RepeatMode
import androidx.compose.animation.core.animateFloat
import androidx.compose.animation.core.infiniteRepeatable
import androidx.compose.animation.core.rememberInfiniteTransition
import androidx.compose.animation.core.tween
import androidx.compose.animation.fadeIn
import androidx.compose.animation.fadeOut
import androidx.compose.animation.slideInVertically
import androidx.compose.animation.slideOutVertically
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.graphicsLayer
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavController
import androidx.navigation.compose.rememberNavController
import com.russhwolf.settings.Settings
import com.truelokal.vetra.data.app.AppSettings
import com.truelokal.vetra.data.manager.HapticManager
import com.truelokal.vetra.data.manager.manrope_fontFamily
import com.truelokal.vetra.data.manager.rememberPlatformContext
import com.truelokal.vetra.data.manager.urbanist_fontFamily
import com.truelokal.vetra.navigation.navGraph
import com.truelokal.vetra.navigation.route
import kotlinx.coroutines.delay
import kotlin.time.Duration.Companion.milliseconds

@Composable
@Preview(showBackground = true)
fun SplashScreen(
    navController: NavController = rememberNavController(),
    innerPaddingValues: PaddingValues = PaddingValues(0.dp),
    appSettings : AppSettings = AppSettings(remember {
        Settings()
    })
) {

    val context = rememberPlatformContext()

    var vetra by remember { mutableStateOf("") }
    var visible by remember { mutableStateOf(false) }

    val Alpha = remember { Animatable(0f) }
    val scale = remember { Animatable(0.85f) }
    val TranslationY = remember { Animatable(60f) }

    val infinite = rememberInfiniteTransition(label = "")

    val breathing by infinite.animateFloat(
        initialValue = 1f,
        targetValue = 1.03f,
        animationSpec = infiniteRepeatable(
            animation = tween(
                durationMillis = 1800,
                easing = FastOutSlowInEasing
            ),
            repeatMode = RepeatMode.Reverse
        ),
        label = ""
    )

    LaunchedEffect(Unit) {

        visible = true

        Alpha.animateTo(
            targetValue = 1f,
            animationSpec = tween(700)
        )

        scale.animateTo(
            targetValue = 1f,
            animationSpec = tween(
                durationMillis = 300,
                easing = LinearEasing
            )
        )

        TranslationY.animateTo(
            targetValue = 0f,
            animationSpec = tween(
                durationMillis = 300,
                easing = FastOutSlowInEasing
            )
        )


        "VETRA".forEach {

            vetra += it

            HapticManager.vibrate(context)

            delay(50.milliseconds)
        }

        delay(1200.milliseconds)

        visible = false

        delay(450.milliseconds)

        if(appSettings.isOnboardingCompleted()){
            if(appSettings.isLoggedIn()){
                if(appSettings.isSetupCompleted()){
                    if(appSettings.isVerificationCompleted()){
                        navController.navigate(navGraph.Home.route) {
                            popUpTo(0) {
                                inclusive = true
                            }
                        }
                    } else {
                        navController.navigate(navGraph.VerificationIntroScreen.route) {
                            popUpTo(0) {
                                inclusive = true
                            }
                        }
                    }
                } else {
                    navController.navigate(navGraph.SetUpIntroScreen.route) {
                        popUpTo(0) {
                            inclusive = true
                        }
                    }
                }
            } else {
                navController.navigate(navGraph.Login.route) {
                    popUpTo(0) {
                        inclusive = true
                    }
                }
            }
        } else {
            navController.navigate(navGraph.Onboarding.route) {
                popUpTo(navGraph.Splash.route) {
                    inclusive = true
                }
            }
        }

    }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(innerPaddingValues),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center
    ) {

        AnimatedVisibility(
            visible = visible,
            enter = fadeIn(
                animationSpec = tween(600)
            ) +
                    slideInVertically(
                        animationSpec = tween(600),
                        initialOffsetY = { 80 }
                    ),
            exit = fadeOut(
                animationSpec = tween(450)
            ) +
                    slideOutVertically(
                        animationSpec = tween(450),
                        targetOffsetY = { -80 }
                    )
        ) {

            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .graphicsLayer {

                        alpha = Alpha.value

                        scaleX = scale.value * breathing
                        scaleY = scale.value * breathing

                        translationY = TranslationY.value

                    },
                horizontalAlignment = Alignment.CenterHorizontally,
                verticalArrangement = Arrangement.Center
            ) {

                Text(
                    text = "Welcome to",
                    fontSize = 24.sp,
                    color = MaterialTheme.colorScheme.onBackground,
                    fontWeight = FontWeight.Normal,
                    fontFamily = urbanist_fontFamily()
                )

                Text(
                    text = vetra,
                    fontSize = 58.sp,
                    letterSpacing = 7.sp,
                    color = MaterialTheme.colorScheme.onBackground,
                    fontWeight = FontWeight.ExtraBold,
                    fontFamily = manrope_fontFamily()
                )

            }

        }

    }

}