package com.truelokal.vetra.presentation.components.buttons

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.outlined.ArrowBack
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.scale
import androidx.compose.ui.graphics.Shape
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp

@Composable
@Preview(showBackground = true)
fun IconBackButton(
    enabled: Boolean = true,
    onClick: () -> Unit = {},
    shape: Shape = CircleShape,
    invert: Boolean = false,
    borderStroke: BorderStroke = BorderStroke(
        0.7.dp,
        if(!invert) MaterialTheme.colorScheme.onBackground.copy(0.6f) else MaterialTheme.colorScheme.background.copy(0.6f)
    )
) {
    Button(
        modifier = Modifier,
        enabled = enabled,
        onClick = onClick,
        colors = ButtonDefaults.buttonColors(if(!invert) MaterialTheme.colorScheme.background else MaterialTheme.colorScheme.onBackground),
        shape = shape,
        border = borderStroke
    ) {
        Icon(
            imageVector = Icons.AutoMirrored.Outlined.ArrowBack,
            contentDescription = null,
            modifier = Modifier.scale(0.9f),
            tint = if(!invert) MaterialTheme.colorScheme.onBackground else MaterialTheme.colorScheme.background
        )
    }
}