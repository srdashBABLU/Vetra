package com.truelokal.vetra.presentation.screens

import androidx.compose.animation.core.Spring
import androidx.compose.animation.core.spring
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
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
import androidx.compose.foundation.pager.HorizontalPager
import androidx.compose.foundation.pager.rememberPagerState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.outlined.ArrowBack
import androidx.compose.material3.Button
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.ExperimentalMaterial3ExpressiveApi
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.scale
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.graphicsLayer
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.compose.ui.util.lerp
import androidx.navigation.NavController
import androidx.navigation.compose.rememberNavController
import com.russhwolf.settings.Settings
import com.truelokal.vetra.data.app.AppSettings
import com.truelokal.vetra.data.manager.urbanist_fontFamily
import com.truelokal.vetra.navigation.navGraph
import com.truelokal.vetra.navigation.route
import kotlinx.coroutines.launch
import org.jetbrains.compose.resources.painterResource
import vetra.shared.generated.resources.Res
import vetra.shared.generated.resources.image1Dark
import vetra.shared.generated.resources.image1Light
import vetra.shared.generated.resources.image2Dark
import vetra.shared.generated.resources.image2Light
import vetra.shared.generated.resources.image3Dark
import vetra.shared.generated.resources.image3Light
import kotlin.math.absoluteValue

