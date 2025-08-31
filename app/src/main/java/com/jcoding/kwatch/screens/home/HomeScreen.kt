package com.jcoding.kwatch.screens.home

import android.annotation.SuppressLint
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.material3.*
import androidx.compose.material.CircularProgressIndicator
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.hilt.navigation.compose.hiltViewModel
import androidx.navigation.NavController
import androidx.paging.compose.collectAsLazyPagingItems
import com.jcoding.kwatch.screens.home.component.CustomAppBar
import com.jcoding.kwatch.screens.home.component.NestedScrollView
import com.jcoding.kwatch.screens.home.states.UserState
import com.jcoding.kwatch.screens.home.viewmodel.HomeViewModel
import com.jcoding.kwatch.screens.sign_up.state.User
import com.jcoding.kwatch.ui.theme.Soft

@SuppressLint("UnusedMaterialScaffoldPaddingParameter")
@Composable
fun HomeScreen(
    viewModel: HomeViewModel = hiltViewModel(),
    navController: NavController,
    onProfileClick: () -> Unit,
    onFavoriteClick: () -> Unit,
    onSearchClick: () -> Unit,
    paddingValues: PaddingValues
) {

    val userState by viewModel.user.collectAsState()

    val trendingMovieState = viewModel.trendingMoviesState.value.collectAsLazyPagingItems()
    val upcomingMoviesState = viewModel.upcomingMoviesState.value.collectAsLazyPagingItems()
    val popularMoviesState = viewModel.popularMoviesState.value.collectAsLazyPagingItems()
    val genres = viewModel.movieGenres
    val selectedGenre = viewModel.selectedGenre.value

    val user =  userState.user

    if(user == null){
        Column(
            modifier = Modifier.fillMaxSize(),
            verticalArrangement = Arrangement.Center,
            horizontalAlignment = Alignment.CenterHorizontally
        ){
            CircularProgressIndicator()
        }
    }
    else{
        Scaffold(
            topBar = {
                CustomAppBar(
                    user = user,
                    onProfileClick = onProfileClick,
                    onFavoriteClick = onFavoriteClick,
                    onSearchClick = onSearchClick
                )
            },
            containerColor = Soft,
            modifier = Modifier.padding(paddingValues = paddingValues)
        ) {
                NestedScrollView(
                    onNavigateToMovie = { route ->
                        navController.navigate(route)
                    },
                    viewModel = viewModel,
                    trendingMovieState = trendingMovieState,
                    upcomingMoviesState = upcomingMoviesState,
                    popularMoviesState = popularMoviesState,
                    genres = genres,
                    selectedGenre = selectedGenre,
                    modifier = Modifier.padding(paddingValues = it),
                )
        }
    }
}
