package com.truelokal.vetra.presentation.screens.verification

import androidx.compose.animation.core.Spring
import androidx.compose.animation.core.spring
import androidx.compose.foundation.BorderStroke
import androidx.compose.runtime.Composable
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.aspectRatio
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.pager.HorizontalPager
import androidx.compose.foundation.pager.rememberPagerState
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.outlined.ArrowBack
import androidx.compose.material.icons.outlined.Badge
import androidx.compose.material.icons.outlined.CameraAlt
import androidx.compose.material.icons.outlined.CameraFront
import androidx.compose.material.icons.outlined.CameraRear
import androidx.compose.material.icons.outlined.Shield
import androidx.compose.material.icons.outlined.Verified
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.SegmentedButtonDefaults.Icon
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.scale
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavController
import androidx.navigation.compose.rememberNavController
import com.truelokal.vetra.data.BULLET_POINT
import com.truelokal.vetra.data.manager.dashedBorder
import com.truelokal.vetra.data.manager.dashedCircleBorder
import com.truelokal.vetra.data.manager.urbanist_fontFamily
import com.truelokal.vetra.navigation.navGraph
import com.truelokal.vetra.navigation.route
import com.truelokal.vetra.presentation.components.buttons.IconBackButton
import com.truelokal.vetra.presentation.theme.VetraMainColors
import kotlinx.coroutines.launch

