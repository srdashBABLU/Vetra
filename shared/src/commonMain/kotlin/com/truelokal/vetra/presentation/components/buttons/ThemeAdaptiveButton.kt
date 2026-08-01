package com.truelokal.vetra.presentation.components.buttons

import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Button
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp

@Composable
fun ThemeAdaptiveButton(
    onClick : () -> Unit,
    verticalPaddingValue: PaddingValues,
    horizontalPaddingValues: PaddingValues
){
    Button(
        onClick = {},
        shape = RoundedCornerShape(4.dp),
        modifier = Modifier.padding()
    ){

    }
}