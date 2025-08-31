package com.jcoding.kwatch.screens.search

import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Card
import androidx.compose.material.CircularProgressIndicator
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Close
import androidx.compose.material3.CardDefaults
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.RectangleShape
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.vectorResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.hilt.navigation.compose.hiltViewModel
import androidx.navigation.NavController
import androidx.paging.compose.items
import com.jcoding.kwatch.R
import com.jcoding.kwatch.core.util.Constant
import com.jcoding.kwatch.core.util.Resource
import com.jcoding.kwatch.data.dto.KwatchMovie
import com.jcoding.kwatch.navigation.Screens
import com.jcoding.kwatch.screens.search.component.ChipGroupCompose
import com.jcoding.kwatch.screens.home.component.MovieListHeader
import com.jcoding.kwatch.screens.search.component.SearchBar
import com.jcoding.kwatch.screens.search.state.SearchUiState
import com.jcoding.kwatch.screens.search.viewmodel.SearchViewModel
import com.jcoding.kwatch.ui.theme.PrimaryDark
import com.jcoding.kwatch.ui.theme.Soft
import com.skydoves.landscapist.CircularReveal
import com.skydoves.landscapist.ShimmerParams
import com.skydoves.landscapist.coil.CoilImage
import androidx.paging.compose.collectAsLazyPagingItems


@Composable
fun SearchScreen(
    navController: NavController,
    viewModel: SearchViewModel = hiltViewModel(),
    paddingValues: PaddingValues
) {
    val state by viewModel.searchListSate.collectAsState()
    val searchedMovies = viewModel.searchMovies.collectAsLazyPagingItems()
    val newText by viewModel.searchText.collectAsState()
    val genres = viewModel.movieGenres
    val selectedGenre = viewModel.selectedGenre.value

    Column(
        modifier = Modifier
            .padding(paddingValues = paddingValues)
            .background(Soft)
            .padding(top = 8.dp)
            .fillMaxSize()
    ) {

        Column(
            modifier = Modifier.padding(vertical = 4.dp, horizontal = 16.dp)
        ){
            SearchBar(
                newText = newText,
                onSearchWithButtonClicked = {viewModel.searchItem(buttonClicked = true)},
                onSearchText = viewModel::changeSearchText
            )
        }
        ChipGroupCompose(
            genres = genres,
            selectedGenre = selectedGenre
            ){
            viewModel.selectedGenre.value = it
            viewModel.refreshAll()
        }


        if(state.isLoading){
            Column(
                modifier = Modifier.fillMaxSize(),
                verticalArrangement = Arrangement.Center,
                horizontalAlignment = Alignment.CenterHorizontally
            ){
                CircularProgressIndicator()
                Text(
                    text = "is Loading......",
                    modifier = Modifier
                        .padding(top= 16.dp),
                    style = MaterialTheme.typography.bodySmall.copy(fontSize = 17.sp)
                )
            }
        }

        else if(state.error.isNotEmpty()){
            Column(
                modifier = Modifier.fillMaxSize(),
                verticalArrangement = Arrangement.Center,
                horizontalAlignment = Alignment.CenterHorizontally
            ) {
                Text(text = "Error in retrieving data")
            }
        }

        else if(!(state.isLoading) && state.error.isEmpty() && searchedMovies.itemCount == 0){
            Column(
                modifier = Modifier.fillMaxSize(),
                verticalArrangement = Arrangement.Top,
                horizontalAlignment = Alignment.CenterHorizontally
            ) {
                Text(
                    text = "Type keyword to search movie",
                    modifier = Modifier.padding(top = 50.dp),
                    color = Color.LightGray
                )
            }
        }

        else {
            LazyColumn(
                modifier = Modifier.padding(bottom = 20.dp)
//                contentPadding = PaddingValues(bottom = 100.dp)
            ){

                items(searchedMovies){ kmovie->
                    kmovie?.let{ item ->
                        MovieSearchItem(
                            kwatchMovie = item,
                            onMovieClick = {
                                navController.navigate(Screens.MovieDetails.route+ "/${it}")
                            },
                            getFirstGenre = { genres ->
                                if(genres.isNotEmpty()){
                                    viewModel.movieGenres.find {
                                        it.id == genres[0]
                                    }!!.name + " | Movie"
                                }
                                else{
                                    "No Genre | Movie"
                                }

                            }
                            )
                    }
                }

                /*item{
                    RecommendedMovies()
                }*/
            }
        }

    }
}


@Composable
fun MovieSearchItem(
    modifier: Modifier = Modifier,
    kwatchMovie: KwatchMovie,
    onMovieClick: (Int) -> Unit,
    getFirstGenre: (List<Int>) -> String
) {
    Row(
        modifier = modifier
            .fillMaxWidth()
            .padding(16.dp)
            .height(160.dp)
            .clip(RoundedCornerShape(8.dp))
            .clickable { onMovieClick(kwatchMovie.id) }
            .background(Color.DarkGray),
    ) {
        // Image
        Card(
            shape = RoundedCornerShape(4.dp),
            elevation = CardDefaults.elevatedCardElevation(4.dp),
            modifier = Modifier.width(width = 150.dp)
        ) {
            val imageUrl = Constant.IMAGE_PATH + kwatchMovie.backdrop_path
            CoilImage(
                imageModel = imageUrl,
                shimmerParams = ShimmerParams(
                    baseColor = Soft,
                    highlightColor = PrimaryDark,
                    durationMillis = 500,
                    dropOff = 0.65F,
                    tilt = 20F
                ),
                failure = {
                    Box(
                        contentAlignment = Alignment.Center,
                        modifier = Modifier.fillMaxSize()
                    ) {
                        Icon(
                            imageVector = ImageVector.vectorResource(R.drawable.filter),
                            contentDescription = "No image",
                            tint = MaterialTheme.colorScheme.onSurface.copy(alpha = 0.6f)
                        )
                    }
                },
                contentScale = ContentScale.Crop,
                modifier = Modifier.fillMaxSize(),
                contentDescription = "Movie poster"
            )
        }

        // Movie details
        Column(
            modifier = Modifier
                .weight(1f)
                .padding(horizontal = 8.dp, vertical = 4.dp),
            verticalArrangement = Arrangement.spacedBy(4.dp)
        ) {
            Text(
                text = kwatchMovie.title,
                style = MaterialTheme.typography.titleMedium.copy(fontWeight = FontWeight.Bold),
//                color = MaterialTheme.colorScheme.onSurface,
                maxLines = 2,
                overflow = TextOverflow.Ellipsis
            )
            Spacer(Modifier.height(8.dp))
            Text(
                text = "Released: ${kwatchMovie.release_date}",
                style = MaterialTheme.typography.labelLarge,
                color = MaterialTheme.colorScheme.onBackground.copy(alpha = 0.8f)
//                color = MaterialTheme.colorScheme.onSurface.copy(alpha = 0.7f)
            )
            Text(
                text = "Popularity: ${kwatchMovie.popularity}",
                style = MaterialTheme.typography.labelLarge,
                color = MaterialTheme.colorScheme.onBackground.copy(alpha = 0.7f)
            )
            Text(
                text = "Genre: ${getFirstGenre(kwatchMovie.genre_ids)}",
                style = MaterialTheme.typography.labelLarge,
                color = MaterialTheme.colorScheme.onBackground.copy(alpha = 0.7f)
//                color = MaterialTheme.colorScheme.onSurface.copy(alpha = 0.7f)
            )
        }
    }
}



@Composable
fun RecommendedMovies() {

    Column{
        MovieListHeader(title = "Recommended for you")
//        MostPopularList()
    }
}




