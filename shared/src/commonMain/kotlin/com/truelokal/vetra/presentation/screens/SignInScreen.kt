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
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Text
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
import com.russhwolf.settings.Settings
import com.truelokal.vetra.data.app.AppSettings
import com.truelokal.vetra.data.manager.Platform
import com.truelokal.vetra.data.manager.getPlatform
import com.truelokal.vetra.data.manager.urbanist_fontFamily
import com.truelokal.vetra.navigation.navGraph
import com.truelokal.vetra.navigation.route
import com.truelokal.vetra.presentation.theme.VetraMainColors
import org.jetbrains.compose.resources.painterResource
import vetra.shared.generated.resources.Res
import vetra.shared.generated.resources.apple_50
import vetra.shared.generated.resources.google_50

@Composable
@Preview(showBackground = true)
fun SignInScreen(
    innerPaddingValues: PaddingValues = PaddingValues(0.dp),
    navController: NavController = rememberNavController(),
    appSettings : AppSettings = AppSettings(remember {
        Settings()
    })
) {
    Column(
        modifier = Modifier.fillMaxSize().padding(innerPaddingValues).padding(16.dp),
        horizontalAlignment = Alignment.Start,
        verticalArrangement = Arrangement.SpaceBetween
    ) {
        var emailOrPhone by remember { mutableStateOf("") }
        var password by remember { mutableStateOf("") }


        Column(
            verticalArrangement = Arrangement.spacedBy(6.dp)
        ) {
            Column {
                Text(
                    text = "Welcome back",
                    fontSize = 32.sp,
                    fontWeight = FontWeight.SemiBold,
                    fontFamily = urbanist_fontFamily()
                )
                Text(
                    text = "Sign in to continue your search.",
                    fontSize = 18.sp,
                    fontWeight = FontWeight.SemiBold,
                    fontFamily = urbanist_fontFamily(),
                    lineHeight = 18.sp,
                    maxLines = 2,
                    modifier = Modifier.padding(start = 2.dp, end = 20.dp)
                )
            }
            Spacer(Modifier.height(6.dp))
            Column {
                Text(
                    text = "Email or phone number",
                    fontSize = 14.sp,
                    fontWeight = FontWeight.SemiBold,
                    fontFamily = urbanist_fontFamily(),
                    modifier = Modifier.padding(start = 4.dp)
                )
                OutlinedTextField(
                    value = emailOrPhone,
                    onValueChange = {
                        emailOrPhone = it
                    },
                    placeholder = {
                        Text(
                            text = "name@domain.com",
                            fontWeight = FontWeight.SemiBold,
                            fontFamily = urbanist_fontFamily(),
                            fontSize = 14.sp,
                            color = if (isSystemInDarkTheme()) VetraMainColors.starDust400 else VetraMainColors.starDust600
                        )
                    },
                    shape = RoundedCornerShape(8.dp),
                    modifier = Modifier.fillMaxWidth()
                )
            }

            Column {
                Text(
                    text = "Password",
                    fontSize = 14.sp,
                    fontWeight = FontWeight.SemiBold,
                    fontFamily = urbanist_fontFamily(),
                    modifier = Modifier.padding(start = 4.dp)
                )
                OutlinedTextField(
                    value = password,
                    onValueChange = {
                        password = it
                    },
                    placeholder = {
                        Text(
                            text = "*********",
                            fontWeight = FontWeight.SemiBold,
                            fontFamily = urbanist_fontFamily(),
                            fontSize = 14.sp,
                            color = if (isSystemInDarkTheme()) VetraMainColors.starDust400 else VetraMainColors.starDust600
                        )
                    },
                    shape = RoundedCornerShape(8.dp),
                    modifier = Modifier.fillMaxWidth()
                )
            }
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.End,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Text(
                    text = "Forgot password?",
                    fontSize = 14.sp,
                    maxLines = 1,
                    softWrap = true,
                    fontFamily = urbanist_fontFamily(),
                    fontWeight = FontWeight.SemiBold,
                    color = VetraMainColors.blue500,
                    modifier = Modifier
                        .padding(end = 4.dp)
                        .clickable(
                            onClick = {
                                navController.navigate(navGraph.ForgotPassword.route)
                            }
                        )
                )
            }
            Button(
                onClick = {
                    // Set the Logged in as true temporarily !
                    appSettings.setLoggedIn(true)
                    if(appSettings.isSetupCompleted()){
                        if(appSettings.isVerificationCompleted()){
                            navController.navigate(navGraph.Home.route){
                                popUpTo(0) {
                                    inclusive = true
                                }
                            }
                        } else {
                            navController.navigate(navGraph.VerificationIntroScreen.route){
                                popUpTo(0) {
                                    inclusive = true
                                }
                            }
                        }
                    } else {
                        navController.navigate(navGraph.SetUpIntroScreen.route){
                            popUpTo(0) {
                                inclusive = true
                            }
                        }
                    }
                },
                modifier = Modifier.fillMaxWidth().height(50.dp),
                colors = ButtonDefaults.buttonColors(MaterialTheme.colorScheme.onBackground)
            ) {
                Text(
                    text = "Sign in",
                    fontFamily = urbanist_fontFamily(),
                    fontWeight = FontWeight.SemiBold,
                    fontSize = 16.sp,
                    softWrap = true,
                    color = MaterialTheme.colorScheme.background
                )
            }
            Spacer(Modifier.height(4.dp))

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
                    color = if (isSystemInDarkTheme()) VetraMainColors.starDust400 else VetraMainColors.starDust600,
                    modifier = Modifier.padding(start = 6.dp, end = 6.dp),
                    lineHeight = 14.sp
                )
                HorizontalDivider(modifier = Modifier.weight(1f))
            }
            Spacer(Modifier.height(4.dp))
            if (getPlatform() == Platform.Ios) {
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
                    ) {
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
                    ) {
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
                    ) {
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
        }


        Row(
            modifier = Modifier.fillMaxWidth().padding(top = 6.dp, bottom = 12.dp),
            horizontalArrangement = Arrangement.Center,
            verticalAlignment = Alignment.CenterVertically
        ) {
            Text(
                text = "Don't have an account? ",
                fontSize = 14.sp,
                color = MaterialTheme.colorScheme.onBackground,
                fontFamily = urbanist_fontFamily(),
                fontWeight = FontWeight.SemiBold,
                lineHeight = 14.sp,
                maxLines = 1,
                softWrap = true
            )
            Text(
                text = "Sign up",
                fontSize = 14.sp,
                color = VetraMainColors.blue500,
                fontFamily = urbanist_fontFamily(),
                fontWeight = FontWeight.SemiBold,
                lineHeight = 14.sp,
                maxLines = 1,
                softWrap = true,
                modifier = Modifier.clickable(
                    onClick = {
                        navController.navigate(navGraph.Signup.route) {
                            popUpTo(navGraph.Login.route) {
                                inclusive = true
                            }
                        }
                    }
                )
            )
        }

    }
}