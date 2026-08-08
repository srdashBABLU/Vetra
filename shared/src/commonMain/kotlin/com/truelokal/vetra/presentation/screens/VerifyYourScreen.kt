package com.truelokal.vetra.presentation.screens

import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.aspectRatio
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.BasicTextField
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.outlined.Message
import androidx.compose.material.icons.outlined.Lock
import androidx.compose.material.icons.outlined.Message
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.LocalTextStyle
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateListOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.focus.FocusRequester
import androidx.compose.ui.focus.focusRequester
import androidx.compose.ui.input.key.Key
import androidx.compose.ui.input.key.KeyEventType
import androidx.compose.ui.input.key.key
import androidx.compose.ui.input.key.onKeyEvent
import androidx.compose.ui.input.key.type
import androidx.compose.ui.platform.LocalSoftwareKeyboardController
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.ImeAction
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.compose.ui.window.Popup
import androidx.navigation.NavController
import androidx.navigation.compose.rememberNavController
import com.truelokal.vetra.data.manager.urbanist_fontFamily
import com.truelokal.vetra.navigation.navGraph
import com.truelokal.vetra.navigation.route
import com.truelokal.vetra.presentation.components.buttons.IconBackButton
import com.truelokal.vetra.presentation.theme.VetraMainColors
import kotlinx.coroutines.delay
import kotlinx.coroutines.launch
import kotlin.time.Duration.Companion.milliseconds
import kotlin.time.Duration.Companion.seconds

enum class BasicVerifyType{
    Phone,
    Email
}

@Composable
@Preview(showBackground = true)
fun VerifyYourScreen(
    verify : BasicVerifyType = BasicVerifyType.Phone,
    sentTo : String = if(verify == BasicVerifyType.Phone) "+91 1234567890" else "hello@example.com",
    innerPaddingValues: PaddingValues = PaddingValues(0.dp),
    navController: NavController = rememberNavController()
){
    var otpValue by remember { mutableStateOf(1) }
    var time by remember { mutableStateOf(59) }
    val scope = rememberCoroutineScope()

    if(time >= 1){
        scope.launch {
            delay(1.seconds)
            time--
        }
    }

    Column(
        modifier = Modifier.fillMaxSize().padding(innerPaddingValues).padding(16.dp),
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
                colors = CardDefaults.cardColors(if (isSystemInDarkTheme()) VetraMainColors.blue950 else VetraMainColors.blue100),
                shape = CircleShape
            ) {
                Row(
                    modifier = Modifier.fillMaxSize(),
                    horizontalArrangement = Arrangement.Center,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Icon(
                        imageVector = Icons.AutoMirrored.Outlined.Message,
                        contentDescription = null,
                        modifier = Modifier.size(60.dp)
                    )
                }
            }
            Spacer(Modifier.height(4.dp))
            Text(
                text = "Verify your $verify",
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
                text = "Enter the 6-digit code sent to $sentTo",
                fontSize = 18.sp,
                fontFamily = urbanist_fontFamily(),
                fontWeight = FontWeight.Normal
            )
            Spacer(Modifier.height(6.dp))

            OtpField(
                otpLength = 6,
                onOtpComplete = { otp ->

                    println("OTP entered: $otp")

                    // Example:
                    // viewModel.verifyOtp(otp)
                    otpValue = otp.toInt()
                }
            )
            Spacer(Modifier.height(6.dp))
            Row {
                Text(
                    text = "The Otp is : $otpValue"
                )
            }
            Row {
                if(time < 1){
                    Text(
                        text = "Resend Code",
                        color = VetraMainColors.blue500,
                        modifier = Modifier.clickable(onClick = {
                            time = 59
                        }).clip(RoundedCornerShape(4.dp)),
                        fontFamily = urbanist_fontFamily(),
                        fontSize = 14.sp,
                        maxLines = 1,
                        softWrap = true,
                        fontWeight = FontWeight.SemiBold,
                    )
                } else {
                    Text(
                        text = "Resend code in 0:$time",
                        fontFamily = urbanist_fontFamily(),
                        fontSize = 14.sp,
                        maxLines = 1,
                        softWrap = true,
                        fontWeight = FontWeight.SemiBold
                    )
                }
            }

            Spacer(Modifier.height(10.dp))
            Button(
                onClick = {
                    navController.navigate(navGraph.SetNewPassword.route)
                },
                modifier = Modifier.fillMaxWidth().height(50.dp),
                colors = ButtonDefaults.buttonColors(MaterialTheme.colorScheme.onBackground)
            ){
                Text(
                    text = "Verify",
                    fontFamily = urbanist_fontFamily(),
                    fontWeight = FontWeight.SemiBold,
                    fontSize = 16.sp,
                    softWrap = true,
                    color = MaterialTheme.colorScheme.background
                )
            }
            Spacer(Modifier.height(10.dp))
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.Center,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Text(
                    text = "Wrong $verify? ",
                    fontFamily = urbanist_fontFamily(),
                    fontSize = 14.sp,
                    maxLines = 1,
                    softWrap = true,
                    fontWeight = FontWeight.SemiBold
                )
                Text(
                    text = "Change it",
                    fontFamily = urbanist_fontFamily(),
                    fontSize = 14.sp,
                    maxLines = 1,
                    softWrap = true,
                    fontWeight = FontWeight.SemiBold,
                    color = VetraMainColors.blue500,
                    modifier = Modifier.clickable(
                        onClick = {
                            navController.navigate(navGraph.ForgotPassword.route){
                                popUpTo(navGraph.OtpScreen.route) {
                                    inclusive = true
                                }
                            }
                        }
                    )
                )
            }
        }
    }
}

