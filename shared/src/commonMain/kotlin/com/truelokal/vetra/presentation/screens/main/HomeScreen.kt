package com.truelokal.vetra.presentation.screens.main

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.navigation.NavController
import androidx.navigation.compose.rememberNavController
import com.truelokal.vetra.presentation.screens.main.components.HomeScreenStatusBar
import com.truelokal.vetra.presentation.screens.main.components.HomeScreenTopAppBar
import com.truelokal.vetra.presentation.screens.main.components.posts.HomeScreenSinglePost

@Composable
@Preview(showBackground = true)
fun HomeScreen(
    innerPaddingValues: PaddingValues = PaddingValues(0.dp),
    navController: NavController = rememberNavController()
){
    LazyColumn(
        modifier = Modifier
            .fillMaxSize()
            .padding(innerPaddingValues)
            .padding(start = 12.dp, end = 12.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.spacedBy(8.dp)
    ) {
        item {
            HomeScreenTopAppBar(navController)
        }
        item {
            HomeScreenStatusBar(navController)
        }
        item {
            HomeScreenSinglePost()
        }
        item {
            HomeScreenSinglePost(postImage = "https://encrypted-tbn0.gstatic.com/images?q=tbn:ANd9GcQlw4Xp44bTv0ALCgfK7nlVz84CNYcnh2OCcE3f9nkeBaGkQw-YsBuV2AU3&s=10")
        }
        item {
            HomeScreenSinglePost()
        }
        item {
            HomeScreenSinglePost()
        }
    }
}