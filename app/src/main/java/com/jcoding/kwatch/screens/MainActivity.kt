package com.jcoding.kwatch.screens

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.core.splashscreen.SplashScreen.Companion.installSplashScreen
import androidx.hilt.navigation.compose.hiltViewModel
import androidx.lifecycle.lifecycleScope
import androidx.navigation.compose.rememberNavController
import com.jcoding.kwatch.navigation.RootNavigationGraph
import com.jcoding.kwatch.screens.movie_detail.LoadingScreen
import com.jcoding.kwatch.ui.theme.KWatchTheme
import dagger.hilt.android.AndroidEntryPoint
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.delay
import kotlinx.coroutines.launch


@AndroidEntryPoint
class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        val isSplashScreen = mutableStateOf(true)

        lifecycleScope.launch(Dispatchers.Default){
            delay(3000)

            isSplashScreen.value = false
        }

        installSplashScreen().apply{
            setKeepOnScreenCondition{
                isSplashScreen.value
            }
        }

        setContent {
            KWatchTheme {
                // A surface container using the 'background' color from the theme
                Surface(
                    modifier = Modifier.fillMaxSize(),
                    color = MaterialTheme.colorScheme.background
                ) {
                   MainAppView()
                }
            }
        }
    }
}

sealed class Screen(val route: String) {
    object Onboarding : Screen("onboarding")
    object Login : Screen("login")
    object ForgotPassword : Screen("forgot_password")
    object ResetPassword : Screen("reset_password")
    object SignUp : Screen("signup")
    object Home : Screen("home")
    object Search : Screen("search")
    object Details : Screen("details/{itemId}") {
        fun createRoute(itemId: String) = "details/$itemId"
    }
}


@Composable
fun MainAppView(
    modifier: Modifier = Modifier,
    mainViewModel: MainViewModel = hiltViewModel()
) {
    val navController = rememberNavController()
    val uiState by mainViewModel.uiState.collectAsState()

    if(uiState.startDestination == null){
        LoadingScreen()
    }
    else{
        RootNavigationGraph(
            modifier = modifier,
            navController = navController,
            startDestination = uiState.startDestination?:""
        )
    }
}



@Preview(showBackground = true)
@Composable
fun DefaultPreview() {
    KWatchTheme {
    }
}