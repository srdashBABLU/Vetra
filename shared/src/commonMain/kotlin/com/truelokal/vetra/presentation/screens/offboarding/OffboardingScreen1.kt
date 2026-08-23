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
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.RadioButton
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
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
fun OffboardingScreen1(
    innerPaddingValues: PaddingValues = PaddingValues(0.dp),
    navController: NavController = rememberNavController()
){
    var selected by remember { mutableStateOf(0) }
    var customMessage by remember { mutableStateOf("") }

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
                text = "Step 1 of 3",
                modifier = Modifier.clickable(
                    onClick = {}
                ),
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
                text = "Before you go, help us understand why..",
                fontSize = 24.sp,
                softWrap = true,
                textAlign = TextAlign.Start,
                fontFamily = urbanist_fontFamily(),
                fontWeight = FontWeight.SemiBold
            )
            Text(
                text = "This is optional and won't slow down your deletion.",
                fontFamily = urbanist_fontFamily(),
                fontWeight = FontWeight.SemiBold,
                softWrap = true,
                textAlign = TextAlign.Start,
                fontSize = 14.sp,
                lineHeight = 14.sp
            )

            Spacer(Modifier.height(10.dp))
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.Start,
                verticalAlignment = Alignment.CenterVertically
            ) {
                RadioButton(
                    selected = selected == 1,
                    onClick = {
                        selected = 1
                    }
                )
                Text(
                    text = "I found a partner/ no longer searching",
                    fontFamily = urbanist_fontFamily(),
                    fontWeight = FontWeight.Normal,
                    fontSize = 16.sp,
                    maxLines = 1,
                    softWrap = true
                )
            }
            HorizontalDivider(modifier = Modifier.padding(start = 10.dp, end = 10.dp))
            Spacer(Modifier.height(4.dp))
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.Start,
                verticalAlignment = Alignment.CenterVertically
            ) {
                RadioButton(
                    selected = selected == 2,
                    onClick = {
                        selected = 2
                    }
                )
                Text(
                    text = "Didn't find it useful",
                    fontFamily = urbanist_fontFamily(),
                    fontWeight = FontWeight.Normal,
                    fontSize = 16.sp,
                    maxLines = 1,
                    softWrap = true
                )
            }
            HorizontalDivider(modifier = Modifier.padding(start = 10.dp, end = 10.dp))
            Spacer(Modifier.height(4.dp))
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.Start,
                verticalAlignment = Alignment.CenterVertically
            ) {
                RadioButton(
                    selected = selected == 3,
                    onClick = {
                        selected = 3
                    }
                )
                Text(
                    text = "Privacy or safety concerns",
                    fontFamily = urbanist_fontFamily(),
                    fontWeight = FontWeight.Normal,
                    fontSize = 16.sp,
                    maxLines = 1,
                    softWrap = true
                )
            }
            HorizontalDivider(modifier = Modifier.padding(start = 10.dp, end = 10.dp))
            Spacer(Modifier.height(4.dp))
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.Start,
                verticalAlignment = Alignment.CenterVertically
            ) {
                RadioButton(
                    selected = selected == 4,
                    onClick = {
                        selected = 4
                    }
                )
                Text(
                    text = "Too many Notifications / Messages",
                    fontFamily = urbanist_fontFamily(),
                    fontWeight = FontWeight.Normal,
                    fontSize = 16.sp,
                    maxLines = 1,
                    softWrap = true
                )
            }
            HorizontalDivider(modifier = Modifier.padding(start = 10.dp, end = 10.dp))
            Spacer(Modifier.height(4.dp))
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.Start,
                verticalAlignment = Alignment.CenterVertically
            ) {
                RadioButton(
                    selected = selected == 5,
                    onClick = {
                        selected = 5
                    }
                )
                Text(
                    text = "Others",
                    fontFamily = urbanist_fontFamily(),
                    fontWeight = FontWeight.Normal,
                    fontSize = 16.sp,
                    maxLines = 1,
                    softWrap = true
                )
            }
            Spacer(Modifier.height(10.dp))
            if(selected == 5){
                OutlinedTextField(
                    value = customMessage,
                    onValueChange = {
                        customMessage = it
                    },
                    modifier = Modifier.fillMaxWidth(),
                    shape = RoundedCornerShape(6.dp),
                    placeholder = {
                        Text(
                            text = "Please let us know why you are leaving."
                        )
                    },
                    maxLines = 3
                )
            }
        }
        Row(
            modifier = Modifier.fillMaxWidth().padding(6.dp),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically
        ) {
            Button(
                onClick = {},
                shape = RoundedCornerShape(8.dp),
                colors = ButtonDefaults.buttonColors(MaterialTheme.colorScheme.background),
                border = BorderStroke(1.dp, MaterialTheme.colorScheme.onBackground),
                modifier = Modifier.height(40.dp).weight(1f)
            ){
                Text(
                    text = "Skip",
                    color = MaterialTheme.colorScheme.onBackground,
                    fontFamily = urbanist_fontFamily(),
                    fontWeight = FontWeight.SemiBold,
                    fontSize = 16.sp,
                    maxLines = 1,
                    softWrap = true
                )
            }
            Spacer(Modifier.width(6.dp))
            Button(
                enabled = (selected == 5 && customMessage.isNotEmpty()) || (selected in 1..<5),
                onClick = {
                    navController.navigate(navGraph.OffBoarding2.route)
                },
                shape = RoundedCornerShape(8.dp),
                colors = ButtonDefaults.buttonColors(MaterialTheme.colorScheme.onBackground),
                border = BorderStroke(1.dp, MaterialTheme.colorScheme.background),
                modifier = Modifier.height(40.dp).weight(1f)
            ){
                Text(
                    text = "Continue",
                    color = MaterialTheme.colorScheme.background,
                    fontFamily = urbanist_fontFamily(),
                    fontWeight = FontWeight.SemiBold,
                    fontSize = 16.sp,
                    maxLines = 1,
                    softWrap = true
                )
            }
        }
    }
}