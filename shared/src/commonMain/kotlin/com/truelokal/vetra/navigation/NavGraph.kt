package com.truelokal.vetra.navigation

enum class navGraph {
    Splash,
    Onboarding,
    ComponentTesting,
    Home,
    Community,
    Matrimony,
    Messages,
    ChatProfileScreen,
    ChatScreen,
    Account,
    Login,
    Signup,
    SetUpIntroScreen,
    SetUpScreen,
    VerificationIntroScreen,
    VerificationScreen,
    VerificationSubmittedScreen,
    WhomToSetupQuestion,
    ProfileSetupQuestions,
    ForgotPassword,
    VerifyYourNumber,
    SetNewPassword,
    SetNewPasswordSuccess,
    TermsAndConditions,
    PrivacyPolicy,
    PreferencesScreen,
    OtpScreen,
    ImageViewerScreen,
}

val navGraph.route: String
    get() = name.lowercase()

val navGraph.imageViewerRoute: String
    get() = "${navGraph.ImageViewerScreen.route}/{imageUrl}"