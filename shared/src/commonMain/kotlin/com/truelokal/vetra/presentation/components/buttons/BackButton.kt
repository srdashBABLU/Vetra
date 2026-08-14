package com.truelokal.vetra.presentation.components.buttons

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.TextUnit
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.truelokal.vetra.data.manager.urbanist_fontFamily

@Composable
@Preview(showBackground = true)
fun BackButton(
    enabled: Boolean = true,
    onClick: () -> Unit = {},
    horizontalPaddingValues: Dp = 2.dp,
    verticalPaddingValues: Dp = 6.dp,
    fontFamily: FontFamily = urbanist_fontFamily(),
    fontWeight: FontWeight = FontWeight.SemiBold,
    fontSize: TextUnit = 16.sp,
    lineHeight: TextUnit = 16.sp,
    text: String = "Back",
    shape: RoundedCornerShape = RoundedCornerShape(6.dp),
    borderStroke: BorderStroke = BorderStroke(
        0.7.dp,
        MaterialTheme.colorScheme.onBackground.copy(0.6f)
    )
) {
    Button(
        modifier = Modifier.padding(
            horizontal = horizontalPaddingValues,
            vertical = verticalPaddingValues
        ),
        enabled = enabled,
        onClick = onClick,
        colors = ButtonDefaults.buttonColors(MaterialTheme.colorScheme.background),
        shape = shape,
        border = borderStroke
    ) {
        Text(
            text = text,
            color = MaterialTheme.colorScheme.onBackground,
            fontFamily = fontFamily,
            fontWeight = fontWeight,
            fontSize = fontSize,
            lineHeight = lineHeight
        )
    }
}