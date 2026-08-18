package com.truelokal.vetra.data.manager

import androidx.compose.runtime.Composable
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontWeight
import org.jetbrains.compose.resources.Font
import vetra.shared.generated.resources.Res
import vetra.shared.generated.resources.caveat_bold
import vetra.shared.generated.resources.caveat_medium
import vetra.shared.generated.resources.caveat_regular
import vetra.shared.generated.resources.caveat_semibold
import vetra.shared.generated.resources.manrope_bold
import vetra.shared.generated.resources.manrope_extrabold
import vetra.shared.generated.resources.manrope_extralight
import vetra.shared.generated.resources.manrope_light
import vetra.shared.generated.resources.manrope_medium
import vetra.shared.generated.resources.manrope_regular
import vetra.shared.generated.resources.manrope_semibold
import vetra.shared.generated.resources.urbanist_bold
import vetra.shared.generated.resources.urbanist_extrabold
import vetra.shared.generated.resources.urbanist_extralight
import vetra.shared.generated.resources.urbanist_light
import vetra.shared.generated.resources.urbanist_medium
import vetra.shared.generated.resources.urbanist_regular
import vetra.shared.generated.resources.urbanist_semibold
import vetra.shared.generated.resources.urbanist_thin

@Composable
fun manrope_fontFamily(): FontFamily {
    return FontFamily(
        Font(
            resource = Res.font.manrope_bold,
            weight = FontWeight.Bold
        ),
        Font(
            resource = Res.font.manrope_medium,
            weight = FontWeight.Medium
        ),
        Font(
            resource = Res.font.manrope_extrabold,
            weight = FontWeight.ExtraBold
        ),
        Font(
            resource = Res.font.manrope_extralight,
            weight = FontWeight.ExtraLight
        ),
        Font(
            resource = Res.font.manrope_light,
            weight = FontWeight.Light
        ),
        Font(
            resource = Res.font.manrope_regular,
            weight = FontWeight.Normal
        ),
        Font(
            resource = Res.font.manrope_semibold,
            weight = FontWeight.SemiBold
        )
    )
}

@Composable
fun urbanist_fontFamily(): FontFamily {
    return FontFamily(
        Font(
            resource = Res.font.urbanist_bold,
            weight = FontWeight.Bold
        ),
        Font(
            resource = Res.font.urbanist_extrabold,
            weight = FontWeight.ExtraBold
        ),
        Font(
            resource = Res.font.urbanist_light,
            weight = FontWeight.Light
        ),
        Font(
            resource = Res.font.urbanist_thin,
            weight = FontWeight.Thin
        ),
        Font(
            resource = Res.font.urbanist_regular,
            weight = FontWeight.Normal
        ),
        Font(
            resource = Res.font.urbanist_extralight,
            weight = FontWeight.ExtraLight
        ),
        Font(
            resource = Res.font.urbanist_medium,
            weight = FontWeight.Medium
        ),
        Font(
            resource = Res.font.urbanist_semibold,
            weight = FontWeight.SemiBold
        )
    )
}

@Composable
fun caveat_fontFamily(): FontFamily {
    return FontFamily(
        Font(
            resource = Res.font.caveat_bold,
            weight = FontWeight.Bold
        ),
        Font(
            resource = Res.font.caveat_regular,
            weight = FontWeight.Normal
        ),
        Font(
            resource = Res.font.caveat_medium,
            weight = FontWeight.Medium
        ),
        Font(
            resource = Res.font.caveat_semibold,
            weight = FontWeight.SemiBold
        )
    )
}