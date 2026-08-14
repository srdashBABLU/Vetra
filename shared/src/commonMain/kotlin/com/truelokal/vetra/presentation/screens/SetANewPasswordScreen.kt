package com.truelokal.vetra.presentation.screens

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
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavController
import androidx.navigation.compose.rememberNavController
import com.truelokal.vetra.data.BULLET_POINT
import com.truelokal.vetra.data.manager.urbanist_fontFamily
import com.truelokal.vetra.navigation.navGraph
import com.truelokal.vetra.navigation.route
import com.truelokal.vetra.presentation.components.buttons.IconBackButton
import com.truelokal.vetra.presentation.theme.VetraMainColors

@Composable
@Preview(showBackground = true)
fun SetANewPasswordScreen(
    innerPaddingValues: PaddingValues = PaddingValues(0.dp),
    navController: NavController = rememberNavController()
) {
    var newPassword by remember { mutableStateOf("") }
    var confirmNewPassword by remember { mutableStateOf("") }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(innerPaddingValues)
            .padding(16.dp),
        horizontalAlignment = Alignment.Start,
        verticalArrangement = Arrangement.SpaceBetween
    ) {
        Column(
            modifier = Modifier.fillMaxWidth(),
            horizontalAlignment = Alignment.Start,
            verticalArrangement = Arrangement.spacedBy(6.dp)
        ) {
            IconBackButton(onClick = {
                navController.popBackStack()
            })
            Spacer(Modifier.height(4.dp))
            Card(

                modifier = Modifier.size(100.dp),
                colors = CardDefaults.cardColors(
                    if (isSystemInDarkTheme())
                        VetraMainColors.blue950
                    else
                        VetraMainColors.blue100
                ),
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
            Spacer(Modifier.height(4.dp))
            Text(
                text = "Set a new password",
                fontWeight = FontWeight.SemiBold,
                fontFamily = urbanist_fontFamily(),
                fontSize = 28.sp,
                lineHeight = 28.sp,
                maxLines = 1,
                softWrap = true,
                overflow = TextOverflow.Ellipsis
            )
            Spacer(Modifier.height(4.dp))
            Text(
                text = "Choose something you haven't used before. Your " +
                        "new password must be different from previously used passwords.",
                fontSize = 18.sp,
                fontFamily = urbanist_fontFamily(),
                fontWeight = FontWeight.Normal
            )
            Spacer(Modifier.height(6.dp))
            Column {
                Text(
                    text = "New password",
                    fontSize = 14.sp,
                    fontWeight = FontWeight.SemiBold,
                    fontFamily = urbanist_fontFamily(),
                    modifier = Modifier.padding(start = 4.dp)
                )
                Spacer(modifier = Modifier.height(2.dp))
                OutlinedTextField(
                    value = newPassword,
                    onValueChange = {
                        newPassword = it
                    },
                    placeholder = {
                        Text(
                            text = "***********",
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
            Column {
                Text(
                    text = "Confirm password",
                    fontSize = 14.sp,
                    fontWeight = FontWeight.SemiBold,
                    fontFamily = urbanist_fontFamily(),
                    modifier = Modifier.padding(start = 4.dp)
                )
                Spacer(modifier = Modifier.height(2.dp))
                OutlinedTextField(
                    value = confirmNewPassword,
                    onValueChange = {
                        confirmNewPassword = it
                    },
                    placeholder = {
                        Text(
                            text = "***********",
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
            Text(
                text = "$BULLET_POINT At least 8 character",
                fontWeight = FontWeight.SemiBold,
                fontFamily = urbanist_fontFamily(),
                fontSize = 14.sp,
                maxLines = 1,
                softWrap = true,
                color = MaterialTheme.colorScheme.onBackground
            )
            Text(
                text = "$BULLET_POINT One uppercase letter",
                fontWeight = FontWeight.SemiBold,
                fontFamily = urbanist_fontFamily(),
                fontSize = 14.sp,
                maxLines = 1,
                softWrap = true,
                color = MaterialTheme.colorScheme.onBackground
            )
            Text(
                text = "$BULLET_POINT One number or symbol",
                fontWeight = FontWeight.SemiBold,
                fontFamily = urbanist_fontFamily(),
                fontSize = 14.sp,
                maxLines = 1,
                softWrap = true,
                color = MaterialTheme.colorScheme.onBackground
            )
        }
        Spacer(Modifier.height(6.dp))
        Button(
            onClick = {
                navController.navigate(navGraph.SetNewPasswordSuccess.route) {
                    popUpTo(navGraph.SetNewPassword.route) {
                        inclusive = true
                    }
                }
            },
            modifier = Modifier.fillMaxWidth().height(50.dp),
            colors = ButtonDefaults.buttonColors(
                MaterialTheme.colorScheme.onBackground
            )
        ) {
            Text(
                text = "Save password",
                fontFamily = urbanist_fontFamily(),
                fontWeight = FontWeight.SemiBold,
                fontSize = 16.sp,
                softWrap = true,
                color = MaterialTheme.colorScheme.background
            )
        }
        Spacer(Modifier.height(4.dp))
    }
}
