package com.truelokal.vetra.navigation

enum class navGraph {
    Splash,
    Onboarding,
    ComponentTesting,
    Home,
    Login,
    Signup,
    WhomToSetupQuestion,
    ProfileSetupQuestions,
    ForgotPassword,
    VerifyYourNumber,
    SetNewPassword,
    TermsAndConditions,
    PrivacyPolicy,
    OtpScreen,
}

val navGraph.route: String
    get() = name.lowercase()