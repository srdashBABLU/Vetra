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