package com.truelokal.vetra.presentation.theme

import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Typography
import androidx.compose.material3.darkColorScheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.sp


// ---------- Brand & semantic seed colors (theme-independent) ----------
object VetraColors {
    val BrandBlue        = Color(0xFF2F6FED)
    val BrandBlueDark    = Color(0xFF6E9CFF) // on-dark variant, lighter for contrast

    val SuccessGreen     = Color(0xFF1F9D64)
    val SuccessGreenDark = Color(0xFF4FC98A)

    val WarningAmber     = Color(0xFFC98A1F)
    val WarningAmberDark = Color(0xFFE3AC4E)

    val DangerRed        = Color(0xFFD64545)
    val DangerRedDark    = Color(0xFFE87373)

    val ProGold          = Color(0xFF9C7A1E)
    val ProGoldDark      = Color(0xFFD4B15A)
}

// ---------- Light color scheme ----------
private val LightColors = lightColorScheme(
    primary            = VetraColors.BrandBlue,
    onPrimary          = Color(0xFFFFFFFF),
    primaryContainer   = Color(0xFFE3ECFF),      // bg-accent
    onPrimaryContainer = Color(0xFF16345C),      // text-accent (deep)

    secondary            = VetraColors.ProGold,   // "premium/reputation" accent
    onSecondary          = Color(0xFFFFFFFF),
    secondaryContainer   = Color(0xFFF3E8CE),     // bg-pro
    onSecondaryContainer = Color(0xFF4A3A0E),     // text-pro

    tertiary            = VetraColors.SuccessGreen,
    onTertiary          = Color(0xFFFFFFFF),
    tertiaryContainer   = Color(0xFFDCF3E7),      // bg-success
    onTertiaryContainer = Color(0xFF0D4B2E),      // text-success

    error            = VetraColors.DangerRed,
    onError          = Color(0xFFFFFFFF),
    errorContainer   = Color(0xFFFBE2E2),         // bg-danger
    onErrorContainer = Color(0xFF6E1414),         // text-danger

    background = Color(0xFFF7F8FA),               // surface-1
    onBackground = Color(0xFF1B1E24),              // text-primary

    surface   = Color(0xFFFFFFFF),                 // surface-2 (cards, sheets, screens)
    onSurface = Color(0xFF1B1E24),

    surfaceVariant   = Color(0xFFF0F1F4),          // subtle fills (chips, inputs bg)
    onSurfaceVariant = Color(0xFF5B6270),          // text-secondary

    outline        = Color(0xFFE4E6EA),            // hairline border
    outlineVariant = Color(0xFFCBCED6),            // stronger border (dashed uploads etc.)

    surfaceTint = VetraColors.BrandBlue,
)

// ---------- Dark color scheme ----------
private val DarkColors = darkColorScheme(
    primary            = VetraColors.BrandBlueDark,
    onPrimary          = Color(0xFF102544),
    primaryContainer   = Color(0xFF1E3760),
    onPrimaryContainer = Color(0xFFD6E4FF),

    secondary            = VetraColors.ProGoldDark,
    onSecondary          = Color(0xFF3A2D08),
    secondaryContainer   = Color(0xFF473717),
    onSecondaryContainer = Color(0xFFF0DFB4),

    tertiary            = VetraColors.SuccessGreenDark,
    onTertiary          = Color(0xFF073820),
    tertiaryContainer   = Color(0xFF15422C),
    onTertiaryContainer = Color(0xFFBFF0D6),

    error            = VetraColors.DangerRedDark,
    onError          = Color(0xFF4A0F0F),
    errorContainer   = Color(0xFF4F1C1C),
    onErrorContainer = Color(0xFFF7CFCF),

    background   = Color(0xFF121317),              // surface-1 dark
    onBackground = Color(0xFFECEDF0),               // text-primary dark

    surface   = Color(0xFF1B1D22),                  // surface-2 dark (cards, sheets)
    onSurface = Color(0xFFECEDF0),

    surfaceVariant   = Color(0xFF24262C),
    onSurfaceVariant = Color(0xFFA7ABB5),           // text-secondary dark

    outline        = Color(0xFF2E3138),             // hairline border dark
    outlineVariant = Color(0xFF3D414A),

    surfaceTint = VetraColors.BrandBlueDark,
)

val VetraTypography = Typography(

    displayLarge = TextStyle(
        fontSize = 48.sp,
        fontWeight = FontWeight.Bold,
        lineHeight = 56.sp
    ),

    displayMedium = TextStyle(
        fontSize = 40.sp,
        fontWeight = FontWeight.Bold
    ),

    headlineLarge = TextStyle(
        fontSize = 32.sp,
        fontWeight = FontWeight.SemiBold
    ),

    headlineMedium = TextStyle(
        fontSize = 28.sp,
        fontWeight = FontWeight.SemiBold
    ),

    titleLarge = TextStyle(
        fontSize = 22.sp,
        fontWeight = FontWeight.SemiBold
    ),

    titleMedium = TextStyle(
        fontSize = 18.sp,
        fontWeight = FontWeight.Medium
    ),

    bodyLarge = TextStyle(
        fontSize = 16.sp,
        lineHeight = 24.sp
    ),

    bodyMedium = TextStyle(
        fontSize = 14.sp,
        lineHeight = 20.sp
    ),

    bodySmall = TextStyle(
        fontSize = 12.sp,
        lineHeight = 18.sp
    ),

    labelLarge = TextStyle(
        fontSize = 14.sp,
        fontWeight = FontWeight.Medium
    ),

    labelMedium = TextStyle(
        fontSize = 12.sp,
        fontWeight = FontWeight.Medium
    )
)

@Composable
fun VetraTheme(
    darkTheme: Boolean = isSystemInDarkTheme(),
    content: @Composable () -> Unit,
) {
    val colorScheme = if (darkTheme) DarkColors else LightColors

    MaterialTheme(
        colorScheme = colorScheme,
        typography = VetraTypography,
        content = content
    )
}