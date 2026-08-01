package com.truelokal.vetra.presentation.components

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.navigation.NavController
import androidx.navigation.compose.rememberNavController
import com.truelokal.vetra.presentation.components.badge.VerifiedBadge
import com.truelokal.vetra.presentation.components.badge.VerifiedBadgeWithText
import com.truelokal.vetra.presentation.components.buttons.BackButton
import com.truelokal.vetra.presentation.components.buttons.ContinueButton
import com.truelokal.vetra.presentation.components.buttons.CustomTextButton
import com.truelokal.vetra.presentation.components.buttons.DeleteButton

@Composable
@Preview(showBackground = true)
fun ComponentTestingScreen(
    innerPaddingValues: PaddingValues = PaddingValues(0.dp),
    navController: NavController = rememberNavController()
){
    LazyColumn(
        modifier = Modifier
            .fillMaxSize()
            .padding(innerPaddingValues)
            .padding(start = 16.dp ,end = 16.dp),
        horizontalAlignment = Alignment.Start,
        verticalArrangement = Arrangement.spacedBy(6.dp)
    ) {
        item {
            ContinueButton()
        }
        item {
            BackButton()
        }
        item {
            DeleteButton()
        }
        item {
            CustomTextButton()
        }

        item {
            VerifiedBadge(verified = false)
        }
        item {
            VerifiedBadgeWithText( verified = true)
        }
    }
}