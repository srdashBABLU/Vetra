package com.truelokal.vetra

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.height
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.outlined.Message
import androidx.compose.material.icons.outlined.AccountCircle
import androidx.compose.material.icons.outlined.Favorite
import androidx.compose.material.icons.outlined.Group
import androidx.compose.material.icons.outlined.HeartBroken
import androidx.compose.material.icons.outlined.Home
import androidx.compose.material.icons.outlined.Message
import androidx.compose.material3.BottomAppBar
import androidx.compose.material3.Icon
import androidx.compose.material3.Scaffold
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.truelokal.vetra.navigation.VetraNavigation
import com.truelokal.vetra.presentation.theme.VetraTheme

@Composable
@Preview
fun App() {
    VetraTheme {
        Scaffold(
//            bottomBar = {
//                BottomAppBar(
//                    modifier = Modifier.height(70.dp)
//                ){
//                    Row(
//                        modifier = Modifier.fillMaxSize(),
//                        horizontalArrangement = Arrangement.SpaceEvenly,
//                        verticalAlignment = Alignment.CenterVertically
//                    ) {
//                        Column {
//                            Icon(
//                                imageVector = Icons.Outlined.Home,
//                                contentDescription = "Home",
//                                modifier = Modifier
//                            )
//                        }
//                        Column {
//                            Icon(
//                                imageVector = Icons.Outlined.Group,
//                                contentDescription = "Community",
//                                modifier = Modifier
//                            )
//                        }
//                        Column {
//                            Icon(
//                                imageVector = Icons.Outlined.Favorite,
//                                contentDescription = "Favourites",
//                                modifier = Modifier
//                            )
//                        }
//                        Column {
//                            Icon(
//                                imageVector = Icons.AutoMirrored.Outlined.Message,
//                                contentDescription = "Message",
//                                modifier = Modifier
//                            )
//                        }
//                        Column {
//                            Icon(
//                                imageVector = Icons.Outlined.AccountCircle,
//                                contentDescription = "Account",
//                                modifier = Modifier
//                            )
//                        }
//                    }
//                }
//            }
        ) { innerPadding ->
            VetraNavigation(innerPadding)
        }
    }
}