@Composable
@Preview(showBackground = true)
fun VerificationScreen(
    innerPaddingValues: PaddingValues = PaddingValues(0.dp),
    navController: NavController = rememberNavController()
){
    val pagerState = rememberPagerState(
        initialPage = 0,
        pageCount = { 3 }
    )
    val scope = rememberCoroutineScope()

    Column(
        modifier = Modifier.fillMaxSize().padding(innerPaddingValues).padding(start = 12.dp, end = 12.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.SpaceBetween
    ) {
        Row(
            modifier = Modifier.fillMaxWidth().padding(end = 8.dp),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically
        ) {
            IconBackButton(
                enabled = pagerState.currentPage != 0,
                onClick = {
                    scope.launch {
                        pagerState.animateScrollToPage(
                            pagerState.currentPage - 1,
                            animationSpec = spring(
                                dampingRatio = Spring.DampingRatioNoBouncy,
                                stiffness = Spring.StiffnessMediumLow
                            )
                        )
                    }
                }
            )
            Text(
                text = "${pagerState.currentPage + 1} of 3 ",
                fontWeight = FontWeight.SemiBold,
                fontFamily = urbanist_fontFamily(),
                fontSize = 14.sp
            )
        }
        HorizontalPager(
            state = pagerState,
            modifier = Modifier.fillMaxWidth()
        ) { page ->
            when(page){
                0 -> Form1()
                1 -> Form2()
                2 -> Form3()
            }
        }
        if (pagerState.currentPage < pagerState.pageCount - 1){
            Button(
                onClick = {
                    scope.launch {
                        pagerState.animateScrollToPage(
                            page = pagerState.currentPage + 1,
                            animationSpec = spring(
                                dampingRatio = Spring.DampingRatioNoBouncy,
                                stiffness = Spring.StiffnessMediumLow
                            )
                        )
                    }
                },
                modifier = Modifier.fillMaxWidth().height(50.dp),
                colors = ButtonDefaults.buttonColors(MaterialTheme.colorScheme.onBackground)
            ){
                Text(
                    text = "Next",
                    fontFamily = urbanist_fontFamily(),
                    fontWeight = FontWeight.SemiBold,
                    fontSize = 16.sp,
                    softWrap = true,
                    color = MaterialTheme.colorScheme.background
                )
            }
        } else {
            Button(
                onClick = {
                    navController.navigate(navGraph.VerificationIntroScreen.route){
                        popUpTo(navGraph.SetUpScreen.route) {
                            inclusive = true
                        }
                    }
                },
                modifier = Modifier.fillMaxWidth().height(50.dp),
                colors = ButtonDefaults.buttonColors(MaterialTheme.colorScheme.onBackground)
            ){
                Text(
                    text = "Finish",
                    fontFamily = urbanist_fontFamily(),
                    fontWeight = FontWeight.SemiBold,
                    fontSize = 16.sp,
                    softWrap = true,
                    color = MaterialTheme.colorScheme.background
                )
            }
        }
    }
}

@Composable
@Preview(showBackground = true)
private fun Form1(){
    var idType by remember { mutableStateOf("") }

    Column(
        modifier = Modifier
            .fillMaxWidth()
            .aspectRatio(9/16f),
        horizontalAlignment = Alignment.Start,
        verticalArrangement = Arrangement.Top
    ) {
        Spacer(modifier = Modifier.height(20.dp))
        Text(
            text = "Verify your identity.",
            fontSize = 28.sp,
            lineHeight = 28.sp,
            maxLines = 2,
            softWrap = true,
            fontFamily = urbanist_fontFamily(),
            fontWeight = FontWeight.SemiBold,
            overflow = TextOverflow.Ellipsis
        )
        Spacer(modifier = Modifier.height(8.dp))
        Text(
            text = "Upload a government ID. This is never shown on your public profile.",
            textAlign = TextAlign.Start,
            fontSize = 18.sp,
            lineHeight = 20.sp,
            fontFamily = urbanist_fontFamily(),
            fontWeight = FontWeight.Normal,
            softWrap = true,
            overflow = TextOverflow.Ellipsis,
            modifier = Modifier.padding(top = 6.dp)
        )
        Spacer(modifier = Modifier.height(12.dp))
        Column {
            Text(
                text = "ID type",
                fontSize = 14.sp,
                fontWeight = FontWeight.SemiBold,
                fontFamily = urbanist_fontFamily(),
                modifier = Modifier.padding(start = 4.dp)
            )
            OutlinedTextField(
                value = idType,
                onValueChange = {
                    idType = it
                },
                placeholder = {
                    Text(
                        text = "e.g Aadhaar Card",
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
        Spacer(modifier = Modifier.height(20.dp))

        Card(
            modifier = Modifier
                .padding(start = 10.dp, end = 10.dp)
                .fillMaxWidth()
                .dashedBorder(cornerRadius = 8.dp)
                .clip(RoundedCornerShape(8.dp))
                .clickable(onClick = {}),
            colors = CardDefaults.cardColors(
                if(isSystemInDarkTheme()) VetraMainColors.blue950 else VetraMainColors.blue50
            ),
            shape = RoundedCornerShape(8.dp)
        ) {
            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(start = 8.dp, end = 8.dp, top = 16.dp, bottom = 16.dp),
                horizontalAlignment = Alignment.CenterHorizontally,
                verticalArrangement = Arrangement.Center
            ) {
                Icon(
                    imageVector = Icons.Outlined.Badge,
                    contentDescription = null,
                    modifier = Modifier.size(50.dp)
                )
                Text(
                    text = "Upload Front side.",
                    fontWeight = FontWeight.SemiBold,
                    fontFamily = urbanist_fontFamily(),
                    fontSize = 16.sp,
                    maxLines = 1,
                    softWrap = true
                )
                Text(
                    text = "JPG, PNG or PDF, max 10MB.",
                    fontWeight = FontWeight.SemiBold,
                    fontFamily = urbanist_fontFamily(),
                    fontSize = 14.sp,
                    maxLines = 1,
                    softWrap = true
                )
            }
        }
        Spacer(modifier = Modifier.height(20.dp))
        Card(
            modifier = Modifier
                .fillMaxWidth()
                .padding(start = 8.dp, end = 8.dp)
                .clip(RoundedCornerShape(12.dp)),
            colors = CardDefaults.cardColors(
                if(isSystemInDarkTheme()) VetraMainColors.blue900 else VetraMainColors.blue200
            ),
            shape = RoundedCornerShape(12.dp)
        ) {
            Row(
                modifier = Modifier.fillMaxWidth().padding(8.dp),
                horizontalArrangement = Arrangement.Start,
                verticalAlignment = Alignment.Top
            ) {
                Icon(
                    imageVector = Icons.Outlined.Shield,
                    contentDescription = null
                )
                Spacer(Modifier.width(8.dp))
                Text(
                    text = "Encrypted and used only for identity checks, per our privacy policy. \nYour id would be deleted in 7 days of verification.",
                    fontSize = 14.sp,
                    fontWeight = FontWeight.SemiBold,
                    fontFamily = urbanist_fontFamily(),
                    textAlign = TextAlign.Start
                )
            }
        }
    }
}

@Composable
@Preview(showBackground = true)
private fun Form2(){

    Column(
        modifier = Modifier
            .fillMaxWidth()
            .aspectRatio(9/16f),
        horizontalAlignment = Alignment.Start,
        verticalArrangement = Arrangement.Top
    ) {
        Spacer(modifier = Modifier.height(20.dp))
        Text(
            text = "Take a live selfie.",
            fontSize = 28.sp,
            lineHeight = 28.sp,
            maxLines = 2,
            softWrap = true,
            fontFamily = urbanist_fontFamily(),
            fontWeight = FontWeight.SemiBold,
            overflow = TextOverflow.Ellipsis
        )
        Spacer(modifier = Modifier.height(8.dp))
        Text(
            text = "We'll match this against your ID photo to confirm it's really you.",
            textAlign = TextAlign.Start,
            fontSize = 18.sp,
            lineHeight = 20.sp,
            fontFamily = urbanist_fontFamily(),
            fontWeight = FontWeight.Normal,
            softWrap = true,
            overflow = TextOverflow.Ellipsis,
            modifier = Modifier.padding(top = 6.dp)
        )
        Spacer(modifier = Modifier.height(24.dp))
        Row(
            modifier = Modifier.fillMaxWidth().padding(16.dp),
            horizontalArrangement = Arrangement.Center,
            verticalAlignment = Alignment.CenterVertically
        ) {
            Card(
                modifier = Modifier
                    .size(120.dp)
                    .dashedCircleBorder(),
                shape = CircleShape,
                colors = CardDefaults.cardColors(
                    if(isSystemInDarkTheme()) VetraMainColors.blue950 else VetraMainColors.blue50
                )
            ) {
                Row(
                    modifier = Modifier.fillMaxSize(),
                    horizontalArrangement = Arrangement.Center,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Icon(
                        imageVector = Icons.Outlined.CameraFront,
                        contentDescription = null,
                        modifier = Modifier.size(50.dp)
                    )
                }
            }
        }
        Spacer(Modifier.height(20.dp))
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .padding(start = 16.dp),
            horizontalAlignment = Alignment.Start,
            verticalArrangement = Arrangement.spacedBy(6.dp)
        ) {
            Text(
                text = "$BULLET_POINT Good lighting, face clearly visible",
                fontWeight = FontWeight.SemiBold,
                fontSize = 14.sp,
                fontFamily = urbanist_fontFamily()
            )
            Text(
                text = "$BULLET_POINT No sunglasses or filters",
                fontWeight = FontWeight.SemiBold,
                fontSize = 14.sp,
                fontFamily = urbanist_fontFamily()
            )
            Text(
                text = "$BULLET_POINT Look straight at the camera",
                fontWeight = FontWeight.SemiBold,
                fontSize = 14.sp,
                fontFamily = urbanist_fontFamily()
            )
        }
        Spacer(Modifier.height(18.dp))
        Card(
            modifier = Modifier
                .padding(start = 6.dp, end = 6.dp)
                .fillMaxWidth()
                .height(40.dp)
                .clip(RoundedCornerShape(12.dp))
                .clickable(onClick = {}),
            colors = CardDefaults.cardColors(MaterialTheme.colorScheme.background),
            border = BorderStroke(1.dp, MaterialTheme.colorScheme.onBackground.copy(0.7f)),
            shape = RoundedCornerShape(12.dp)
        ) {
            Row(
                modifier = Modifier.fillMaxSize(),
                horizontalArrangement = Arrangement.Center,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Text(
                    text = "Open Camera",
                    fontSize = 16.sp,
                    maxLines = 1,
                    fontWeight = FontWeight.SemiBold,
                    fontFamily = urbanist_fontFamily(),
                    color = MaterialTheme.colorScheme.onBackground
                )
                Spacer(Modifier.width(6.dp))
                Icon(
                    imageVector = Icons.Outlined.CameraAlt,
                    contentDescription = null,
                    modifier = Modifier.scale(0.9f)
                )
            }
        }
    }
}

@Composable
@Preview(showBackground = true)
private fun Form3(){
    var linkedIn by remember { mutableStateOf("") }
    var instagram by remember { mutableStateOf("") }
    var facebook by remember { mutableStateOf("") }
    var youtube by remember { mutableStateOf("") }
    var website by remember { mutableStateOf("") }

    Column(
        modifier = Modifier
            .fillMaxWidth()
            .aspectRatio(9/16f)
            .verticalScroll(rememberScrollState()),
        horizontalAlignment = Alignment.Start,
        verticalArrangement = Arrangement.Top
    ) {
        Spacer(modifier = Modifier.height(20.dp))
        Text(
            text = "Link your social profiles.",
            fontSize = 28.sp,
            lineHeight = 28.sp,
            maxLines = 2,
            softWrap = true,
            fontFamily = urbanist_fontFamily(),
            fontWeight = FontWeight.SemiBold,
            overflow = TextOverflow.Ellipsis
        )
        Spacer(modifier = Modifier.height(8.dp))
        Text(
            text = "Optional, but boosts trust — adds a badge matches can see.",
            textAlign = TextAlign.Start,
            fontSize = 18.sp,
            lineHeight = 20.sp,
            fontFamily = urbanist_fontFamily(),
            fontWeight = FontWeight.Normal,
            softWrap = true,
            overflow = TextOverflow.Ellipsis,
            modifier = Modifier.padding(top = 6.dp)
        )
        Spacer(modifier = Modifier.height(20.dp))
        Column {
            Text(
                text = "LinkedIn",
                fontSize = 14.sp,
                fontWeight = FontWeight.SemiBold,
                fontFamily = urbanist_fontFamily(),
                modifier = Modifier.padding(start = 4.dp)
            )
            OutlinedTextField(
                value = linkedIn,
                onValueChange = {
                    linkedIn = it
                },
                placeholder = {
                    Text(
                        text = "LinkedIn Url",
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
        Spacer(modifier = Modifier.height(8.dp))
        Column {
            Text(
                text = "Instagram",
                fontSize = 14.sp,
                fontWeight = FontWeight.SemiBold,
                fontFamily = urbanist_fontFamily(),
                modifier = Modifier.padding(start = 4.dp)
            )
            OutlinedTextField(
                value = instagram,
                onValueChange = {
                    instagram = it
                },
                placeholder = {
                    Text(
                        text = "Instagram Url",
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
        Spacer(modifier = Modifier.height(8.dp))
        Column {
            Text(
                text = "Facebook",
                fontSize = 14.sp,
                fontWeight = FontWeight.SemiBold,
                fontFamily = urbanist_fontFamily(),
                modifier = Modifier.padding(start = 4.dp)
            )
            OutlinedTextField(
                value = facebook,
                onValueChange = {
                    facebook = it
                },
                placeholder = {
                    Text(
                        text = "FaceBook Url",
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
        Spacer(modifier = Modifier.height(8.dp))
        Column {
            Text(
                text = "YouTube",
                fontSize = 14.sp,
                fontWeight = FontWeight.SemiBold,
                fontFamily = urbanist_fontFamily(),
                modifier = Modifier.padding(start = 4.dp)
            )
            OutlinedTextField(
                value = youtube,
                onValueChange = {
                    youtube = it
                },
                placeholder = {
                    Text(
                        text = "YouTube Url",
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
        Spacer(modifier = Modifier.height(8.dp))
        Column {
            Text(
                text = "Website",
                fontSize = 14.sp,
                fontWeight = FontWeight.SemiBold,
                fontFamily = urbanist_fontFamily(),
                modifier = Modifier.padding(start = 4.dp)
            )
            OutlinedTextField(
                value = website,
                onValueChange = {
                    website = it
                },
                placeholder = {
                    Text(
                        text = "Website Url",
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
        Spacer(Modifier.height(14.dp))
        Card(
            modifier = Modifier
                .fillMaxWidth()
                .padding(start = 8.dp, end = 8.dp)
                .clip(RoundedCornerShape(12.dp)),
            colors = CardDefaults.cardColors(
                if(isSystemInDarkTheme()) VetraMainColors.blue900 else VetraMainColors.blue200
            ),
            shape = RoundedCornerShape(12.dp)
        ) {
            Row(
                modifier = Modifier.fillMaxWidth().padding(8.dp),
                horizontalArrangement = Arrangement.Start,
                verticalAlignment = Alignment.Top
            ) {
                Icon(
                    imageVector = Icons.Outlined.Shield,
                    contentDescription = null
                )
                Spacer(Modifier.width(8.dp))
                Text(
                    text = "We only check that the account exists and matches your name — we never post on your behalf. You can Choose what to display on your profile.",
                    fontSize = 14.sp,
                    fontWeight = FontWeight.SemiBold,
                    fontFamily = urbanist_fontFamily(),
                    textAlign = TextAlign.Start
                )
            }
        }
    }
}