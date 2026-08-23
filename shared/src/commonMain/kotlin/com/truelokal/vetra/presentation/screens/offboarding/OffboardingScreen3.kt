package com.truelokal.vetra.presentation.screens.offboarding

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.outlined.Message
import androidx.compose.material.icons.automirrored.outlined.Note
import androidx.compose.material.icons.automirrored.outlined.Notes
import androidx.compose.material.icons.outlined.Group
import androidx.compose.material.icons.outlined.Message
import androidx.compose.material.icons.outlined.Note
import androidx.compose.material.icons.outlined.Person
import androidx.compose.material.icons.rounded.Person
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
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
import com.truelokal.vetra.presentation.components.buttons.IconBackButton
import com.truelokal.vetra.presentation.theme.VetraMainColors

@Composable
@Preview(showBackground = true)
fun OffboardingScreen3(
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
                text = "Step 3 of 3",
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
                text = "Download your data first?",
                fontSize = 24.sp,
                softWrap = true,
                textAlign = TextAlign.Start,
                fontFamily = urbanist_fontFamily(),
                fontWeight = FontWeight.SemiBold
            )
            Text(
                text = "Get a copy of your profile, posts, connections, and messages before the deletion.",
                fontFamily = urbanist_fontFamily(),
                fontWeight = FontWeight.SemiBold,
                softWrap = true,
                textAlign = TextAlign.Start,
                fontSize = 14.sp,
                lineHeight = 14.sp
            )

            Spacer(Modifier.height(18.dp))
            Card(
                modifier = Modifier.fillMaxWidth(),
                shape = RoundedCornerShape(12.dp),
                colors = CardDefaults.cardColors(MaterialTheme.colorScheme.background),
                border = BorderStroke(1.dp, MaterialTheme.colorScheme.onBackground)
            ) {
                Column(
                    modifier = Modifier.fillMaxWidth().padding(top = 18.dp, bottom = 18.dp, start = 12.dp, end = 12.dp),
                    horizontalAlignment = Alignment.CenterHorizontally,
                    verticalArrangement = Arrangement.spacedBy(6.dp)
                ) {
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.Start,
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Icon(
                            imageVector = Icons.Outlined.Person,
                            contentDescription = null,
                            modifier = Modifier.scale(0.8f)
                        )
                        Spacer(Modifier.width(8.dp))
                        Text(
                            text = "Profile and verification records",
                            fontSize = 16.sp,
                            fontWeight = FontWeight.SemiBold,
                            maxLines = 1,
                            softWrap = true,
                            fontFamily = urbanist_fontFamily(),
                            lineHeight = 16.sp
                        )
                    }
                    HorizontalDivider()
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.Start,
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Icon(
                            imageVector = Icons.AutoMirrored.Outlined.Notes,
                            contentDescription = null,
                            modifier = Modifier.scale(0.8f)
                        )
                        Spacer(Modifier.width(8.dp))
                        Text(
                            text = "Posts and comments",
                            fontSize = 16.sp,
                            fontWeight = FontWeight.SemiBold,
                            maxLines = 1,
                            softWrap = true,
                            fontFamily = urbanist_fontFamily(),
                            lineHeight = 16.sp
                        )
                    }
                    HorizontalDivider()
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.Start,
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Icon(
                            imageVector = Icons.AutoMirrored.Outlined.Message,
                            contentDescription = null,
                            modifier = Modifier.scale(0.8f)
                        )
                        Spacer(Modifier.width(8.dp))
                        Text(
                            text = "Message history",
                            fontSize = 16.sp,
                            fontWeight = FontWeight.SemiBold,
                            maxLines = 1,
                            softWrap = true,
                            fontFamily = urbanist_fontFamily(),
                            lineHeight = 16.sp
                        )
                    }
                    HorizontalDivider()
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.Start,
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Icon(
                            imageVector = Icons.Outlined.Group,
                            contentDescription = null,
                            modifier = Modifier.scale(0.8f)
                        )
                        Spacer(Modifier.width(8.dp))
                        Text(
                            text = "Connection and match history",
                            fontSize = 16.sp,
                            fontWeight = FontWeight.SemiBold,
                            maxLines = 1,
                            softWrap = true,
                            fontFamily = urbanist_fontFamily(),
                            lineHeight = 16.sp
                        )
                    }
                }
            }
        }
        Column(
            modifier = Modifier.fillMaxWidth(),
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.Center
        ) {
            Button(
                onClick = {},
                colors = ButtonDefaults.buttonColors(MaterialTheme.colorScheme.onBackground),
                shape = RoundedCornerShape(12.dp),
                modifier = Modifier.fillMaxWidth().padding(top = 6.dp, bottom = 6.dp)
            ){
                Text(
                    text = "Download my data",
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
                    navController.navigate(navGraph.ConfirmAccountDeletionScreen.route){
                        popUpTo(navGraph.OffBoarding3.route) {
                            inclusive = true
                        }
                    }
                },
                colors = ButtonDefaults.buttonColors(MaterialTheme.colorScheme.background),
                shape = RoundedCornerShape(12.dp),
                modifier = Modifier.fillMaxWidth().padding(top = 2.dp, bottom = 6.dp),
                border = BorderStroke(1.dp, MaterialTheme.colorScheme.onBackground)
            ){
                Text(
                    text = "Skip and continue",
                    color = MaterialTheme.colorScheme.onBackground,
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