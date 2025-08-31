package com.jcoding.kwatch.navigation

import android.util.Log
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.collectAsState
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.hilt.navigation.compose.hiltViewModel
import androidx.navigation.NavGraphBuilder
import androidx.navigation.NavHostController
import androidx.navigation.compose.composable
import androidx.navigation.navigation
import com.jcoding.kwatch.screens.PrivacyScreens
import com.jcoding.kwatch.screens.ResetPasswordScreen
import com.jcoding.kwatch.screens.sign_in.CreateNewPasswordScreen
import com.jcoding.kwatch.screens.sign_in.SignInScreen
import com.jcoding.kwatch.screens.sign_in.SignInSignUpScreen
import com.jcoding.kwatch.screens.sign_in.VerifyScreen
import com.jcoding.kwatch.screens.sign_in.viewmodel.SignInViewModel
import com.jcoding.kwatch.screens.sign_up.SignUpScreen


fun NavGraphBuilder.onAuthGraph(
    onSignUpButtonClicked: () -> Unit,
    onLoginButtonClicked: () -> Unit,
    onBackClicked: () -> Unit,
    loginAction: () -> Unit,
    onForgetPasswordClicked: () -> Unit,
){

    navigation(
        route = Graph.Auth,
        startDestination = AuthScreens.SignInSignUp.route
    ){
        composable(route = AuthScreens.SignInSignUp.route){
            SignInSignUpScreen(
                onSignUpButtonClicked = onSignUpButtonClicked,
                onLoginButtonClicked = onLoginButtonClicked,
                onBackClicked = onBackClicked,
//                setLoading = setLoading
            )
        }

        composable(route = AuthScreens.SignUp.route){
            SignUpScreen(
                onBackClicked = onBackClicked,
                login = onLoginButtonClicked
            )
        }

        composable(route = AuthScreens.SignIn.route){
            SignInScreen(
                loginAction = loginAction,
                onBackClicked = onBackClicked,
                onForgetPasswordClicked = onForgetPasswordClicked,
            )
        }

        composable(route = AuthScreens.Verification.route){
            VerifyScreen()
        }

        composable(route = AuthScreens.CreatePassword.route){
            CreateNewPasswordScreen(
                onBackClicked = onBackClicked,
                onResetButtonClicked = {}
                )
        }

        composable(route = AuthScreens.ResetPassword.route){
           ResetPasswordScreen(
               onBackClicked = onBackClicked,
               onNextButtonClicked = {}
           )
        }

        composable(route = AuthScreens.Privacy.route){
            PrivacyScreens(onBackClicked = onBackClicked)
        }
    }
}


@Composable
fun MyBox() {
    Box(modifier = Modifier
        .fillMaxSize()
        .background(Color.White))
}



sealed class AuthScreens(val route: String){
    object SignInSignUp: AuthScreens("sign_in_sign_up")
    object SignUp: AuthScreens("sign_up")
    object SignIn: AuthScreens("sign_in")
    object Verification: AuthScreens("verification")
    object CreatePassword: AuthScreens("create_password")
    object ResetPassword: AuthScreens("reset_password")
    object Privacy: AuthScreens("privacy")
}
