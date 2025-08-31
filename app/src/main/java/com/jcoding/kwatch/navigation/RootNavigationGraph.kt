package com.jcoding.kwatch.navigation

import android.util.Log
import androidx.compose.animation.AnimatedVisibility
import androidx.compose.animation.core.tween
import androidx.compose.animation.fadeIn
import androidx.compose.animation.fadeOut
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.material3.Button
import androidx.compose.material.CircularProgressIndicator
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.navigation.*
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.jcoding.kwatch.screens.OnBoardingScreen
import com.jcoding.kwatch.screens.profile.ProfileScreen



@Composable
fun RootNavigationGraph(
    modifier: Modifier,
    navController: NavHostController,
    startDestination: String
) {
        NavHost(
            modifier = modifier,
            navController = navController,
            route = Graph.ROOT,
            startDestination = startDestination,
        ) {

            composable(
                route = Graph.ON_BOARDING,
            ) {
                OnBoardingScreen(moveToNextScreen = navController::navigateToAuth)
            }

            onAuthGraph(
                onSignUpButtonClicked = navController::navigateToSignUpScreen,
                onLoginButtonClicked = {
                    navController.navigateToSignInScreen()
                },
                onBackClicked = navController::navigateUp,
                loginAction = navController::navigateToMain,
                onForgetPasswordClicked = {}
            )

            mainGraph(
                onLogOut = { navController.navigateOutAndClearBackStack() }
            )
        }
}




fun NavGraphBuilder.mainGraph(
    onLogOut: () -> Unit
){
    navigation(
        route = Graph.MAIN,
        startDestination = "nav"
    ){
        composable(
            route = "nav"
        ){
            MainScreen(
                onLogOut = onLogOut
            )
        }
    }
}




object Graph{
    const val ROOT = "root_graph"
    const val MAIN = "main_graph"
    const val Auth = "auth_graph"
    const val ON_BOARDING = "on_boarding_graph"
}



fun NavHostController.navigateToSignUpScreen(){
    navigate(AuthScreens.SignUp.route)
}

fun NavHostController.navigateToSignInScreen(){
    navigate(AuthScreens.SignIn.route)
}

fun NavHostController.navigateToMain(){
    navigate(Graph.MAIN)
}

fun NavHostController.navigateToAuth (){
    navigate(Graph.Auth)
}

fun NavHostController.navigateToResetPassword(){
    navigate(AuthScreens.ResetPassword.route)
}

fun NavController.navigateOutAndClearBackStack(){
    navigate(Graph.Auth){
        popUpTo(graph.startDestinationId) {
            saveState = false
            inclusive = true
        }
        launchSingleTop = true
        restoreState = false
    }
}


