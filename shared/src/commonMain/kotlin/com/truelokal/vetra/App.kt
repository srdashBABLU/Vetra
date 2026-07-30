package com.truelokal.vetra

import androidx.compose.animation.AnimatedVisibility
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.safeContentPadding
import androidx.compose.material3.Button
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import com.truelokal.vetra.presentation.theme.VetraColors
import com.truelokal.vetra.presentation.theme.VetraMainColors
import com.truelokal.vetra.presentation.theme.VetraTheme
import org.jetbrains.compose.resources.painterResource

import vetra.shared.generated.resources.Res
import vetra.shared.generated.resources.compose_multiplatform

@Composable
@Preview
fun App() {
    VetraTheme {
        Scaffold { innerPadding ->
            Column(
                modifier = Modifier
                    .fillMaxSize()
                    .background(VetraMainColors.Mud100)
                    .padding(innerPadding),
                horizontalAlignment = Alignment.CenterHorizontally,
                verticalArrangement = Arrangement.Center
            ) {
                Text(
                    text = "Hello world ! "
                )
            }
        }
    }
}