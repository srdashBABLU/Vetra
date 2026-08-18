package com.truelokal.vetra.presentation.screens.main.components.message_items

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.material3.HorizontalDivider
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.style.LineHeightStyle
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.navigation.NavController
import androidx.navigation.compose.rememberNavController

@Composable
@Preview(showBackground = true)
fun MessageList(
    navController: NavController = rememberNavController()
){
    LazyColumn(
        modifier = Modifier.fillMaxWidth(),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.spacedBy(6.dp)
    ) {
        item {
            MessageListItem()
        }
        item {
            HorizontalDivider()
        }
        item {
            MessageListItem()
        }
        item {
            HorizontalDivider()
        }
        item {
            MessageListItem()
        }
        item {
            HorizontalDivider()
        }
        item {
            MessageListItem()
        }
    }
}