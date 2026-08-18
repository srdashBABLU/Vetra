package com.truelokal.vetra.data.app

import com.russhwolf.settings.Settings

class AppSettings(
    private val settings: Settings
) {
    companion object {
        private const val KEY_ONBOARDING_COMPLETED = "onboarding_completed"
        private const val KEY_LOGGED_IN = "logged_in"
        private const val SETUP = "setup"
        private const val VERIFICATION = "verification"
    }

    // Onboarding
    fun isOnboardingCompleted(): Boolean {
        return settings.getBoolean(
            KEY_ONBOARDING_COMPLETED,
            false
        )
    }
    fun setOnboardingCompleted(completed: Boolean) {
        settings.putBoolean(
            KEY_ONBOARDING_COMPLETED,
            completed
        )
    }

    // Login
    fun isLoggedIn(): Boolean {
        return settings.getBoolean(
            KEY_LOGGED_IN,
            false
        )
    }
    fun setLoggedIn(loggedIn: Boolean) {
        settings.putBoolean(
            KEY_LOGGED_IN,
            loggedIn
        )
    }

    // Setup
    fun isSetupCompleted(): Boolean {
        return settings.getBoolean(
            SETUP,
            false
        )
    }
    fun setSetupCompleted(completed: Boolean) {
        settings.putBoolean(
            SETUP,
            completed
        )
    }

    // Verification
    fun isVerificationCompleted(): Boolean {
        return settings.getBoolean(
            VERIFICATION,
            false
        )
    }
    fun setVerificationCompleted(completed: Boolean) {
        settings.putBoolean(
            VERIFICATION,
            completed
        )
    }
}