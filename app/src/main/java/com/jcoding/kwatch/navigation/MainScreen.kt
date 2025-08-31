package com.jcoding.kwatch.navigation

import android.annotation.SuppressLint
import androidx.compose.material3.Scaffold
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.navigation.NavGraph.Companion.findStartDestination
import androidx.navigation.NavHostController
import androidx.navigation.compose.currentBackStackEntryAsState
import androidx.navigation.compose.rememberNavController
import com.jcoding.kwatch.screens.composable.bottomnav.BottomBar
import com.jcoding.kwatch.ui.theme.Soft

@SuppressLint("UnusedMaterialScaffoldPaddingParameter")
@Composable
fun MainScreen(
    onLogOut: () -> Unit
) {
    val navController = rememberNavController()
    val screens = listOf(
        Screens.Home,
        Screens.Search,
        Screens.Download,
        Screens.Profile
    )

    val navStackBackEntry by navController.currentBackStackEntryAsState()
    val currentDestination = navStackBackEntry?.destination

    Scaffold(
        containerColor = Soft,
        bottomBar = { BottomBar(
            screens = screens,
            currentDestination = currentDestination,
            onItemClicked = {
                navController.navigate(it) {
                    popUpTo(navController.graph.findStartDestination().id)
                    launchSingleTop = true
                    restoreState = true
                }
            }
        ) },
    ) { padding ->
        MainGraph(
            navController = navController,
            padding = padding,
            onLogOut = onLogOut
        )
    }
}



