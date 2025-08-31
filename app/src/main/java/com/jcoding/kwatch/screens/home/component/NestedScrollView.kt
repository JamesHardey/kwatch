package com.jcoding.kwatch.screens.home.component

import androidx.compose.animation.AnimatedVisibility
import androidx.compose.foundation.Image
import androidx.compose.foundation.ScrollState
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.snapshots.SnapshotStateList
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import androidx.navigation.NavController
import androidx.paging.LoadState
import androidx.paging.compose.LazyPagingItems
import androidx.paging.compose.collectAsLazyPagingItems
import androidx.paging.compose.items
import com.jcoding.kwatch.R
import com.jcoding.kwatch.core.util.Constant
import com.jcoding.kwatch.data.dto.Genre
import com.jcoding.kwatch.data.dto.KwatchMovie
import com.jcoding.kwatch.screens.composable.ChipGroupCompose
import com.jcoding.kwatch.navigation.Screens
import com.jcoding.kwatch.screens.home.viewmodel.HomeViewModel
import com.jcoding.kwatch.ui.theme.PrimaryDark
import com.jcoding.kwatch.ui.theme.PrimarySoft
import com.skydoves.landscapist.CircularReveal
import com.skydoves.landscapist.ShimmerParams
import com.skydoves.landscapist.coil.CoilImage

@Composable
fun NestedScrollView(
    onNavigateToMovie: (String) -> Unit,
    viewModel: HomeViewModel,
    modifier: Modifier = Modifier,
    trendingMovieState: LazyPagingItems<KwatchMovie>,
    upcomingMoviesState: LazyPagingItems<KwatchMovie>,
    popularMoviesState: LazyPagingItems<KwatchMovie>,
    genres: SnapshotStateList<Genre>,
    selectedGenre: Genre
) {

    val scrollState = rememberScrollState()

    Column(
        modifier = modifier
            .fillMaxSize()
            .verticalScroll(scrollState)
    ) {
        HeaderText(text = "Categories")
        ChipGroupCompose(genres = genres, selectedGenre = selectedGenre){
                viewModel.selectedGenre.value = it
                viewModel.refreshAll()
        }

        Spacer(modifier = Modifier.padding(bottom = 16.dp))
        HeaderText(text = "Upcoming", modifier = Modifier.padding(vertical = 8.dp))
        ScrollableMovieList(landscape = true,movies = upcomingMoviesState, onNavigateToMovie = onNavigateToMovie)
        Spacer(modifier = Modifier.height(10.dp))
        MovieListHeader(title = "Most Popular")
        ScrollableMovieList(movies = popularMoviesState, onNavigateToMovie = onNavigateToMovie)
        Spacer(modifier = Modifier.padding(8.dp))
        MovieListHeader(title = "Trending")
        ScrollableMovieList(movies = trendingMovieState, onNavigateToMovie = onNavigateToMovie)
        Spacer(modifier = Modifier.padding(8.dp))
        MovieListHeader(title = "Top-Rated")
        ScrollableMovieList(movies = upcomingMoviesState, onNavigateToMovie = onNavigateToMovie)
        Spacer(modifier = Modifier.height(20.dp))
    }
}


@Composable
fun ScrollableMovieList(
    landscape: Boolean = false,
    movies: LazyPagingItems<KwatchMovie>,
    onNavigateToMovie: (String) -> Unit,
    modifier: Modifier = Modifier
) {
    Box(
        modifier = modifier
            .fillMaxWidth()
            .height(if (landscape) 195.dp else 215.dp)
    ){
        when (movies.loadState.refresh){

            is LoadState.Loading -> {
                Column(
                    verticalArrangement = Arrangement.Center,
                    horizontalAlignment = Alignment.CenterHorizontally,
                    modifier = Modifier.fillMaxSize()
                ){
                    Text(
                        text = "Loading...."
                    )
                }
            }

            is LoadState.Error -> {
                Column(
                    verticalArrangement = Arrangement.Center,
                    horizontalAlignment = Alignment.CenterHorizontally,
                    modifier = Modifier.fillMaxWidth()
                ){
                    TextButton(onClick = {

                    }) {
                        Text(
                            text = "Error in Loading, Tap to retry"
                        )
                    }
                }
            }

            else -> {
                LazyRow(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.spacedBy(12.dp),
                    contentPadding =  PaddingValues(horizontal = 16.dp)
                ){

                    items(movies){ kwatchMovie ->

                        MovieCardItem(
                            landscape,
                            kwatchMovie!!
                        ) {
                            onNavigateToMovie(Screens.MovieDetails.route+ "/${it.id}")
                        }

                    }
                }
            }

        }

    }
}




