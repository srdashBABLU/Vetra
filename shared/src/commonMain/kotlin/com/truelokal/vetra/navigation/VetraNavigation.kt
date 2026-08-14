package com.truelokal.vetra.navigation

import androidx.compose.animation.AnimatedContentTransitionScope
import androidx.compose.animation.core.FastOutSlowInEasing
import androidx.compose.animation.core.tween
import androidx.compose.animation.fadeIn
import androidx.compose.animation.fadeOut
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.runtime.Composable
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.truelokal.vetra.presentation.components.ComponentTestingScreen
import com.truelokal.vetra.presentation.screens.ForgotPasswordScreen
import com.truelokal.vetra.presentation.screens.OnboardingScreen
import com.truelokal.vetra.presentation.screens.PasswordResetSuccess
import com.truelokal.vetra.presentation.screens.SetANewPasswordScreen
import com.truelokal.vetra.presentation.screens.SignInScreen
import com.truelokal.vetra.presentation.screens.SignupScreen
import com.truelokal.vetra.presentation.screens.SplashScreen
import com.truelokal.vetra.presentation.screens.VerifyYourScreen
import com.truelokal.vetra.presentation.screens.WhoIsSettingThisUpScreen
import com.truelokal.vetra.presentation.screens.legal.PreferencesScreen
import com.truelokal.vetra.presentation.screens.setup.SetupIntroScreen
import com.truelokal.vetra.presentation.screens.setup.SetupScreen
import com.truelokal.vetra.presentation.screens.verification.VerificationIntroScreen
import com.truelokal.vetra.presentation.screens.verification.VerificationScreen
import com.truelokal.vetra.presentation.screens.verification.VerificationSubmittedScreen

@Composable
@Preview(showBackground = true)
fun VetraNavigation(
    innerPaddingValues: PaddingValues = PaddingValues(0.dp)
) {
    val navController = rememberNavController()
    NavHost(
        navController = navController,
        startDestination = navGraph.Splash.route,
        enterTransition = {
            slideIntoContainer(
                towards = AnimatedContentTransitionScope.SlideDirection.Left,
                animationSpec = tween(
                    durationMillis = 280,
                    easing = FastOutSlowInEasing
                )
            ) + fadeIn(
                animationSpec = tween(
                    durationMillis = 220
                ),
                initialAlpha = 0.92f
            )
        },
        exitTransition = {
            slideOutOfContainer(
                towards = AnimatedContentTransitionScope.SlideDirection.Left,
                animationSpec = tween(
                    durationMillis = 280,
                    easing = FastOutSlowInEasing
                )
            ) + fadeOut(
                animationSpec = tween(
                    durationMillis = 180
                ),
                targetAlpha = 0.96f
            )
        },
        popEnterTransition = {
            slideIntoContainer(
                towards = AnimatedContentTransitionScope.SlideDirection.Right,
                animationSpec = tween(
                    durationMillis = 280,
                    easing = FastOutSlowInEasing
                )
            ) + fadeIn(
                animationSpec = tween(
                    durationMillis = 220
                ),
                initialAlpha = 0.92f
            )
        },
        popExitTransition = {
            slideOutOfContainer(
                towards = AnimatedContentTransitionScope.SlideDirection.Right,
                animationSpec = tween(
                    durationMillis = 280,
                    easing = FastOutSlowInEasing
                )
            ) + fadeOut(
                animationSpec = tween(
                    durationMillis = 180
                ),
                targetAlpha = 0.96f
            )
        }
    ) {
        composable(navGraph.Splash.route) {
            SplashScreen(navController, innerPaddingValues)
        }
        composable(navGraph.Onboarding.route) {
//            Column(
//                modifier = Modifier
//                    .fillMaxSize()
//                    .padding(innerPaddingValues),
//                horizontalAlignment = Alignment.CenterHorizontally,
//                verticalArrangement = Arrangement.Center
//            ) {
//                Text(
//                    text = "Welcome to the home screen !"
//                )
//            }

            OnboardingScreen(innerPaddingValues, navController)

//
        }

        composable(navGraph.ComponentTesting.route) {
            ComponentTestingScreen(
                innerPaddingValues = innerPaddingValues,
                navController = navController
            )
        }
        composable(navGraph.Signup.route) {
            SignupScreen(innerPaddingValues, navController)
        }

        // Setup screens
        composable(navGraph.SetUpIntroScreen.route) {
            SetupIntroScreen(innerPaddingValues, navController)
        }

        composable(navGraph.SetUpScreen.route) {
            SetupScreen(innerPaddingValues, navController)
        }

        composable(navGraph.WhomToSetupQuestion.route) {
            WhoIsSettingThisUpScreen(innerPaddingValues, navController)
        }

        // Verification Screens
        composable(navGraph.VerificationIntroScreen.route) {
            VerificationIntroScreen(innerPaddingValues, navController)
        }

        composable(navGraph.VerificationScreen.route) {
            VerificationScreen(innerPaddingValues, navController)
        }

        composable(navGraph.VerificationSubmittedScreen.route) {
            VerificationSubmittedScreen(innerPaddingValues, navController)
        }

        // Legal
        composable(navGraph.PreferencesScreen.route) {
            PreferencesScreen(innerPaddingValues, navController)
        }

        composable(navGraph.Login.route) {
            SignInScreen(innerPaddingValues, navController)
        }

        composable(navGraph.ForgotPassword.route) {
            ForgotPasswordScreen(innerPaddingValues, navController)
        }

        composable(navGraph.OtpScreen.route) {
            VerifyYourScreen(innerPaddingValues = innerPaddingValues, navController = navController)
        }

        composable(navGraph.SetNewPassword.route) {
            SetANewPasswordScreen(innerPaddingValues, navController)
        }

        composable(navGraph.SetNewPasswordSuccess.route) {
            PasswordResetSuccess(innerPaddingValues, navController)
        }
    }
}