@Suppress("FrequentlyChangingValue")
@OptIn(ExperimentalMaterial3ExpressiveApi::class)
@Composable
@Preview(showBackground = true)
fun OnboardingScreen(
    innerPaddingValues: PaddingValues = PaddingValues(0.dp),
    navController: NavController = rememberNavController(),
    appSettings : AppSettings = AppSettings(remember {
        Settings()
    })
) {
    val pagerState = rememberPagerState(
        initialPage = 0,
        pageCount = { 3 }
    )
    val scope = rememberCoroutineScope()

    Column(
        modifier = Modifier.fillMaxSize().padding(innerPaddingValues)
            .padding(start = 12.dp, end = 12.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.SpaceBetween
    ) {
        Row(
            modifier = Modifier.fillMaxWidth().padding(end = 8.dp),
            horizontalArrangement = Arrangement.End,
            verticalAlignment = Alignment.CenterVertically
        ) {
            TextButton(
                enabled = pagerState.currentPage != pagerState.pageCount - 1,
                onClick = {
                    scope.launch {
                        pagerState.animateScrollToPage(
                            pagerState.pageCount - 1,
                            animationSpec = spring(
                                dampingRatio = Spring.DampingRatioNoBouncy,
                                stiffness = Spring.StiffnessMediumLow
                            )
                        )
                    }
                }
            ) {
                Text(
                    text = "Skip",
                    color = if (pagerState.currentPage != pagerState.pageCount - 1) MaterialTheme.colorScheme.onBackground else Color.Transparent
                )
            }
        }
        HorizontalPager(
            state = pagerState,
            modifier = Modifier.fillMaxWidth()
        ) { page ->
            when (page) {
                0 -> {
                    Column(
                        modifier = Modifier.fillMaxWidth().padding(start = 6.dp, end = 6.dp)
                            .weight(1f),
                        horizontalAlignment = Alignment.Start,
                        verticalArrangement = Arrangement.SpaceBetween
                    ) {
                        val pageOffset = (
                                (pagerState.currentPage - page) +
                                        pagerState.currentPageOffsetFraction
                                ).absoluteValue

                        val scale = lerp(
                            start = 0.85f,
                            stop = 1f,
                            fraction = 1f - pageOffset.coerceIn(0f, 1f)
                        )

                        Card(
                            modifier = Modifier.fillMaxWidth()
                                .aspectRatio(1 / 1f)
                                .graphicsLayer {
                                    scaleX = scale
                                    scaleY = scale
                                }
                        ) {
                            Row(
                                modifier = Modifier.fillMaxSize(),
                                horizontalArrangement = Arrangement.Center,
                                verticalAlignment = Alignment.CenterVertically
                            ) {
                                Image(
                                    painter = painterResource(if (isSystemInDarkTheme()) Res.drawable.image1Dark else Res.drawable.image1Light),
                                    contentDescription = null,
                                    modifier = Modifier.fillMaxSize()
                                )
                            }
                        }
                        Column(
                            modifier = Modifier.fillMaxWidth().aspectRatio(2 / 1f)
                        ) {
                            Spacer(Modifier.height(18.dp))
                            Text(
                                text = "Built on Verified Persons.",
                                fontSize = 28.sp,
                                lineHeight = 28.sp,
                                maxLines = 2,
                                softWrap = true,
                                fontFamily = urbanist_fontFamily(),
                                fontWeight = FontWeight.SemiBold,
                                overflow = TextOverflow.Ellipsis
                            )
                            Text(
                                text = "Every Profile is Backed by real Identity, education, and employment checks - so trust isn't a guess.",
                                textAlign = TextAlign.Start,
                                fontSize = 18.sp,
                                lineHeight = 20.sp,
                                fontFamily = urbanist_fontFamily(),
                                fontWeight = FontWeight.Normal,
                                softWrap = true,
                                overflow = TextOverflow.Ellipsis,
                                modifier = Modifier.padding(top = 6.dp)
                            )
                            Spacer(Modifier.height(50.dp))
                        }
                    }
                }

                1 -> {
                    Column(
                        modifier = Modifier.fillMaxWidth().padding(start = 6.dp, end = 6.dp)
                            .weight(1f),
                        horizontalAlignment = Alignment.Start,
                        verticalArrangement = Arrangement.SpaceBetween
                    ) {
                        val pageOffset = (
                                (pagerState.currentPage - page) +
                                        pagerState.currentPageOffsetFraction
                                ).absoluteValue

                        val scale = lerp(
                            start = 0.85f,
                            stop = 1f,
                            fraction = 1f - pageOffset.coerceIn(0f, 1f)
                        )

                        Card(
                            modifier = Modifier.fillMaxWidth()
                                .aspectRatio(1 / 1f)
                                .graphicsLayer {
                                    scaleX = scale
                                    scaleY = scale
                                }
                        ) {
                            Row(
                                modifier = Modifier.fillMaxSize(),
                                horizontalArrangement = Arrangement.Center,
                                verticalAlignment = Alignment.CenterVertically
                            ) {
                                Image(
                                    painter = painterResource(if (isSystemInDarkTheme()) Res.drawable.image2Dark else Res.drawable.image2Light),
                                    contentDescription = null,
                                    modifier = Modifier.fillMaxSize()
                                )
                            }
                        }
                        Column(
                            modifier = Modifier.fillMaxWidth().aspectRatio(2 / 1f)
                        ) {
                            Spacer(Modifier.height(18.dp))
                            Text(
                                text = "Matches that make sense.",
                                fontSize = 28.sp,
                                lineHeight = 28.sp,
                                maxLines = 2,
                                softWrap = true,
                                fontFamily = urbanist_fontFamily(),
                                fontWeight = FontWeight.SemiBold,
                                overflow = TextOverflow.Ellipsis
                            )
                            Text(
                                text = "Our compatibility engine weighs your value, lifestyle, and preferences to surface meaningful matches.",
                                textAlign = TextAlign.Start,
                                fontSize = 18.sp,
                                lineHeight = 20.sp,
                                fontFamily = urbanist_fontFamily(),
                                fontWeight = FontWeight.Normal,
                                softWrap = true,
                                overflow = TextOverflow.Ellipsis,
                                modifier = Modifier.padding(top = 6.dp)
                            )
                            Spacer(Modifier.height(50.dp))
                        }
                    }
                }

                2 -> {
                    Column(
                        modifier = Modifier.fillMaxWidth().padding(start = 6.dp, end = 6.dp)
                            .weight(1f),
                        horizontalAlignment = Alignment.Start,
                        verticalArrangement = Arrangement.SpaceBetween
                    ) {
                        val pageOffset = (
                                (pagerState.currentPage - page) +
                                        pagerState.currentPageOffsetFraction
                                ).absoluteValue

                        val scale = lerp(
                            start = 0.85f,
                            stop = 1f,
                            fraction = 1f - pageOffset.coerceIn(0f, 1f)
                        )

                        Card(
                            modifier = Modifier.fillMaxWidth()
                                .aspectRatio(1 / 1f)
                                .graphicsLayer {
                                    scaleX = scale
                                    scaleY = scale
                                }
                        ) {
                            Row(
                                modifier = Modifier.fillMaxSize(),
                                horizontalArrangement = Arrangement.Center,
                                verticalAlignment = Alignment.CenterVertically
                            ) {
                                Image(
                                    painter = painterResource(if (isSystemInDarkTheme()) Res.drawable.image3Dark else Res.drawable.image3Light),
                                    contentDescription = null,
                                    modifier = Modifier.fillMaxSize()
                                )
                            }
                        }
                        Column(
                            modifier = Modifier.fillMaxWidth().aspectRatio(2 / 1f)
                        ) {
                            Spacer(Modifier.height(18.dp))
                            Text(
                                text = "Family, involved your way.",
                                fontSize = 28.sp,
                                lineHeight = 28.sp,
                                maxLines = 2,
                                softWrap = true,
                                fontFamily = urbanist_fontFamily(),
                                fontWeight = FontWeight.SemiBold,
                                overflow = TextOverflow.Ellipsis
                            )
                            Text(
                                text = "Invite parents or guardians to help, or keep the journey entirely your own. You're always in control.",
                                textAlign = TextAlign.Start,
                                fontSize = 18.sp,
                                lineHeight = 20.sp,
                                fontFamily = urbanist_fontFamily(),
                                fontWeight = FontWeight.Normal,
                                softWrap = true,
                                overflow = TextOverflow.Ellipsis,
                                modifier = Modifier.padding(top = 6.dp)
                            )
                            Spacer(Modifier.height(50.dp))
                        }
                    }
                }
            }
        }
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.Center
        ) {

            repeat(pagerState.pageCount) { index ->

                val color =
                    if (pagerState.currentPage == index)
                        MaterialTheme.colorScheme.primary
                    else
                        MaterialTheme.colorScheme.outline

                Box(
                    modifier = Modifier
                        .padding(4.dp)
                        .size(10.dp)
                        .clip(CircleShape)
                        .background(color)
                )
            }
        }
        Row(
            modifier = Modifier.fillMaxWidth().padding(8.dp),
            horizontalArrangement = Arrangement.spacedBy(8.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            if (pagerState.currentPage > 0) {
                Card(
                    modifier = Modifier.size(50.dp),
                    shape = CircleShape,
                    colors = CardDefaults.cardColors(MaterialTheme.colorScheme.background),
                    border = BorderStroke(0.6.dp, MaterialTheme.colorScheme.onBackground)
                ) {
                    Row(
                        modifier = Modifier.fillMaxSize().clickable(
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
                        ),
                        horizontalArrangement = Arrangement.Center,
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Icon(
                            imageVector = Icons.AutoMirrored.Outlined.ArrowBack,
                            contentDescription = null,
                            modifier = Modifier.scale(0.9f)
                        )
                    }
                }
            }

            if (pagerState.currentPage < pagerState.pageCount - 1) {
                Button(
                    modifier = Modifier.height(50.dp).weight(1f),
                    onClick = {
                        scope.launch {
                            pagerState.animateScrollToPage(
                                pagerState.currentPage + 1,
                                animationSpec = spring(
                                    dampingRatio = Spring.DampingRatioNoBouncy,
                                    stiffness = Spring.StiffnessMediumLow
                                )
                            )
                        }
                    }
                ) {
                    Text(
                        text = "Next",
                        fontWeight = FontWeight.SemiBold,
                        fontSize = 18.sp,
                        fontFamily = urbanist_fontFamily(),
                        lineHeight = 18.sp
                    )
                }
            } else {
                Button(
                    modifier = Modifier.height(50.dp).weight(1f),
                    onClick = {
                        appSettings.setOnboardingCompleted(true)
                        navController.navigate(navGraph.Signup.route) {
                            popUpTo(0) {
                                inclusive = true
                            }
                        }
                    }
                ) {
                    Text(
                        text = "Get Started",
                        fontWeight = FontWeight.SemiBold,
                        fontSize = 18.sp,
                        fontFamily = urbanist_fontFamily(),
                        lineHeight = 18.sp
                    )
                }
            }

        }
    }

}