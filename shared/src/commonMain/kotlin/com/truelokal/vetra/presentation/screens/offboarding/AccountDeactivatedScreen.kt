package com.truelokal.vetra.presentation.screens.offboarding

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
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.rounded.Check
import androidx.compose.material.icons.rounded.ForkRight
import androidx.compose.material.icons.rounded.Recycling
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Icon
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
import com.truelokal.vetra.presentation.theme.VetraMainColors

@Composable
@Preview(showBackground = true)
fun AccountDeactivatedScreen(
    innerPaddingValues: PaddingValues = PaddingValues(0.dp),
    navController: NavController = rememberNavController()
){
    Column(
        modifier = Modifier.fillMaxSize().padding(innerPaddingValues).padding(start = 16.dp, end = 16.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center
    ) {
        Card(
            modifier = Modifier.size(120.dp),
            colors = CardDefaults.cardColors(),
            shape = CircleShape
        ) {
            Row(
                modifier = Modifier.fillMaxSize(),
                horizontalArrangement = Arrangement.Center,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Icon(
                    imageVector = Icons.Rounded.Check,
                    contentDescription = null,
                    modifier = Modifier.size(40.dp)
                )
            }
        }
        Text(
            text = "Your account has been deactivated.",
            textAlign = TextAlign.Center,
            fontSize = 22.sp,
            softWrap = true,
            modifier = Modifier.padding(start = 12.dp, end = 12.dp, bottom = 12.dp, top = 12.dp),
            fontFamily = urbanist_fontFamily(),
            fontWeight = FontWeight.SemiBold
        )
        Text(
            text = "It will be permanently deleted in 90 days. Log back anytime to before to restore your account.",
            textAlign = TextAlign.Center,
            fontSize = 14.sp,
            softWrap = true,
            modifier = Modifier.padding(start = 12.dp, end = 12.dp),
            fontFamily = urbanist_fontFamily(),
            fontWeight = FontWeight.SemiBold
        )
        Text(
            text = "Thank-you for being a part of vetra.",
            textAlign = TextAlign.Center,
            fontSize = 14.sp,
            softWrap = true,
            modifier = Modifier.padding(start = 12.dp, end = 12.dp, top = 4.dp, bottom = 4.dp),
            fontFamily = urbanist_fontFamily(),
            fontWeight = FontWeight.Normal
        )
        Spacer(Modifier.height(12.dp))
        Button(
            onClick = {
                navController.navigate(navGraph.Login.route){
                    popUpTo(navGraph.AccountDeactivatedScreen.route) {
                        inclusive = true
                    }
                }
            },
            colors = ButtonDefaults.buttonColors(VetraMainColors.red700),
            modifier = Modifier.fillMaxWidth().padding(6.dp),
            shape = RoundedCornerShape(12.dp)
        ){
            Text(
                text = "Done",
                fontFamily = urbanist_fontFamily(),
                fontWeight = FontWeight.SemiBold,
                fontSize = 16.sp,
                softWrap = true,
                maxLines = 1,
                modifier = Modifier.padding(start = 12.dp, end = 12.dp, top = 4.dp, bottom = 4.dp)
            )
        }
    }
}