package com.jcoding.kwatch.screens.splash

import androidx.compose.animation.core.animateFloatAsState
import androidx.compose.animation.core.tween
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.size
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.alpha
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.unit.dp
import androidx.navigation.NavController
import com.jcoding.kwatch.R
import com.jcoding.kwatch.ui.theme.Soft
import kotlinx.coroutines.delay

@Composable
fun SplashScreen(
    navController: NavController
) {

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(Soft),
        verticalArrangement = Arrangement.Center,
        horizontalAlignment = Alignment.CenterHorizontally
    ){

        var animateLogo by remember { mutableStateOf(false)}

        val alphaAnim by animateFloatAsState(
            targetValue = if(animateLogo) 1f else 0f,
            animationSpec = tween(
                durationMillis = 5000
            )

        )

        LaunchedEffect(Unit){
            delay(1000)
            animateLogo = true
            delay(3000)
            navController.popBackStack()
//            navController.navigate(OnBoardingScreens.SignIn.route)
        }

        Icon(
            painter = painterResource(id = R.drawable.cinamax),
            contentDescription = "Cinema",
            modifier = Modifier
                .alpha(alpha = alphaAnim)
                .size(40.dp),
            tint = MaterialTheme.colorScheme.onPrimary
        )
    }
}