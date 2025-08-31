package com.jcoding.kwatch.navigation

import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.padding
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.navigation.*
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import com.jcoding.kwatch.screens.cast_details.CastDetailsScreen
import com.jcoding.kwatch.screens.download.DownloadScreen
import com.jcoding.kwatch.screens.edit_profile.EditProfileScreen
import com.jcoding.kwatch.screens.home.HomeScreen
import com.jcoding.kwatch.screens.movie_detail.MovieDetailScreen
import com.jcoding.kwatch.screens.profile.ProfileScreen
import com.jcoding.kwatch.screens.search.SearchScreen
import com.jcoding.kwatch.screens.splash.SplashScreen

@Composable
fun MainGraph(
    navController: NavHostController,
    padding: PaddingValues,
    onLogOut: () -> Unit
) {
    NavHost(
        navController = navController,
        startDestination = Screens.Home.route
    ) {

        composable(route = Screens.Home.route)
        {
//            navController.popBackStack()
            HomeScreen(
                navController = navController,
                paddingValues = padding,
                onProfileClick = { navController.navigate(Screens.Profile.route) },
                onFavoriteClick = {},
                onSearchClick = { navController.navigate(Screens.Search.route) }
            )
        }


        composable(route = Screens.Search.route)
        {
//            navController.popBackStack()
            SearchScreen(
                navController = navController,
                paddingValues = padding
            )
        }

        composable(route = Screens.Download.route)
        {
//            navController.popBackStack()
            DownloadScreen(
                navController = navController,
                paddingValues = padding
            )
        }



        composable(route = Screens.Profile.route)
        {
//            navController.popBackStack()
            ProfileScreen(
                navController = navController,
                paddingValues = padding,
                onLogout = onLogOut
            )
        }



        composable(route = Screens.ProfileEdit.route)
        {
            EditProfileScreen(
                navController = navController,
                paddingValues = padding
            )
        }



        composable(route =  Screens.MovieDetails.route + "/{movieId}",
            arguments = listOf(navArgument("movieId"){
                type = NavType.StringType
            })){
            MovieDetailScreen(
                paddingValues = padding,
                onNavigateUp = {
                    navController.navigateUp()
                },
                onNavigateTo = { route ->
                    navController.navigate(route)
                },
            )
        }

        composable(
            route = Screens.PersonDetails.route + "/{personId}",
            arguments = listOf(navArgument("personId") {
                type = NavType.StringType
            })
        ) {
            CastDetailsScreen(
                paddingValues = padding,
                onBackPress = {
                    navController.navigateUp()
                }
            )
        }

    }
}

