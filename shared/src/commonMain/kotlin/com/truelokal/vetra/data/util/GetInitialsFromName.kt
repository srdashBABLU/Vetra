package com.truelokal.vetra.data.util

fun getInitials(name: String): String {
    val parts = name.trim().split(Regex("\\s+"))

    return when (parts.size) {
        0 -> ""
        1 -> parts.first().first().uppercase()
        else -> "${parts.first().first()}${parts.last().first()}".uppercase()
    }
}