@Composable
fun MovieCardItem(
    landscape: Boolean = false,
    kwatchMovie: KwatchMovie,
    onItemClick: (KwatchMovie) -> Unit
) {

    val width = if(landscape) 215.dp else 130.dp
    val height = if (landscape) 160.dp else 195.dp


    Card(
        modifier = Modifier
            .width(width)
            .fillMaxHeight()
//            .height(height)
            .clickable {
                onItemClick(kwatchMovie)
            },
//        elevation = 0.dp,
        shape = RoundedCornerShape(10.dp),
        colors = CardDefaults.cardColors(
            containerColor = Color.Transparent
        )
    ) {
        Column(
            modifier= Modifier
                .fillMaxSize(),
        verticalArrangement = Arrangement.Top
        ){
            val imageUrl = Constant.IMAGE_PATH+kwatchMovie.backdrop_path

            CoilImage(
                imageModel = imageUrl,
                shimmerParams = ShimmerParams(
                    baseColor = PrimarySoft,
                    highlightColor = PrimaryDark,
                    durationMillis = 500,
                    dropOff = 0.65F,
                    tilt = 20F
                ),
                failure = {
                    Box(
                        contentAlignment = Alignment.Center,
                        modifier = Modifier
                            .fillMaxSize()
                            .border(
                                width = 1.dp,
                                color = Color.DarkGray,
                                shape = RoundedCornerShape(8.dp)
                            )
                    ) {
                        Image(
                            painter = painterResource(id = R.drawable.video_file),
                            contentDescription = "no image",
                            modifier = Modifier
                                .fillMaxSize()
                        )
                    }
                },
                previewPlaceholder = R.drawable.home,
                contentScale = ContentScale.Crop,
                circularReveal = CircularReveal(duration = 1000),
                modifier = Modifier
//                    .clip(RoundedCornerShape(8.dp))
                    .weight(1f),
                contentDescription = "Movie item"
            )

            AnimatedVisibility(visible = true) {
                Text(
                    text = kwatchMovie.title,
                    style = MaterialTheme.typography.bodyMedium.copy(fontWeight = FontWeight.Bold),
                    overflow = TextOverflow.Ellipsis,
                    maxLines = 1,
                    modifier= Modifier
                        .fillMaxWidth()
                        .padding(bottom = 8.dp, end = 8.dp, start = 8.dp, top = 4.dp),
                    textAlign = TextAlign.Start
                )
            }
        }
    }
}



@Composable
fun MovieListHeader(
    title: String
) {
    Box(
        modifier = Modifier
            .padding(top = 10.dp, bottom = 4.dp)
            .fillMaxWidth()
    ){
        HeaderText(
            text = title,
            modifier = Modifier
                .align(Alignment.CenterStart)
        )

        Text(
            text = "See all",
            modifier = Modifier
                .padding(end = 10.dp)
                .clip(CircleShape)
                .clickable(
                    onClick = {}
                )
                .padding(10.dp)
                .align(Alignment.CenterEnd)

        )
    }
}




@Composable
fun HeaderText(
    text:String,
    modifier: Modifier = Modifier
) {
    Text(
        text=text,
        style = MaterialTheme.typography.displayMedium.copy(fontWeight = FontWeight.Medium),
        modifier = modifier.padding(start = 16.dp, bottom = 8.dp)
    )
}