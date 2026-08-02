package com.truelokal.vetra

import androidx.compose.material3.Scaffold
import androidx.compose.runtime.Composable
import androidx.compose.ui.tooling.preview.Preview
import com.truelokal.vetra.navigation.VetraNavigation
import com.truelokal.vetra.presentation.theme.VetraTheme

@Composable
@Preview
fun App() {
    VetraTheme {
        Scaffold { innerPadding ->
            VetraNavigation(innerPadding)
        }
    }
}