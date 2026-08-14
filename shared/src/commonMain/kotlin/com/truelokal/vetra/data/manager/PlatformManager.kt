package com.truelokal.vetra.data.manager

enum class Platform {
    Android,
    Ios
}

expect fun getPlatform(): Platform