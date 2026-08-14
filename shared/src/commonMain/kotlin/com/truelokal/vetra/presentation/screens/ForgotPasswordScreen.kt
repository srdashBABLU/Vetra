package com.truelokal.vetra.presentation.screens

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
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.outlined.Lock
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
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
fun ForgotPasswordScreen(
    innerPaddingValues: PaddingValues = PaddingValues(0.dp),
    navController: NavController = rememberNavController()
) {
    var emailOrPhone by remember { mutableStateOf("") }

    Column(
        modifier = Modifier.fillMaxSize().padding(innerPaddingValues).padding(16.dp),
        horizontalAlignment = Alignment.Start,
        verticalArrangement = Arrangement.SpaceBetween
    ) {
        Column(
            verticalArrangement = Arrangement.spacedBy(8.dp)
        ) {
            IconBackButton(onClick = {
                navController.popBackStack()
            })
            Card(
                modifier = Modifier.size(100.dp),
                colors = CardDefaults.cardColors(if (isSystemInDarkTheme()) VetraMainColors.blue950 else VetraMainColors.blue100),
                shape = CircleShape
            ) {
                Row(
                    modifier = Modifier.fillMaxSize(),
                    horizontalArrangement = Arrangement.Center,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Icon(
                        imageVector = Icons.Outlined.Lock,
                        contentDescription = null,
                        modifier = Modifier.size(60.dp)
                    )
                }
            }
            Text(
                text = "Reset your password",
                fontWeight = FontWeight.SemiBold,
                fontFamily = urbanist_fontFamily(),
                fontSize = 28.sp,
                lineHeight = 28.sp,
                maxLines = 1,
                softWrap = true,
                textAlign = TextAlign.Start
            )
            Text(
                text = "Enter your registered phone number or email " +
                        "and we'll send you a reset code. to get back into your account.",
                fontWeight = FontWeight.SemiBold,
                fontFamily = urbanist_fontFamily(),
                fontSize = 18.sp,
                lineHeight = 18.sp,
                softWrap = true,
                textAlign = TextAlign.Start
            )
            Spacer(Modifier.height(6.dp))
            Column {
                Text(
                    text = "Email or phone number",
                    fontSize = 14.sp,
                    fontWeight = FontWeight.SemiBold,
                    fontFamily = urbanist_fontFamily(),
                    modifier = Modifier.padding(start = 4.dp)
                )
                Spacer(modifier = Modifier.height(2.dp))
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
                            color = if (isSystemInDarkTheme())
                                VetraMainColors.starDust400
                            else
                                VetraMainColors.starDust600
                        )
                    },
                    shape = RoundedCornerShape(8.dp),
                    modifier = Modifier.fillMaxWidth()
                )
            }
            Spacer(Modifier.height(6.dp))
            Button(
                onClick = {
                    navController.navigate(navGraph.OtpScreen.route)
                },
                modifier = Modifier.fillMaxWidth().height(50.dp),
                colors = ButtonDefaults.buttonColors(MaterialTheme.colorScheme.onBackground)
            ) {
                Text(
                    text = "Send reset code",
                    fontFamily = urbanist_fontFamily(),
                    fontWeight = FontWeight.SemiBold,
                    fontSize = 16.sp,
                    softWrap = true,
                    color = MaterialTheme.colorScheme.background
                )
            }
        }

        Row(
            modifier = Modifier.fillMaxWidth().padding(top = 6.dp, bottom = 12.dp),
            horizontalArrangement = Arrangement.Center,
            verticalAlignment = Alignment.CenterVertically
        ) {
            Text(
                text = "Remembered it? ",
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
                        navController.navigate(navGraph.Login.route) {
                            popUpTo(navGraph.ForgotPassword.route) {
                                inclusive = true
                            }
                        }
                    }
                )
            )
        }
    }
}