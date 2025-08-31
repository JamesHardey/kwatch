@file:OptIn(ExperimentalFoundationApi::class, ExperimentalAnimationApi::class)

package com.jcoding.kwatch.screens

import android.util.Log
import androidx.activity.compose.BackHandler
import androidx.annotation.DrawableRes
import androidx.compose.animation.AnimatedContent
import androidx.compose.animation.ExperimentalAnimationApi
import androidx.compose.animation.fadeIn
import androidx.compose.animation.fadeOut
import androidx.compose.animation.slideInHorizontally
import androidx.compose.animation.slideOutHorizontally
import androidx.compose.animation.with
import androidx.compose.foundation.ExperimentalFoundationApi
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.pager.HorizontalPager
import androidx.compose.foundation.pager.rememberPagerState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Button
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme.typography
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.vectorResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.jcoding.kwatch.R
import com.jcoding.kwatch.ui.theme.PrimaryBlueAccent
import com.jcoding.kwatch.ui.theme.Soft
import kotlinx.coroutines.launch
import kotlin.math.min


@OptIn(ExperimentalFoundationApi::class)
@Composable
fun OnBoardingScreen(
    moveToNextScreen: () -> Unit,
) {
    val pagerState = rememberPagerState(
        initialPage = 0,
        initialPageOffsetFraction = 0f,
        pageCount = { onboardingPages.size }
    )
    val coroutineScope = rememberCoroutineScope()

    Box(modifier = Modifier.fillMaxSize()) {

        // Add swipe detection for the entire screen
        HorizontalPager(
            state = pagerState,
            modifier = Modifier
                .fillMaxSize()
                .background(Color.Transparent)
        ) {  }


        AnimatedContent(
            targetState = pagerState.currentPage,
            transitionSpec = {
                if (targetState > initialState) {
                    fadeIn() + slideInHorizontally { fullWidth -> fullWidth } with
                            fadeOut() + slideOutHorizontally { fullWidth -> -fullWidth }
                } else {
                    fadeIn() + slideInHorizontally { fullWidth -> -fullWidth } with
                            fadeOut() + slideOutHorizontally { fullWidth -> fullWidth }
                }
            }, label = ""
        ) { page ->
            Box(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(bottom = 250.dp) // Adjust this value based on your card height
            ) {
                Image(
                    modifier = Modifier
                        .fillMaxWidth()
                        .fillMaxHeight()
                        .padding(16.dp),
                    painter = painterResource(id = onboardingPages[page].image),
                    contentDescription = null,
                    contentScale = ContentScale.Fit
                )
            }
        }

        // Fixed card position at bottom
        Box(
            modifier = Modifier
                .align(Alignment.BottomCenter)
                .fillMaxWidth()
        ) {
            OnBoardingCard(
                modifier = Modifier,
                title = onboardingPages[pagerState.currentPage].title,
                description = onboardingPages[pagerState.currentPage].description,
                currentPage = pagerState.currentPage,
                buttonIcon = onboardingPages[pagerState.currentPage].buttonIcon,
                onNextClicked = {
                    Log.d("Working", "Function Working")
                    if (pagerState.currentPage == onboardingPages.size - 1) {
                        moveToNextScreen()
                    } else {
                        coroutineScope.launch {
                            pagerState.animateScrollToPage(pagerState.currentPage + 1)
                        }
                    }
                },
                onPageClicked = { clickedPage ->
                    coroutineScope.launch {
                        pagerState.animateScrollToPage(clickedPage)
                    }
                }
            )
        }


        BackHandler {
            if (pagerState.currentPage != 0) {
                coroutineScope.launch {
                    pagerState.animateScrollToPage(pagerState.currentPage - 1)
                }
            }
        }
    }
}



