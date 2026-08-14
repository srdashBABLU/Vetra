package com.truelokal.vetra.presentation.screens.legal

import androidx.compose.animation.core.Spring
import androidx.compose.animation.core.spring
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
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.outlined.Badge
import androidx.compose.material.icons.outlined.Email
import androidx.compose.material.icons.outlined.Group
import androidx.compose.material.icons.outlined.LocationOn
import androidx.compose.material.icons.outlined.Public
import androidx.compose.material.icons.outlined.Stairs
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Switch
import androidx.compose.material3.Text
import androidx.compose.material3.ToggleButton
import androidx.compose.material3.VerticalDivider
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.scale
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
import com.truelokal.vetra.presentation.theme.VetraColors
import com.truelokal.vetra.presentation.theme.VetraMainColors

@Composable
@Preview(showBackground = true)
fun PreferencesScreen(
    innerPaddingValues: PaddingValues = PaddingValues(0.dp),
    navController: NavController = rememberNavController()
){
    var enabledPreciseLocation by remember { mutableStateOf(true) }
    var enabledLinkedSocialProfiles by remember { mutableStateOf(false) }
    var enabledParentalControl by remember { mutableStateOf(false) }
    var personalisedRecommendations by remember { mutableStateOf(true) }
    var marketingCommunication by remember { mutableStateOf(false) }
    var emailNotifications by remember { mutableStateOf(true) }
    var securityAlerts by remember { mutableStateOf(true) }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(innerPaddingValues)
            .verticalScroll(rememberScrollState())
            .padding(16.dp),
        horizontalAlignment = Alignment.Start,
        verticalArrangement = Arrangement.Top
    ) {
        IconBackButton(
            onClick = {
                navController.popBackStack()
            }
        )
        Spacer(modifier = Modifier.height(10.dp))
        Text(
            text = "Your data, Your choice.",
            fontSize = 28.sp,
            lineHeight = 28.sp,
            maxLines = 2,
            softWrap = true,
            fontFamily = urbanist_fontFamily(),
            fontWeight = FontWeight.SemiBold,
            overflow = TextOverflow.Ellipsis
        )

        HorizontalDivider(modifier = Modifier.padding(top = 8.dp, bottom = 8.dp))

        Text(
            text = "Control what we collect and use. Some data is required to keep the platform safe and matches trustworthy.",
            textAlign = TextAlign.Start,
            fontSize = 18.sp,
            lineHeight = 20.sp,
            fontFamily = urbanist_fontFamily(),
            fontWeight = FontWeight.Normal,
            softWrap = true,
            overflow = TextOverflow.Ellipsis,
            modifier = Modifier.padding(top = 6.dp)
        )
        Spacer(Modifier.height(12.dp))
        Row(
            modifier = Modifier.fillMaxWidth().padding(6.dp),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.Top
        ) {
            Column(modifier = Modifier.weight(0.7f)) {
                Row(
                    horizontalArrangement = Arrangement.Start,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Icon(
                        imageVector = Icons.Outlined.Badge,
                        contentDescription = null,
                        modifier = Modifier.scale(0.85f)
                    )
                    Spacer(Modifier.width(4.dp))
                    Text(
                        text = "Identity verification data",
                        fontSize = 16.sp,
                        fontFamily = urbanist_fontFamily(),
                        fontWeight = FontWeight.SemiBold,
                        maxLines = 1
                    )
                }
                Text(
                    text = "Government ID and selfie, used only to confirm you're real. Required to use the app.",
                    fontWeight = FontWeight.Normal,
                    fontFamily = urbanist_fontFamily(),
                    fontSize = 14.sp
                )
            }
            Text(
                text = "Required",
                fontSize = 14.sp,
                color = if(isSystemInDarkTheme()) VetraMainColors.starDust300 else VetraMainColors.starDust800,
                fontFamily = urbanist_fontFamily(),
                fontWeight = FontWeight.SemiBold
            )
        }
        HorizontalDivider(modifier = Modifier.padding(top = 8.dp, bottom = 8.dp))
        Row(
            modifier = Modifier.fillMaxWidth().padding(6.dp),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.Top
        ) {
            Column(modifier = Modifier.weight(0.7f)) {
                Row(
                    horizontalArrangement = Arrangement.Start,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Icon(
                        imageVector = Icons.Outlined.LocationOn,
                        contentDescription = null,
                        modifier = Modifier.scale(0.85f)
                    )
                    Spacer(Modifier.width(4.dp))
                    Text(
                        text = "Precise location",
                        fontSize = 16.sp,
                        fontFamily = urbanist_fontFamily(),
                        fontWeight = FontWeight.SemiBold,
                        maxLines = 1
                    )
                }
                Text(
                    text = "Improves match distance accuracy. You can use city-level location instead.",
                    fontWeight = FontWeight.Normal,
                    fontFamily = urbanist_fontFamily(),
                    fontSize = 14.sp
                )
            }
            Switch(
                checked = enabledPreciseLocation,
                onCheckedChange = {
                    enabledPreciseLocation = it
                }
            )
        }
        HorizontalDivider(modifier = Modifier.padding(top = 8.dp, bottom = 8.dp))
        Row(
            modifier = Modifier.fillMaxWidth().padding(6.dp),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.Top
        ) {
            Column(modifier = Modifier.weight(0.7f)) {
                Row(
                    horizontalArrangement = Arrangement.Start,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Icon(
                        imageVector = Icons.Outlined.Public,
                        contentDescription = null,
                        modifier = Modifier.scale(0.85f)
                    )
                    Spacer(Modifier.width(4.dp))
                    Text(
                        text = "Linked social profiles",
                        fontSize = 16.sp,
                        fontFamily = urbanist_fontFamily(),
                        fontWeight = FontWeight.SemiBold,
                        maxLines = 1
                    )
                }
                Text(
                    text = "We check the account exists and matches your name. We never post on your behalf.",
                    fontWeight = FontWeight.Normal,
                    fontFamily = urbanist_fontFamily(),
                    fontSize = 14.sp
                )
            }
            Switch(
                checked = enabledLinkedSocialProfiles,
                onCheckedChange = {
                    enabledLinkedSocialProfiles = it
                }
            )
        }
        HorizontalDivider(modifier = Modifier.padding(top = 8.dp, bottom = 8.dp))
        Row(
            modifier = Modifier.fillMaxWidth().padding(6.dp),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.Top
        ) {
            Column(modifier = Modifier.weight(0.7f)) {
                Row(
                    horizontalArrangement = Arrangement.Start,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Icon(
                        imageVector = Icons.Outlined.Group,
                        contentDescription = null,
                        modifier = Modifier.scale(0.85f)
                    )
                    Spacer(Modifier.width(4.dp))
                    Text(
                        text = "Family or guardian access",
                        fontSize = 16.sp,
                        fontFamily = urbanist_fontFamily(),
                        fontWeight = FontWeight.SemiBold,
                        maxLines = 1
                    )
                }
                Text(
                    text = "Let an invited guardian view and act on parts of your profile. Revocable anytime.",
                    fontWeight = FontWeight.Normal,
                    fontFamily = urbanist_fontFamily(),
                    fontSize = 14.sp
                )
            }
            Switch(
                checked = enabledParentalControl,
                onCheckedChange = {
                    enabledParentalControl = it
                }
            )
        }
        HorizontalDivider(modifier = Modifier.padding(top = 8.dp, bottom = 8.dp))
        Row(
            modifier = Modifier.fillMaxWidth().padding(6.dp),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.Top
        ) {
            Column(modifier = Modifier.weight(0.7f)) {
                Row(
                    horizontalArrangement = Arrangement.Start,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Icon(
                        imageVector = Icons.Outlined.Stairs,
                        contentDescription = null,
                        modifier = Modifier.scale(0.85f)
                    )
                    Spacer(Modifier.width(4.dp))
                    Text(
                        text = "Personalized recommendations",
                        fontSize = 16.sp,
                        fontFamily = urbanist_fontFamily(),
                        fontWeight = FontWeight.SemiBold,
                        maxLines = 1
                    )
                }
                Text(
                    text = "Uses your activity to improve match suggestions over time.",
                    fontWeight = FontWeight.Normal,
                    fontFamily = urbanist_fontFamily(),
                    fontSize = 14.sp
                )
            }
            Switch(
                checked = personalisedRecommendations,
                onCheckedChange = {
                    personalisedRecommendations = it
                }
            )
        }
        HorizontalDivider(modifier = Modifier.padding(top = 8.dp, bottom = 8.dp))
        Row(
            modifier = Modifier.fillMaxWidth().padding(6.dp),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.Top
        ) {
            Column(modifier = Modifier.weight(0.7f)) {
                Row(
                    horizontalArrangement = Arrangement.Start,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Icon(
                        imageVector = Icons.Outlined.Email,
                        contentDescription = null,
                        modifier = Modifier.scale(0.85f)
                    )
                    Spacer(Modifier.width(4.dp))
                    Text(
                        text = "Marketing communications",
                        fontSize = 16.sp,
                        fontFamily = urbanist_fontFamily(),
                        fontWeight = FontWeight.SemiBold,
                        maxLines = 1
                    )
                }
                Text(
                    text = "Occasional emails about new features, tips, and success stories.",
                    fontWeight = FontWeight.Normal,
                    fontFamily = urbanist_fontFamily(),
                    fontSize = 14.sp
                )
            }
            Switch(
                checked = marketingCommunication,
                onCheckedChange = {
                    marketingCommunication = it
                }
            )
        }
        HorizontalDivider(modifier = Modifier.padding(top = 8.dp, bottom = 8.dp))
        Row(
            modifier = Modifier.fillMaxWidth().padding(6.dp),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.Top
        ) {
            Column(modifier = Modifier.weight(0.7f)) {
                Row(
                    horizontalArrangement = Arrangement.Start,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Icon(
                        imageVector = Icons.Outlined.Email,
                        contentDescription = null,
                        modifier = Modifier.scale(0.85f)
                    )
                    Spacer(Modifier.width(4.dp))
                    Text(
                        text = "Email Updates",
                        fontSize = 16.sp,
                        fontFamily = urbanist_fontFamily(),
                        fontWeight = FontWeight.SemiBold,
                        maxLines = 1
                    )
                }
                Text(
                    text = "Occasional emails about new your messages, matches, and feed.",
                    fontWeight = FontWeight.Normal,
                    fontFamily = urbanist_fontFamily(),
                    fontSize = 14.sp
                )
            }
            Switch(
                checked = emailNotifications,
                onCheckedChange = {
                    emailNotifications = it
                }
            )
        }
        HorizontalDivider(modifier = Modifier.padding(top = 8.dp, bottom = 8.dp))
        Row(
            modifier = Modifier.fillMaxWidth().padding(6.dp),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.Top
        ) {
            Column(modifier = Modifier.weight(0.7f)) {
                Row(
                    horizontalArrangement = Arrangement.Start,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Icon(
                        imageVector = Icons.Outlined.Email,
                        contentDescription = null,
                        modifier = Modifier.scale(0.85f)
                    )
                    Spacer(Modifier.width(4.dp))
                    Text(
                        text = "Security Alerts",
                        fontSize = 16.sp,
                        fontFamily = urbanist_fontFamily(),
                        fontWeight = FontWeight.SemiBold,
                        maxLines = 1
                    )
                }
                Text(
                    text = "Mails Regarding security updates of your account.",
                    fontWeight = FontWeight.Normal,
                    fontFamily = urbanist_fontFamily(),
                    fontSize = 14.sp
                )
            }
            Switch(
                checked = securityAlerts,
                onCheckedChange = {
                    securityAlerts = it
                }
            )
        }
        Spacer(Modifier.height(16.dp))
        Text(
            text = "Read the full preference document.",
            fontSize = 14.sp,
            fontFamily = urbanist_fontFamily(),
            fontWeight = FontWeight.Normal,
            modifier = Modifier.clickable(onClick = {})
        )
        Spacer(Modifier.height(20.dp))
        Button(
            onClick = {
                navController.navigate(navGraph.SetUpScreen.route){
                    popUpTo(navGraph.SetUpScreen.route) {
                        inclusive = true
                    }
                }
            },
            modifier = Modifier.fillMaxWidth().height(50.dp),
            colors = ButtonDefaults.buttonColors(MaterialTheme.colorScheme.onBackground)
        ){
            Text(
                text = "Save & Continue",
                fontFamily = urbanist_fontFamily(),
                fontWeight = FontWeight.SemiBold,
                fontSize = 16.sp,
                softWrap = true,
                color = MaterialTheme.colorScheme.background
            )
        }
    }
}