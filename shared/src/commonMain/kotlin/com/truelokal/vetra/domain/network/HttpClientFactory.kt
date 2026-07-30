package com.truelokal.vetra.domain.network

import io.ktor.client.HttpClient
import io.ktor.client.HttpClientConfig
import io.ktor.client.plugins.HttpTimeout
import io.ktor.client.plugins.contentnegotiation.ContentNegotiation
import io.ktor.client.plugins.logging.LogLevel
import io.ktor.client.plugins.logging.Logging
import io.ktor.serialization.kotlinx.json.json

expect fun createHttpClient(): HttpClient

fun HttpClientConfig<*>.configureClient() {

    install(ContentNegotiation) {
        json()
    }

    install(HttpTimeout) {
        requestTimeoutMillis = 15000
    }

    install(Logging) {
        level = LogLevel.ALL
    }
}