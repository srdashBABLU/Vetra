package com.truelokal.vetra.presentation.screens.offboarding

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
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.outlined.Delete
import androidx.compose.material.icons.outlined.Pause
import androidx.compose.material.icons.rounded.Delete
import androidx.compose.material.icons.rounded.Pause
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
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavController
import androidx.navigation.compose.rememberNavController
import com.truelokal.vetra.data.manager.urbanist_fontFamily
import com.truelokal.vetra.navigation.navGraph
import com.truelokal.vetra.navigation.route
import com.truelokal.vetra.presentation.components.buttons.IconBackButton
import com.truelokal.vetra.presentation.theme.VetraMainColors
import io.ktor.util.sha1

@Composable
@Preview(showBackground = true)
fun OffboardingScreen2(
    innerPaddingValues: PaddingValues = PaddingValues(0.dp),
    navController: NavController = rememberNavController()
){
    Column(
        modifier = Modifier.fillMaxSize().padding(innerPaddingValues).padding(start = 16.dp, end = 16.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.SpaceBetween
    ) {
        Row(
            modifier = Modifier.fillMaxWidth().padding(end = 6.dp),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically
        ) {
            IconBackButton(
                onClick = {
                    navController.popBackStack()
                }
            )
            Text(
                text = "Step 2 of 3",
                fontFamily = urbanist_fontFamily(),
                fontWeight = FontWeight.SemiBold,
                color = VetraMainColors.starDust500,
                fontSize = 14.sp,
                lineHeight = 14.sp,
                maxLines = 1,
                softWrap = true
            )
        }
        Column(
            modifier = Modifier.fillMaxWidth().weight(1f),
            horizontalAlignment = Alignment.Start,
            verticalArrangement = Arrangement.Top
        ) {
            Text(
                text = "Would pausing work instead?",
                fontSize = 24.sp,
                softWrap = true,
                textAlign = TextAlign.Start,
                fontFamily = urbanist_fontFamily(),
                fontWeight = FontWeight.SemiBold
            )
            Text(
                text = "Your choice - both options are here, no pressure either way.",
                fontFamily = urbanist_fontFamily(),
                fontWeight = FontWeight.SemiBold,
                softWrap = true,
                textAlign = TextAlign.Start,
                fontSize = 14.sp,
                lineHeight = 14.sp
            )

            Spacer(Modifier.height(18.dp))

            Card(
                modifier = Modifier
                    .fillMaxWidth()
                    .clip(RoundedCornerShape(12.dp)),
                shape = RoundedCornerShape(12.dp),
                border = BorderStroke(1.dp, VetraMainColors.blue700),
                colors = CardDefaults.cardColors(MaterialTheme.colorScheme.background)
            ) {
                Column(
                    modifier = Modifier.fillMaxWidth().padding(12.dp)
                ) {
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.spacedBy(6.dp),
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Icon(
                            imageVector = Icons.Rounded.Pause,
                            contentDescription = null,
                            tint = VetraMainColors.blue700
                        )
                        Text(
                            text = "Pause my account",
                            fontFamily = urbanist_fontFamily(),
                            fontSize = 18.sp,
                            maxLines = 1,
                            fontWeight = FontWeight.SemiBold,
                            lineHeight = 18.sp
                        )
                    }
                    Text(
                        text = "Hide your profile from discovery and pause notifications. Come back anytime - nothing is deleted.",
                        modifier = Modifier.padding(6.dp),
                        fontSize = 16.sp,
                        lineHeight = 16.sp,
                        maxLines = 5,
                        softWrap = true,
                        fontFamily = urbanist_fontFamily(),
                        fontWeight = FontWeight.SemiBold,
                        overflow = TextOverflow.Ellipsis,
                        color = VetraMainColors.starDust500
                    )
                }
            }
            Spacer(Modifier.height(16.dp))

            Card(
                modifier = Modifier
                    .fillMaxWidth()
                    .clip(RoundedCornerShape(12.dp)),
                shape = RoundedCornerShape(12.dp),
                border = BorderStroke(1.dp, VetraMainColors.red700),
                colors = CardDefaults.cardColors(MaterialTheme.colorScheme.background)
            ) {
                Column(
                    modifier = Modifier.fillMaxWidth().padding(12.dp)
                ) {
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.spacedBy(6.dp),
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Icon(
                            imageVector = Icons.Outlined.Delete,
                            contentDescription = null,
                            tint = VetraMainColors.red700,
                            modifier = Modifier.scale(0.9f)
                        )
                        Text(
                            text = "Delete my account",
                            fontFamily = urbanist_fontFamily(),
                            fontSize = 18.sp,
                            maxLines = 1,
                            fontWeight = FontWeight.SemiBold,
                            lineHeight = 18.sp
                        )
                    }
                    Text(
                        text = "Delete your account permanently, your data would be completely deleted in 30 days. You can cancel the deletion just by logging into your account before 30 days.",
                        modifier = Modifier.padding(6.dp),
                        fontSize = 16.sp,
                        lineHeight = 16.sp,
                        maxLines = 5,
                        softWrap = true,
                        fontFamily = urbanist_fontFamily(),
                        fontWeight = FontWeight.SemiBold,
                        overflow = TextOverflow.Ellipsis,
                        color = VetraMainColors.starDust500
                    )
                }
            }
        }
        Column(
            modifier = Modifier.fillMaxWidth(),
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.Center
        ) {
            Button(
                onClick = {
                    navController.navigate(navGraph.AccountDeactivatedScreen.route){
                        popUpTo(navGraph.OffBoarding2.route) {
                            inclusive = true
                        }
                    }
                },
                colors = ButtonDefaults.buttonColors(MaterialTheme.colorScheme.onBackground),
                shape = RoundedCornerShape(12.dp),
                modifier = Modifier.fillMaxWidth().padding(top = 6.dp, bottom = 6.dp)
            ){
                Text(
                    text = "Pause instead",
                    color = MaterialTheme.colorScheme.background,
                    fontFamily = urbanist_fontFamily(),
                    fontWeight = FontWeight.SemiBold,
                    fontSize = 16.sp,
                    maxLines = 1,
                    softWrap = true,
                    lineHeight = 16.sp,
                    modifier = Modifier.padding(top = 4.dp, bottom = 4.dp)
                )
            }
            Button(
                onClick = {
                    navController.navigate(navGraph.OffBoarding3.route)
                },
                colors = ButtonDefaults.buttonColors(MaterialTheme.colorScheme.background),
                shape = RoundedCornerShape(12.dp),
                modifier = Modifier.fillMaxWidth().padding(top = 2.dp, bottom = 6.dp),
                border = BorderStroke(1.dp, MaterialTheme.colorScheme.onBackground)
            ){
                Text(
                    text = "Continue to delete",
                    color = VetraMainColors.red700,
                    fontFamily = urbanist_fontFamily(),
                    fontWeight = FontWeight.SemiBold,
                    fontSize = 16.sp,
                    maxLines = 1,
                    softWrap = true,
                    lineHeight = 16.sp,
                    modifier = Modifier.padding(top = 4.dp, bottom = 4.dp)
                )
            }
        }
    }
}