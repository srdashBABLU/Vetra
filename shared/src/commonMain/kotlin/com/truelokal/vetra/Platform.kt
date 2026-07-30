package com.truelokal.vetra

interface Platform {
    val name: String
}

expect fun getPlatform(): Platform