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
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Checkbox
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Text
import androidx.compose.material3.VerticalDivider
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavController
import androidx.navigation.compose.rememberNavController
import com.truelokal.vetra.data.manager.Platform
import com.truelokal.vetra.data.manager.getPlatform
import com.truelokal.vetra.data.manager.urbanist_fontFamily
import com.truelokal.vetra.navigation.navGraph
import com.truelokal.vetra.navigation.route
import com.truelokal.vetra.presentation.theme.VetraColors
import com.truelokal.vetra.presentation.theme.VetraMainColors
import org.jetbrains.compose.resources.painterResource
import vetra.shared.generated.resources.Res
import vetra.shared.generated.resources.apple_50
import vetra.shared.generated.resources.google_50

@Composable
@Preview(showBackground = true)
fun SignupScreen(
    innerPaddingValues: PaddingValues = PaddingValues(0.dp),
    navController: NavController = rememberNavController()
){
    var FullName by remember { mutableStateOf("") }
    var Email by remember { mutableStateOf("") }
    var Phone by remember { mutableStateOf("") }
    var Password by remember { mutableStateOf("") }
    var CheckedBox by remember { mutableStateOf(false) }

    Column(
        modifier = Modifier.fillMaxSize().padding(innerPaddingValues).padding(16.dp),
        horizontalAlignment = Alignment.Start,
        verticalArrangement = Arrangement.SpaceBetween
    ) {
        Column {
            Text(
                text = "Create your account",
                fontSize = 32.sp,
                fontWeight = FontWeight.SemiBold,
                fontFamily = urbanist_fontFamily()
            )
            Text(
                text = "Find someone who is genuinely right for you.",
                fontSize = 18.sp,
                fontWeight = FontWeight.SemiBold,
                fontFamily = urbanist_fontFamily(),
                lineHeight = 18.sp,
                maxLines = 2,
                modifier = Modifier.padding(start = 2.dp, end = 20.dp)
            )
        }
        Column {
            Text(
                text = "Full name",
                fontSize = 14.sp,
                fontWeight = FontWeight.SemiBold,
                fontFamily = urbanist_fontFamily(),
                modifier = Modifier.padding(start = 4.dp)
            )
            OutlinedTextField(
                value = FullName,
                onValueChange = {
                    FullName = it
                },
                placeholder = {
                    Text(
                        text = "Aditi Sharma",
                        fontWeight = FontWeight.SemiBold,
                        fontFamily = urbanist_fontFamily(),
                        fontSize = 14.sp,
                        color = if(isSystemInDarkTheme()) VetraMainColors.starDust400 else VetraMainColors.starDust600
                    )
                },
                shape = RoundedCornerShape(8.dp),
                modifier = Modifier.fillMaxWidth()
            )
        }
        Column {
            Text(
                text = "Email",
                fontSize = 14.sp,
                fontWeight = FontWeight.SemiBold,
                fontFamily = urbanist_fontFamily(),
                modifier = Modifier.padding(start = 4.dp)
            )
            OutlinedTextField(
                value = Email,
                onValueChange = {
                    Email = it
                },
                placeholder = {
                    Text(
                        text = "name@domain.com",
                        fontWeight = FontWeight.SemiBold,
                        fontFamily = urbanist_fontFamily(),
                        fontSize = 14.sp,
                        color = if(isSystemInDarkTheme()) VetraMainColors.starDust400 else VetraMainColors.starDust600
                    )
                },
                shape = RoundedCornerShape(8.dp),
                modifier = Modifier.fillMaxWidth()
            )
        }
//        Spacer(Modifier.height(14.dp))
        Column {
            Text(
                text = "Phone number",
                fontSize = 14.sp,
                fontWeight = FontWeight.SemiBold,
                fontFamily = urbanist_fontFamily(),
                modifier = Modifier.padding(start = 4.dp)
            )
            OutlinedTextField(
                value = Phone,
                onValueChange = {
                    Phone = it
                },
                placeholder = {
                    Text(
                        text = "+91 12345 67890",
                        fontWeight = FontWeight.SemiBold,
                        fontFamily = urbanist_fontFamily(),
                        fontSize = 14.sp,
                        color = if(isSystemInDarkTheme()) VetraMainColors.starDust400 else VetraMainColors.starDust600
                    )
                },
                shape = RoundedCornerShape(8.dp),
                modifier = Modifier.fillMaxWidth()
            )
        }
//        Spacer(Modifier.height(14.dp))
        Column {
            Text(
                text = "Password",
                fontSize = 14.sp,
                fontWeight = FontWeight.SemiBold,
                fontFamily = urbanist_fontFamily(),
                modifier = Modifier.padding(start = 4.dp)
            )
            OutlinedTextField(
                value = Password,
                onValueChange = {
                    Password = it
                },
                placeholder = {
                    Text(
                        text = "**********",
                        fontWeight = FontWeight.SemiBold,
                        fontFamily = urbanist_fontFamily(),
                        fontSize = 14.sp,
                        color = if(isSystemInDarkTheme()) VetraMainColors.starDust400 else VetraMainColors.starDust600
                    )
                },
                shape = RoundedCornerShape(8.dp),
                modifier = Modifier.fillMaxWidth()
            )
        }
//        Spacer(Modifier.height(18.dp))
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.Start,
            verticalAlignment = Alignment.Top
        ) {
            Checkbox(
                checked = CheckedBox,
                onCheckedChange = {
                    CheckedBox = it
                }
            )
            Spacer(Modifier.width(6.dp))
            Text(
                text = "I agree to the terms of service and privacy policy, including profile verification requirements.",
                fontFamily = urbanist_fontFamily(),
                fontWeight = FontWeight.SemiBold,
                fontSize = 14.sp,
                softWrap = true,
                lineHeight = 14.sp
            )
        }
        Button(
            enabled = CheckedBox,
            onClick = {
                navController.navigate(navGraph.WhomToSetupQuestion.route){
                    popUpTo(navGraph.Signup.route) {
                        inclusive = true
                    }
                }
            },
            modifier = Modifier.fillMaxWidth().height(50.dp),
            colors = ButtonDefaults.buttonColors(MaterialTheme.colorScheme.onBackground)
        ){
            Text(
                text = "Create account",
                fontFamily = urbanist_fontFamily(),
                fontWeight = FontWeight.SemiBold,
                fontSize = 16.sp,
                softWrap = true,
                color = MaterialTheme.colorScheme.background
            )
        }
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.Center,
            verticalAlignment = Alignment.CenterVertically
        ) {
            HorizontalDivider(modifier = Modifier.weight(1f))
            Text(
                text = "or continue with",
                fontWeight = FontWeight.SemiBold,
                fontFamily = urbanist_fontFamily(),
                fontSize = 14.sp,
                color = if(isSystemInDarkTheme()) VetraMainColors.starDust400 else VetraMainColors.starDust600,
                modifier = Modifier.padding(start = 6.dp, end = 6.dp),
                lineHeight = 14.sp
            )
            HorizontalDivider(modifier = Modifier.weight(1f))
        }
        if(getPlatform() == Platform.Ios){
            Row(
                modifier = Modifier.fillMaxWidth().padding(start = 8.dp, end = 8.dp),
                horizontalArrangement = Arrangement.Center,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Button(
                    onClick = {},
                    modifier = Modifier.height(40.dp).weight(1f),
                    colors = ButtonDefaults.buttonColors(MaterialTheme.colorScheme.background),
                    border = BorderStroke(0.7.dp, MaterialTheme.colorScheme.onBackground),
                    shape = RoundedCornerShape(8.dp)
                ){
                    Icon(
                        painter = painterResource(Res.drawable.google_50),
                        contentDescription = null,
                        tint = MaterialTheme.colorScheme.onBackground
                    )
                    Spacer(Modifier.width(2.dp))
                    Text(
                        text = "Google",
                        fontSize = 16.sp,
                        fontWeight = FontWeight.SemiBold,
                        fontFamily = urbanist_fontFamily(),
                        maxLines = 1,
                        softWrap = true,
                        color = MaterialTheme.colorScheme.onBackground
                    )
                }
                Spacer(Modifier.width(6.dp))
                Button(
                    onClick = {},
                    modifier = Modifier.height(40.dp).weight(1f),
                    colors = ButtonDefaults.buttonColors(MaterialTheme.colorScheme.background),
                    border = BorderStroke(0.7.dp, MaterialTheme.colorScheme.onBackground),
                    shape = RoundedCornerShape(8.dp)
                ){
                    Icon(
                        painter = painterResource(Res.drawable.apple_50),
                        contentDescription = null,
                        tint = MaterialTheme.colorScheme.onBackground
                    )
                    Spacer(Modifier.width(2.dp))
                    Text(
                        text = "Apple",
                        fontSize = 16.sp,
                        fontWeight = FontWeight.SemiBold,
                        fontFamily = urbanist_fontFamily(),
                        maxLines = 1,
                        softWrap = true,
                        color = MaterialTheme.colorScheme.onBackground
                    )
                }
            }
        } else {
            Row(
                modifier = Modifier.fillMaxWidth().padding(start = 8.dp, end = 8.dp),
                horizontalArrangement = Arrangement.Center,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Button(
                    onClick = {},
                    modifier = Modifier.height(40.dp).weight(0.5f),
                    colors = ButtonDefaults.buttonColors(MaterialTheme.colorScheme.background),
                    border = BorderStroke(0.7.dp, MaterialTheme.colorScheme.onBackground),
                    shape = RoundedCornerShape(8.dp)
                ){
                    Icon(
                        painter = painterResource(Res.drawable.google_50),
                        contentDescription = null,
                        tint = MaterialTheme.colorScheme.onBackground
                    )
                    Spacer(Modifier.width(2.dp))
                    Text(
                        text = "Google",
                        fontSize = 16.sp,
                        fontWeight = FontWeight.SemiBold,
                        fontFamily = urbanist_fontFamily(),
                        maxLines = 1,
                        softWrap = true,
                        color = MaterialTheme.colorScheme.onBackground
                    )
                }
            }
        }
        Row(
            modifier = Modifier.fillMaxWidth().padding(top = 6.dp, bottom = 12.dp),
            horizontalArrangement = Arrangement.Center,
            verticalAlignment = Alignment.CenterVertically
        ) {
            Text(
                text = "Already have an account? ",
                fontSize = 14.sp,
                color = MaterialTheme.colorScheme.onBackground,
                fontFamily = urbanist_fontFamily(),
                fontWeight = FontWeight.SemiBold,
                lineHeight = 14.sp,
                maxLines = 1,
                softWrap = true
            )
            Text(
                text = "Sign in",
                fontSize = 14.sp,
                color = VetraMainColors.blue500,
                fontFamily = urbanist_fontFamily(),
                fontWeight = FontWeight.SemiBold,
                lineHeight = 14.sp,
                maxLines = 1,
                softWrap = true,
                modifier = Modifier.clickable(
                    onClick = {
                        navController.navigate(navGraph.Login.route){
                            popUpTo(navGraph.Signup.route) {
                                inclusive = true
                            }
                        }
                    }
                )
            )
        }
    }
}