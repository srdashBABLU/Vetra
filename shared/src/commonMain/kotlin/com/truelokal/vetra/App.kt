package com.truelokal.vetra

import androidx.compose.animation.AnimatedVisibility
import androidx.compose.animation.fadeIn
import androidx.compose.animation.fadeOut
import androidx.compose.animation.slideInVertically
import androidx.compose.animation.slideOutVertically
import androidx.compose.foundation.clickable
import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.outlined.Message
import androidx.compose.material.icons.automirrored.rounded.Message
import androidx.compose.material.icons.filled.AccountCircle
import androidx.compose.material.icons.outlined.AccountCircle
import androidx.compose.material.icons.outlined.Favorite
import androidx.compose.material.icons.outlined.FavoriteBorder
import androidx.compose.material.icons.outlined.Group
import androidx.compose.material.icons.outlined.Home
import androidx.compose.material.icons.rounded.AccountCircle
import androidx.compose.material.icons.rounded.Favorite
import androidx.compose.material.icons.rounded.FavoriteBorder
import androidx.compose.material.icons.rounded.Group
import androidx.compose.material.icons.rounded.Home
import androidx.compose.material.icons.rounded.Message
import androidx.compose.material3.BottomAppBar
import androidx.compose.material3.BottomAppBarDefaults
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.navigation.compose.currentBackStackEntryAsState
import androidx.navigation.compose.rememberNavController
import com.russhwolf.settings.Settings
import com.truelokal.vetra.data.app.AppSettings
import com.truelokal.vetra.navigation.VetraNavigation
import com.truelokal.vetra.navigation.navGraph
import com.truelokal.vetra.navigation.route
import com.truelokal.vetra.presentation.theme.VetraMainColors
import com.truelokal.vetra.presentation.theme.VetraTheme

