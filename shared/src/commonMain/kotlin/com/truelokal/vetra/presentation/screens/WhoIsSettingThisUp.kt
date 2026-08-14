package com.truelokal.vetra.presentation.screens

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.clickable
import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.outlined.Group
import androidx.compose.material.icons.outlined.PersonOutline
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.scale
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavController
import androidx.navigation.compose.rememberNavController
import com.truelokal.vetra.data.manager.urbanist_fontFamily
import com.truelokal.vetra.navigation.navGraph
import com.truelokal.vetra.navigation.route
import com.truelokal.vetra.presentation.theme.VetraMainColors

@Composable
@Preview(showBackground = true)
fun WhoIsSettingThisUpScreen(
    innerPaddingValues: PaddingValues = PaddingValues(0.dp),
    navController: NavController = rememberNavController()
) {
    var selected by remember { mutableStateOf(0) }
    Column(
        modifier = Modifier.fillMaxSize().padding(innerPaddingValues).padding(16.dp),
        horizontalAlignment = Alignment.Start,
        verticalArrangement = Arrangement.spacedBy(16.dp)
    ) {
        Column {
            Text(
                text = "Who's setting this up?",
                fontFamily = urbanist_fontFamily(),
                fontWeight = FontWeight.SemiBold,
                fontSize = 28.sp,
                lineHeight = 28.sp,
                softWrap = true,
                maxLines = 2
            )
            Spacer(Modifier.height(4.dp))
            Text(
                text = "This determines how your account and search preferences are managed.",
                fontFamily = urbanist_fontFamily(),
                fontWeight = FontWeight.SemiBold,
                fontSize = 18.sp,
                lineHeight = 18.sp,
                softWrap = true,
                maxLines = 2
            )
        }

        Card(
            modifier = Modifier
                .padding(start = 6.dp, end = 6.dp, top = 4.dp, bottom = 4.dp)
                .fillMaxWidth()
                .height(140.dp)
                .clip(RoundedCornerShape(12.dp))
                .clickable(onClick = {
                    selected = 1
                }),
            colors = CardDefaults.cardColors(MaterialTheme.colorScheme.background),
            shape = RoundedCornerShape(12.dp),
            border = BorderStroke(
                1.dp, if (selected == 1) {
                    if (isSystemInDarkTheme()) VetraMainColors.blue800 else VetraMainColors.blue200
                } else {
                    if (isSystemInDarkTheme()) VetraMainColors.starDust800 else VetraMainColors.starDust200
                }
            )
        ) {
            Column(
                modifier = Modifier.fillMaxSize().padding(10.dp),
                horizontalAlignment = Alignment.CenterHorizontally,
                verticalArrangement = Arrangement.Center
            ) {
                Row(
                    modifier = Modifier.padding(6.dp),
                    horizontalArrangement = Arrangement.Center,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Card(
                        modifier = Modifier.size(30.dp),
                        colors = CardDefaults.cardColors(
                            if (selected == 1) {
                                if (isSystemInDarkTheme()) VetraMainColors.blue800 else VetraMainColors.blue200
                            } else {
                                if (isSystemInDarkTheme()) VetraMainColors.starDust800 else VetraMainColors.starDust200
                            }
                        )
                    ) {
                        Row(
                            modifier = Modifier.fillMaxSize(),
                            horizontalArrangement = Arrangement.Center,
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            Icon(
                                imageVector = Icons.Outlined.PersonOutline,
                                contentDescription = null,
                                modifier = Modifier.scale(0.9f)
                            )
                        }
                    }
                    Spacer(Modifier.width(4.dp))
                    Text(
                        text = "I'm creating my own profile.",
                        fontSize = 18.sp,
                        lineHeight = 16.sp,
                        softWrap = true,
                        color = MaterialTheme.colorScheme.onBackground,
                        textAlign = TextAlign.Start,
                        modifier = Modifier.weight(1f),
                        fontWeight = FontWeight.SemiBold
                    )
                }
                Text(
                    text = "You'll manage your own network, community activity, and matrimonial preferences directly.",
                    fontSize = 14.sp,
                    lineHeight = 16.sp,
                    softWrap = true,
                    color = if (isSystemInDarkTheme()) VetraMainColors.starDust400 else VetraMainColors.starDust700,
                    textAlign = TextAlign.Start
                )
            }
        }

        Card(
            modifier = Modifier
                .padding(start = 6.dp, end = 6.dp, top = 4.dp, bottom = 4.dp)
                .fillMaxWidth()
                .height(140.dp)
                .clip(RoundedCornerShape(12.dp))
                .clickable(onClick = {
                    selected = 2
                }),
            colors = CardDefaults.cardColors(MaterialTheme.colorScheme.background),
            shape = RoundedCornerShape(12.dp),
            border = BorderStroke(
                1.dp, if (selected == 2) {
                    if (isSystemInDarkTheme()) VetraMainColors.blue800 else VetraMainColors.blue200
                } else {
                    if (isSystemInDarkTheme()) VetraMainColors.starDust800 else VetraMainColors.starDust200
                }
            )
        ) {
            Column(
                modifier = Modifier.fillMaxSize().padding(10.dp),
                horizontalAlignment = Alignment.CenterHorizontally,
                verticalArrangement = Arrangement.Center
            ) {
                Row(
                    modifier = Modifier.padding(6.dp),
                    horizontalArrangement = Arrangement.Center,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Card(
                        modifier = Modifier.size(30.dp),
                        colors = CardDefaults.cardColors(
                            if (selected == 2) {
                                if (isSystemInDarkTheme()) VetraMainColors.blue800 else VetraMainColors.blue200
                            } else {
                                if (isSystemInDarkTheme()) VetraMainColors.starDust800 else VetraMainColors.starDust200
                            }
                        )
                    ) {
                        Row(
                            modifier = Modifier.fillMaxSize(),
                            horizontalArrangement = Arrangement.Center,
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            Icon(
                                imageVector = Icons.Outlined.Group,
                                contentDescription = null,
                                modifier = Modifier.scale(0.9f)
                            )
                        }
                    }
                    Spacer(Modifier.width(4.dp))
                    Text(
                        text = "I'm managing this for a family member.",
                        fontSize = 18.sp,
                        lineHeight = 16.sp,
                        softWrap = true,
                        color = MaterialTheme.colorScheme.onBackground,
                        textAlign = TextAlign.Start,
                        modifier = Modifier.weight(1f),
                        fontWeight = FontWeight.SemiBold
                    )
                }
                Text(
                    text = "Create and manage a profile on behalf of someone else, with their consent. Best for parents..",
                    fontSize = 14.sp,
                    lineHeight = 16.sp,
                    softWrap = true,
                    color = if (isSystemInDarkTheme()) VetraMainColors.starDust400 else VetraMainColors.starDust700,
                    textAlign = TextAlign.Start
                )
            }
        }
        Spacer(Modifier.height(4.dp))
        Button(
            onClick = {
                navController.navigate(navGraph.SetUpIntroScreen.route)
            },
            modifier = Modifier.fillMaxWidth().height(50.dp),
            colors = ButtonDefaults.buttonColors(MaterialTheme.colorScheme.onBackground)
        ) {
            Text(
                text = "Continue",
                fontFamily = urbanist_fontFamily(),
                fontWeight = FontWeight.SemiBold,
                fontSize = 16.sp,
                softWrap = true,
                color = MaterialTheme.colorScheme.background
            )
        }
    }
}