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
            HomeScreenSinglePost(postImage = "https://images.unsplash.com/photo-1485470733090-0aae1788d5af?fm=jpg&q=60&w=3000&auto=format&fit=crop&ixlib=rb-4.1.0&ixid=M3wxMjA3fDB8MHxzZWFyY2h8MXx8d2FsbHBhcGVyJTIwNGt8ZW58MHx8MHx8fDA%3D")
        }
        item {
            HomeScreenSinglePost(postImage = "https://wallpapercave.com/wp/wp16386838.webp")
        }
        item {
            HomeScreenSinglePost(postImage = "https://4kwallpapers.com/images/walls/thumbs_3t/13613.jpg")
        }
        item {
            HomeScreenSinglePost(postImage = "https://4kwallpapers.com/images/walls/thumbs_3t/324.jpg")
        }
        item {
            HomeScreenSinglePost(postImage = "https://encrypted-tbn0.gstatic.com/images?q=tbn:ANd9GcQlw4Xp44bTv0ALCgfK7nlVz84CNYcnh2OCcE3f9nkeBaGkQw-YsBuV2AU3&s=10")
        }
        item {
            HomeScreenSinglePost(postImage = "https://static.vecteezy.com/system/resources/thumbnails/057/068/323/small/single-fresh-red-strawberry-on-table-green-background-food-fruit-sweet-macro-juicy-plant-image-photo.jpg")
        }
        item {
            HomeScreenSinglePost(postImage = "https://encrypted-tbn0.gstatic.com/images?q=tbn:ANd9GcREFOzuyp4kJ7SklesiXwj824gMzTAFylVnE-CizOO4wnFf8O02dcpmqxht&s=10")
        }
        item {
            HomeScreenSinglePost(postImage = "https://cdn.pixabay.com/photo/2024/05/26/10/15/bird-8788491_1280.jpg")
        }
        item {
            HomeScreenSinglePost(postImage = "https://media.istockphoto.com/id/1484902508/photo/drop-in-time-fairy-lake-tree-port-renfrew-vancouver-island-bc-canada.jpg?s=612x612&w=0&k=20&c=hozFKoydEW69RWN-me3mcXPN2q09R8JYRMLGZTVTxKU=")
        }
        item {
            HomeScreenSinglePost(postImage = "https://media.gettyimages.com/id/157373207/photo/balanced-stones-on-a-pebble-beach-during-sunset.jpg?s=612x612&w=gi&k=20&c=o2EIbVkoOYim9J_rHm0YUic16Sl42MuKgS9GOOH6_xU=")
        }
        item {
            HomeScreenSinglePost(postImage = "https://encrypted-tbn0.gstatic.com/images?q=tbn:ANd9GcQlw4Xp44bTv0ALCgfK7nlVz84CNYcnh2OCcE3f9nkeBaGkQw-YsBuV2AU3&s=10")
        }
    }
}