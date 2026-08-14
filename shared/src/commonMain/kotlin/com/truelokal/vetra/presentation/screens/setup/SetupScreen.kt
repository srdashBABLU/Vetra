package com.truelokal.vetra.presentation.screens.setup

import androidx.compose.animation.core.FastOutSlowInEasing
import androidx.compose.animation.core.Spring
import androidx.compose.animation.core.spring
import androidx.compose.animation.core.tween
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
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
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.outlined.ArrowBack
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
import androidx.compose.runtime.Composable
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
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavController
import androidx.navigation.compose.rememberNavController
import com.truelokal.vetra.data.manager.dashedCircleBorder
import com.truelokal.vetra.data.manager.urbanist_fontFamily
import com.truelokal.vetra.navigation.navGraph
import com.truelokal.vetra.navigation.route
import com.truelokal.vetra.presentation.components.buttons.IconBackButton
import com.truelokal.vetra.presentation.theme.VetraMainColors
import kotlinx.coroutines.launch

@Composable
@Preview(showBackground = true)
fun SetupScreen(
    innerPaddingValues: PaddingValues = PaddingValues(0.dp),
    navController: NavController = rememberNavController()
){
    val pagerState = rememberPagerState(
        initialPage = 0,
        pageCount = { 4 }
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
                text = "${pagerState.currentPage + 1} of 4 ",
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
                3 -> Form4()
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
    var fullName by remember { mutableStateOf("") }
    var dob by remember { mutableStateOf("") }
    var gender by remember { mutableStateOf("") }
    var currentCity by remember { mutableStateOf("") }
    var state by remember { mutableStateOf("") }
    
    Column(
        modifier = Modifier
            .fillMaxWidth()
            .aspectRatio(9/16f),
        horizontalAlignment = Alignment.Start,
        verticalArrangement = Arrangement.Top
    ) {
        Spacer(modifier = Modifier.height(20.dp))
        Text(
            text = "Basic information",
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
            text = "Let's start with the essentials.",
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
                text = "Full name",
                fontSize = 14.sp,
                fontWeight = FontWeight.SemiBold,
                fontFamily = urbanist_fontFamily(),
                modifier = Modifier.padding(start = 4.dp)
            )
            OutlinedTextField(
                value = fullName,
                onValueChange = {
                    fullName = it
                },
                placeholder = {
                    Text(
                        text = "e.g Aditi Sharma",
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
                text = "Date of birth",
                fontSize = 14.sp,
                fontWeight = FontWeight.SemiBold,
                fontFamily = urbanist_fontFamily(),
                modifier = Modifier.padding(start = 4.dp)
            )
            OutlinedTextField(
                value = dob,
                onValueChange = {
                    dob = it
                },
                placeholder = {
                    Text(
                        text = "e.g DD/MM/YYYY",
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
                text = "Gender",
                fontSize = 14.sp,
                fontWeight = FontWeight.SemiBold,
                fontFamily = urbanist_fontFamily(),
                modifier = Modifier.padding(start = 4.dp)
            )
            OutlinedTextField(
                value = gender,
                onValueChange = {
                    gender = it
                },
                placeholder = {
                    Text(
                        text = "e.g Male/Female",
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
                text = "City",
                fontSize = 14.sp,
                fontWeight = FontWeight.SemiBold,
                fontFamily = urbanist_fontFamily(),
                modifier = Modifier.padding(start = 4.dp)
            )
            OutlinedTextField(
                value = currentCity,
                onValueChange = {
                    currentCity = it
                },
                placeholder = {
                    Text(
                        text = "e.g Kolkata",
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
                text = "State",
                fontSize = 14.sp,
                fontWeight = FontWeight.SemiBold,
                fontFamily = urbanist_fontFamily(),
                modifier = Modifier.padding(start = 4.dp)
            )
            OutlinedTextField(
                value = state,
                onValueChange = {
                    state = it
                },
                placeholder = {
                    Text(
                        text = "e.g Odisha",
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

    }
}

@Composable
@Preview(showBackground = true)
private fun Form2(){
    var religion by remember { mutableStateOf("") }
    var motherTongue by remember { mutableStateOf("") }
    var community by remember { mutableStateOf("") }

    Column(
        modifier = Modifier
            .fillMaxWidth()
            .aspectRatio(9/16f),
        horizontalAlignment = Alignment.Start,
        verticalArrangement = Arrangement.Top
    ) {
        Spacer(modifier = Modifier.height(20.dp))
        Text(
            text = "Community information",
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
            text = "Help us find more relevant matches for you.",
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
                text = "Religion",
                fontSize = 14.sp,
                fontWeight = FontWeight.SemiBold,
                fontFamily = urbanist_fontFamily(),
                modifier = Modifier.padding(start = 4.dp)
            )
            OutlinedTextField(
                value = religion,
                onValueChange = {
                    religion = it
                },
                placeholder = {
                    Text(
                        text = "e.g Hinduism",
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
        Spacer(modifier = Modifier.height(8.dp))
        Column {
            Text(
                text = "Mother tongue",
                fontSize = 14.sp,
                fontWeight = FontWeight.SemiBold,
                fontFamily = urbanist_fontFamily(),
                modifier = Modifier.padding(start = 4.dp)
            )
            OutlinedTextField(
                value = motherTongue,
                onValueChange = {
                    motherTongue = it
                },
                placeholder = {
                    Text(
                        text = "e.g Odia",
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
        Spacer(modifier = Modifier.height(8.dp))
        Column {
            Text(
                text = "Community / Caste",
                fontSize = 14.sp,
                fontWeight = FontWeight.SemiBold,
                fontFamily = urbanist_fontFamily(),
                modifier = Modifier.padding(start = 4.dp)
            )
            OutlinedTextField(
                value = community,
                onValueChange = {
                    community = it
                },
                placeholder = {
                    Text(
                        text = "e.g Brahman",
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
    }
}

@Composable
@Preview(showBackground = true)
private fun Form3(){
    var maritalStatus by remember { mutableStateOf("") }
    var highestEducation by remember { mutableStateOf("") }
    var profession by remember { mutableStateOf("") }

    Column(
        modifier = Modifier
            .fillMaxWidth()
            .aspectRatio(9/16f),
        horizontalAlignment = Alignment.Start,
        verticalArrangement = Arrangement.Top
    ) {
        Spacer(modifier = Modifier.height(20.dp))
        Text(
            text = "About you.",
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
            text = "A little more so matches understand your life stage.",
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
                text = "Marital status",
                fontSize = 14.sp,
                fontWeight = FontWeight.SemiBold,
                fontFamily = urbanist_fontFamily(),
                modifier = Modifier.padding(start = 4.dp)
            )
            OutlinedTextField(
                value = maritalStatus,
                onValueChange = {
                    maritalStatus = it
                },
                placeholder = {
                    Text(
                        text = "e.g Never married",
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
        Spacer(modifier = Modifier.height(8.dp))
        Column {
            Text(
                text = "Highest education",
                fontSize = 14.sp,
                fontWeight = FontWeight.SemiBold,
                fontFamily = urbanist_fontFamily(),
                modifier = Modifier.padding(start = 4.dp)
            )
            OutlinedTextField(
                value = highestEducation,
                onValueChange = {
                    highestEducation = it
                },
                placeholder = {
                    Text(
                        text = "e.g P.hD",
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
        Spacer(modifier = Modifier.height(8.dp))
        Column {
            Text(
                text = "Profession",
                fontSize = 14.sp,
                fontWeight = FontWeight.SemiBold,
                fontFamily = urbanist_fontFamily(),
                modifier = Modifier.padding(start = 4.dp)
            )
            OutlinedTextField(
                value = profession,
                onValueChange = {
                    profession = it
                },
                placeholder = {
                    Text(
                        text = "e.g Software Developer ",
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
    }
}

@Composable
@Preview(showBackground = true)
private fun Form4(){
    Column(
        modifier = Modifier
            .fillMaxWidth()
            .aspectRatio(9/16f),
        horizontalAlignment = Alignment.Start,
        verticalArrangement = Arrangement.Top
    ) {
        Spacer(modifier = Modifier.height(20.dp))
        Text(
            text = "Add your photo.",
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
            text = "Profiles with a clear photo get 3x more genuine interests.",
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
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.Center,
            verticalAlignment = Alignment.CenterVertically
        ) {
            Card(
                modifier = Modifier
                    .size(120.dp)
                    .dashedCircleBorder()
                    .clip(CircleShape)
                    .clickable(onClick = {}),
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
                        imageVector = Icons.Outlined.CameraAlt,
                        contentDescription = null,
                        modifier = Modifier.size(50.dp)
                    )
                }
            }
        }
        Spacer(modifier = Modifier.height(12.dp))
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.Center,
            verticalAlignment = Alignment.CenterVertically
        ) {
            Text(
                text = "Tap to upload a clear, recent photo.",
                fontWeight = FontWeight.SemiBold,
                fontFamily = urbanist_fontFamily(),
                fontSize = 14.sp,
                maxLines = 1,
                softWrap = true
            )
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
                    text = "Your photo will be reviewed as part of profile verification and is only shown to matched or approved users based on your privacy settings.",
                    fontSize = 14.sp,
                    fontWeight = FontWeight.SemiBold,
                    fontFamily = urbanist_fontFamily(),
                    textAlign = TextAlign.Start
                )
            }
        }
    }
}