@Composable
fun OtpField(
    otpLength: Int = 6,
    onOtpComplete: (String) -> Unit
) {
    val focusRequesters = remember {
        List(otpLength) {
            FocusRequester()
        }
    }

    val otp = remember {
        mutableStateListOf(*Array(otpLength) { "" })
    }

    val keyboardController = LocalSoftwareKeyboardController.current

    Row(
        modifier = Modifier.fillMaxWidth().height(50.dp),
        horizontalArrangement = Arrangement.Center
    ) {

        otp.forEachIndexed { index, value ->

            BasicTextField(
                value = value,

                onValueChange = { newValue ->

                    // Only allow one digit
                    val digit = newValue
                        .filter { it.isDigit() }
                        .takeLast(1)

                    otp[index] = digit

                    if (digit.isNotEmpty()) {

                        // Last digit entered
                        if (index == otpLength - 1) {

                            keyboardController?.hide()

                            onOtpComplete(
                                otp.joinToString("")
                            )

                        } else {

                            // Move to next box
                            focusRequesters[index + 1]
                                .requestFocus()
                        }
                    }
                },

                modifier = Modifier
                    .aspectRatio(1/1.05f)
                    .focusRequester(focusRequesters[index])
                    .onKeyEvent { event ->

                        if (
                            event.type == KeyEventType.KeyDown &&
                            event.key == Key.Backspace &&
                            otp[index].isEmpty() &&
                            index > 0
                        ) {

                            otp[index - 1] = ""

                            focusRequesters[index - 1]
                                .requestFocus()

                            true
                        } else {
                            false
                        }
                    },

                keyboardOptions = KeyboardOptions(
                    keyboardType = KeyboardType.Number,
                    imeAction = ImeAction.Next
                ),

                singleLine = true,

                textStyle = LocalTextStyle.current.copy(
                    textAlign = TextAlign.Center,
                    fontSize = 22.sp,
                    color = MaterialTheme.colorScheme.onBackground
                ),

                decorationBox = { innerTextField ->

                    Box(
                        modifier = Modifier
                            .size(50.dp)
                            .border(
                                width = 1.dp,
                                color = MaterialTheme.colorScheme.outline,
                                shape = RoundedCornerShape(10.dp)
                            ),
                        contentAlignment = Alignment.Center
                    ) {
                        innerTextField()
                    }
                }
            )

            if (index != otpLength - 1) {
                Spacer(Modifier.width(8.dp))
            }
        }
    }

    // Automatically focus first box
    LaunchedEffect(Unit) {
        focusRequesters.first().requestFocus()
    }
}