@Composable
fun OnBoardingPageContent(
    index: Int,
    onBoarding: OnBoarding,
    onNextClicked: () -> Unit,
    onPageClicked: (Int) -> Unit
) {

    Box(
        modifier = Modifier
            .fillMaxSize(),
    )
    {
        Image(
            modifier = Modifier
                .padding(16.dp)
                .align(Alignment.TopCenter)
//                .size(350.dp)
//                .fillMaxWidth()
                .fillMaxHeight()
                .aspectRatio(1f)
                .background(Color.White.copy(alpha = 0.2f)),
//                .align(Alignment.Top),
            painter = painterResource(id = onBoarding.image),
            contentDescription = null,
            contentScale = ContentScale.Fit,
        )

        OnBoardingCard(
            modifier = Modifier
                .align(Alignment.BottomCenter),
            title = onBoarding.title,
            description = onBoarding.description,
            currentPage = index,
            buttonIcon = onBoarding.buttonIcon,
            onNextClicked = onNextClicked,
            onPageClicked = onPageClicked
        )
    }
}


@Composable
fun OnBoardingIndicators(
    modifier: Modifier = Modifier,
    currentPage: Int,
    color: Color,
    onPageClicked: (Int) -> Unit
) {
    Row(
        modifier = modifier,
        horizontalArrangement = Arrangement.Center
    ) {
        repeat(3) { index ->
            val (indicatorColor, width) = if (index == currentPage) {
                color to 40.dp// Active indicator color
            } else {
                color.copy(alpha = 0.4f) to 15.dp
            }

            Box(
                modifier = Modifier
                    .padding(4.dp)
                    .width(width)
                    .height(15.dp)
                    .clip(CircleShape)
                    .background(
                        indicatorColor
                    )
                    .clickable(onClick = {onPageClicked(index)})
            )
        }
    }
}



@Composable
fun OnBoardingCard(
    modifier: Modifier = Modifier,
    title: String,
    description: String,
    currentPage: Int,
    @DrawableRes buttonIcon: Int,
    onNextClicked: () -> Unit,
    onPageClicked: (Int) -> Unit
) {
    Column(
        modifier = modifier
            .padding(horizontal = 16.dp, vertical = 8.dp)
            .fillMaxWidth()
            .clip(RoundedCornerShape(20.dp))
            .background(Soft)
            .padding(16.dp),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Text(
            text = title,
            modifier = Modifier
                .padding(top = 16.dp)
                .fillMaxWidth(0.8f),
            style = typography.titleLarge.copy(fontWeight = FontWeight.Bold),
            color = Color.White,
            textAlign = TextAlign.Center
        )

        Spacer(Modifier.height(16.dp))

        Text(
            modifier = Modifier
                .fillMaxWidth(0.8f),
            text = description,
            style = typography.bodyMedium.copy(fontWeight = FontWeight.Bold),
            color = Color.LightGray,
            textAlign = TextAlign.Center
        )

        Spacer(Modifier.height(32.dp))

        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 16.dp),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically
        ) {
            OnBoardingIndicators(
                currentPage = currentPage,
                color = PrimaryBlueAccent,
                onPageClicked = onPageClicked
            )

            Image(
                painter = painterResource(id = buttonIcon),
                contentDescription = null,
                modifier = Modifier
                    .clickable {
                        Log.d("Working", "Function Working 2")
                        onNextClicked()
                    }
                    .size(50.dp),
                contentScale = ContentScale.Fit,
            )
        }
    }
}



@Preview(showSystemUi = true)
@Composable
fun PreviewButton() {
    Column(
        modifier = Modifier
            .fillMaxSize(),
        verticalArrangement = Arrangement.Center,
        horizontalAlignment = Alignment.CenterHorizontally
    ){

    }
}

data class OnBoarding(
    val title: String,
    val description: String,
    @DrawableRes val image: Int,
    @DrawableRes val buttonIcon: Int
)

val onboardingPages = listOf(
    OnBoarding(
        title = "Welcome to MyApp",
        description = "A hacker learns his world is a simulation and joins a rebellion against the machines.",
        image = R.drawable.image_1,
        buttonIcon = R.drawable.next
    ),
    OnBoarding(
        title = "Get Started",
        description = "A young lion prince flees his kingdom after the murder of his father and grows up in a distant land.",
        image = R.drawable.image_2,
        buttonIcon = R.drawable.next_2
    ),
    OnBoarding(
        title = "Enjoy!",
        description = "A team of thieves enter the dreams of their targets to steal or plant information.",
        image = R.drawable.image_3u,
        buttonIcon = R.drawable.next_3
    ),
)

data class OnboardingPreferences(
    val isOnboardingComplete: Boolean = false
)

