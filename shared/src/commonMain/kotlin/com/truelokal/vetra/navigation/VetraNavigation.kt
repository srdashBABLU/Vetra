package com.truelokal.vetra.navigation

import androidx.compose.animation.AnimatedContentTransitionScope
import androidx.compose.animation.core.FastOutSlowInEasing
import androidx.compose.animation.core.tween
import androidx.compose.animation.fadeIn
import androidx.compose.animation.fadeOut
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.runtime.Composable
import androidx.compose.runtime.remember
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.navigation.NavHostController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.russhwolf.settings.Settings
import com.truelokal.vetra.data.app.AppSettings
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
import com.truelokal.vetra.presentation.screens.main.AccountScreen
import com.truelokal.vetra.presentation.screens.main.CommunityScreen
import com.truelokal.vetra.presentation.screens.main.HomeScreen
import com.truelokal.vetra.presentation.screens.main.MatrimonyScreen
import com.truelokal.vetra.presentation.screens.main.MessageScreen
import com.truelokal.vetra.presentation.screens.main.components.message_items.ChatProfileScreen
import com.truelokal.vetra.presentation.screens.main.components.message_items.chat.ChatScreen
import com.truelokal.vetra.presentation.screens.offboarding.AccountDeactivatedScreen
import com.truelokal.vetra.presentation.screens.offboarding.AccountDeletedScreen
import com.truelokal.vetra.presentation.screens.offboarding.ConfirmAccountDeletion
import com.truelokal.vetra.presentation.screens.offboarding.OffboardingScreen1
import com.truelokal.vetra.presentation.screens.offboarding.OffboardingScreen2
import com.truelokal.vetra.presentation.screens.offboarding.OffboardingScreen3
import com.truelokal.vetra.presentation.screens.setup.SetupIntroScreen
import com.truelokal.vetra.presentation.screens.setup.SetupScreen
import com.truelokal.vetra.presentation.screens.verification.VerificationIntroScreen
import com.truelokal.vetra.presentation.screens.verification.VerificationScreen
import com.truelokal.vetra.presentation.screens.verification.VerificationSubmittedScreen

@Composable
@Preview(showBackground = true)
fun VetraNavigation(
    innerPaddingValues: PaddingValues = PaddingValues(0.dp),
    navController: NavHostController = rememberNavController(),
    appSettings : AppSettings = AppSettings(remember {
        Settings()
    })
) {
    NavHost(
        navController = navController,
        startDestination = navGraph.OffBoarding1.route,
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
            SplashScreen(navController, innerPaddingValues, appSettings)
        }
        composable(navGraph.Onboarding.route) {
            OnboardingScreen(innerPaddingValues, navController, appSettings)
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
            SetupScreen(innerPaddingValues, navController, appSettings)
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
            VerificationSubmittedScreen(innerPaddingValues, navController, appSettings)
        }

        // Legal
        composable(navGraph.PreferencesScreen.route) {
            PreferencesScreen(innerPaddingValues, navController)
        }

        composable(navGraph.Login.route) {
            SignInScreen(innerPaddingValues, navController, appSettings)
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

        // Main Screens
        // Home Screen
        composable (navGraph.Home.route){
            HomeScreen(innerPaddingValues, navController)
        }
        // Community Screen
        composable(navGraph.Community.route) {
            CommunityScreen(innerPaddingValues, navController)
        }
        // Matrimony screen
        composable(navGraph.Matrimony.route) {
            MatrimonyScreen(innerPaddingValues, navController)
        }
        // Messages screen
        composable(navGraph.Messages.route) {
            MessageScreen(innerPaddingValues, navController)
        }
        composable(navGraph.ChatProfileScreen.route) {
            ChatProfileScreen(innerPaddingValues = innerPaddingValues, navController)
        }
        composable(navGraph.ChatScreen.route) {
            ChatScreen(innerPaddingValues, navController)
        }
        // Account screen
        composable(navGraph.Account.route) {
            AccountScreen(innerPaddingValues, navController)
        }


        // Offboarding screens
        composable (navGraph.OffBoarding1.route){
            OffboardingScreen1(innerPaddingValues, navController)
        }
        composable (navGraph.OffBoarding2.route){
            OffboardingScreen2(innerPaddingValues, navController)
        }
        composable (navGraph.OffBoarding3.route){
            OffboardingScreen3(innerPaddingValues, navController)
        }
        composable(navGraph.ConfirmAccountDeletionScreen.route) {
            ConfirmAccountDeletion(innerPaddingValues, navController)
        }
        composable(navGraph.AccountDeactivatedScreen.route) {
            AccountDeactivatedScreen(innerPaddingValues, navController)
        }
        composable (navGraph.AccountDeletedScreen.route){
            AccountDeletedScreen(innerPaddingValues, navController)
        }
    }
}