package com.truelokal.vetra.data.util

fun formatNumber(number: Int): String {
    return when {
        number <= 9_999 -> addCommas(number)
        number < 1_000_000 -> formatCompact(number / 1_000.0, "K")
        number < 1_000_000_000 -> formatCompact(number / 1_000_000.0, "M")
        else -> formatCompact(number / 1_000_000_000.0, "B")
    }
}

private fun formatCompact(value: Double, suffix: String): String {
    val rounded = kotlin.math.round(value * 10) / 10

    return if (rounded % 1.0 == 0.0) {
        "${rounded.toInt()}$suffix"
    } else {
        "${rounded}$suffix"
    }
}

private fun addCommas(number: Int): String {
    val str = number.toString()
    val result = StringBuilder()

    str.forEachIndexed { index, char ->
        if (index > 0 && (str.length - index) % 3 == 0) {
            result.append(',')
        }
        result.append(char)
    }

    return result.toString()
}