@Composable
@Preview
fun App() {
    val navController = rememberNavController()

    val navBackStackEntry by
    navController.currentBackStackEntryAsState()

    val currentRoute =
        navBackStackEntry?.destination?.route

    val bottomBarRoutes = setOf(
        navGraph.Home.route,
        navGraph.Community.route,
        navGraph.Matrimony.route,
        navGraph.Messages.route,
        navGraph.Account.route
    )

    val shouldShowBottomBar =
        currentRoute in bottomBarRoutes

    val settings = remember {
        Settings()
    }

    val appSettings = remember {
        AppSettings(settings)
    }

    VetraTheme {
        Scaffold(
            bottomBar = {
                AnimatedVisibility(
                    visible = shouldShowBottomBar,
                    enter = slideInVertically(
                        initialOffsetY = { it }
                    ) + fadeIn(),

                    exit = slideOutVertically(
                        targetOffsetY = { it }
                    ) + fadeOut()
                ) {
                    BottomAppBar(
                        modifier = Modifier.height(74.dp),
                        containerColor = MaterialTheme.colorScheme.background,
                        tonalElevation = 1.dp
                    ) {
                        Row(
                            modifier = Modifier.fillMaxSize().padding(start = 8.dp, end = 8.dp),
                            horizontalArrangement = Arrangement.SpaceEvenly,
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            Card(
                                modifier = Modifier
                                    .clip(RoundedCornerShape(24.dp))
                                    .clickable(onClick = {
                                        if(currentRoute != navGraph.Home.route){
                                            navController.navigate(navGraph.Home.route){
                                                popUpTo(navGraph.Home.route) {
                                                    inclusive = false
                                                }
                                                launchSingleTop = true
                                            }
                                        }
                                    }),
                                shape = RoundedCornerShape(24.dp),
                                colors = CardDefaults.cardColors(
                                    if(currentRoute == navGraph.Home.route){
                                        if(isSystemInDarkTheme()){
                                            VetraMainColors.starDust700
                                        } else {
                                            VetraMainColors.starDust300
                                        }
                                    } else {
                                        Color.Transparent
                                    }
                                )
                            ) {
                                Icon(
                                    imageVector = if(currentRoute == navGraph.Home.route) Icons.Rounded.Home else Icons.Outlined.Home,
                                    contentDescription = "Home",
                                    modifier = Modifier.padding(start = 16.dp, end = 16.dp, top = 8.dp, bottom = 8.dp)
                                )
                            }

                            Card(
                                modifier = Modifier
                                    .clip(RoundedCornerShape(24.dp))
                                    .clickable(onClick = {
                                        if(currentRoute != navGraph.Community.route){
                                            navController.navigate(navGraph.Community.route){
                                                popUpTo(navGraph.Home.route) {
                                                    inclusive = false
                                                }
                                                launchSingleTop = true
                                            }
                                        }
                                    }),
                                shape = RoundedCornerShape(24.dp),
                                colors = CardDefaults.cardColors(
                                    if(currentRoute == navGraph.Community.route){
                                        if(isSystemInDarkTheme()){
                                            VetraMainColors.starDust700
                                        } else {
                                            VetraMainColors.starDust300
                                        }
                                    } else {
                                        Color.Transparent
                                    }
                                )
                            ) {
                                Icon(
                                    imageVector = if(currentRoute == navGraph.Community.route) Icons.Rounded.Group else Icons.Outlined.Group,
                                    contentDescription = "Community",
                                    modifier = Modifier.padding(start = 16.dp, end = 16.dp, top = 8.dp, bottom = 8.dp)
                                )
                            }

                            Card(
                                modifier = Modifier
                                    .clip(RoundedCornerShape(24.dp))
                                    .clickable(onClick = {
                                        if(currentRoute != navGraph.Matrimony.route){
                                            navController.navigate(navGraph.Matrimony.route){
                                                popUpTo(navGraph.Home.route) {
                                                    inclusive = false
                                                }
                                                launchSingleTop = true
                                            }
                                        }
                                    }),
                                shape = RoundedCornerShape(24.dp),
                                colors = CardDefaults.cardColors(
                                    if(currentRoute == navGraph.Matrimony.route){
                                        if(isSystemInDarkTheme()){
                                            VetraMainColors.starDust700
                                        } else {
                                            VetraMainColors.starDust300
                                        }
                                    } else {
                                        Color.Transparent
                                    }
                                )
                            ) {
                                Icon(
                                    imageVector = if(currentRoute == navGraph.Matrimony.route) Icons.Rounded.Favorite else Icons.Outlined.FavoriteBorder,
                                    contentDescription = "Matrimony",
                                    modifier = Modifier.padding(start = 16.dp, end = 16.dp, top = 8.dp, bottom = 8.dp)
                                )
                            }

                            Card(
                                modifier = Modifier
                                    .clip(RoundedCornerShape(24.dp))
                                    .clickable(onClick = {
                                        if(currentRoute != navGraph.Messages.route){
                                            navController.navigate(navGraph.Messages.route){
                                                popUpTo(navGraph.Home.route) {
                                                    inclusive = false
                                                }
                                                launchSingleTop = true
                                            }
                                        }
                                    }),
                                shape = RoundedCornerShape(24.dp),
                                colors = CardDefaults.cardColors(
                                    if(currentRoute == navGraph.Messages.route){
                                        if(isSystemInDarkTheme()){
                                            VetraMainColors.starDust700
                                        } else {
                                            VetraMainColors.starDust300
                                        }
                                    } else {
                                        Color.Transparent
                                    }
                                )
                            ) {
                                Icon(
                                    imageVector = if(currentRoute == navGraph.Messages.route) Icons.AutoMirrored.Rounded.Message else Icons.AutoMirrored.Outlined.Message,
                                    contentDescription = "Messages",
                                    modifier = Modifier.padding(start = 16.dp, end = 16.dp, top = 8.dp, bottom = 8.dp)
                                )
                            }

                            Card(
                                modifier = Modifier
                                    .clip(RoundedCornerShape(24.dp))
                                    .clickable(onClick = {
                                        if(currentRoute != navGraph.Account.route){
                                            navController.navigate(navGraph.Account.route){
                                                popUpTo(navGraph.Home.route) {
                                                    inclusive = false
                                                }
                                                launchSingleTop = true
                                            }
                                        }
                                    }),
                                shape = RoundedCornerShape(24.dp),
                                colors = CardDefaults.cardColors(
                                    if(currentRoute == navGraph.Account.route){
                                        if(isSystemInDarkTheme()){
                                            VetraMainColors.starDust700
                                        } else {
                                            VetraMainColors.starDust300
                                        }
                                    } else {
                                        Color.Transparent
                                    }
                                )
                            ) {
                                Icon(
                                    imageVector = if(currentRoute != navGraph.Account.route) Icons.Outlined.AccountCircle else Icons.Filled.AccountCircle,
                                    contentDescription = "Account",
                                    modifier = Modifier.padding(start = 16.dp, end = 16.dp, top = 8.dp, bottom = 8.dp)
                                )
                            }

                        }
                    }
                }
            }
        ) { innerPadding ->
            VetraNavigation(innerPadding, navController, appSettings)
        }
    }
}