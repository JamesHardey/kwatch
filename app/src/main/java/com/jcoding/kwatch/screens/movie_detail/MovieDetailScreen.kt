package com.jcoding.kwatch.screens.movie_detail

import android.annotation.SuppressLint
import androidx.compose.animation.core.RepeatMode
import androidx.compose.animation.core.animateFloat
import androidx.compose.animation.core.infiniteRepeatable
import androidx.compose.animation.core.rememberInfiniteTransition
import androidx.compose.animation.core.tween
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.interaction.MutableInteractionSource
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.offset
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.layout.wrapContentSize
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.LocalContentAlpha
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.KeyboardArrowLeft
import androidx.compose.material.icons.filled.DateRange
import androidx.compose.material.icons.filled.Favorite
import androidx.compose.material.icons.filled.Info
import androidx.compose.material.icons.filled.Menu
import androidx.compose.material.icons.filled.PlayArrow
import androidx.compose.material.icons.filled.Star
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Card
import androidx.compose.material3.CardElevation
import androidx.compose.material.CircularProgressIndicator
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.LocalContentColor
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.alpha
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.scale
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.geometry.Rect
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.LocalDensity
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.vectorResource
import androidx.compose.ui.text.TextLayoutResult
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.IntSize
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.hilt.navigation.compose.hiltViewModel
import androidx.paging.compose.LazyPagingItems
import androidx.paging.compose.collectAsLazyPagingItems
import com.jcoding.kwatch.R
import com.jcoding.kwatch.core.util.Constant
import com.jcoding.kwatch.data.dto.KwatchMovie
import com.jcoding.kwatch.navigation.Screens
import com.jcoding.kwatch.screens.home.component.HeaderText
import com.jcoding.kwatch.screens.home.component.ProfileImage
import com.jcoding.kwatch.screens.home.component.ScrollableMovieList
import com.jcoding.kwatch.ui.theme.PrimaryDark
import com.jcoding.kwatch.ui.theme.Soft
import com.skydoves.landscapist.CircularReveal
import com.skydoves.landscapist.ShimmerParams
import com.skydoves.landscapist.coil.CoilImage

@Composable
fun MovieDetailScreen(
    viewModel: MovieDetailViewModel = hiltViewModel(),
    paddingValues: PaddingValues,
    onNavigateUp: () -> Unit,
    onNavigateTo: (String) -> Unit,
) {

    val state by viewModel.movieDetailState.collectAsState()
    val similarMovies = viewModel.similarMovies.collectAsLazyPagingItems()

    when(state){
        is MovieDetailState.Loading -> LoadingScreen()
        is MovieDetailState.Error -> {
            val message: String  = (state as MovieDetailState.Error).error
            ErrorScreen(message = message, onRetry = viewModel::onRetry)
        }
        is MovieDetailState.Success -> {
            val data = (state as MovieDetailState.Success)
            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(paddingValues)
                    .verticalScroll(rememberScrollState())
            ) {
                MovieWallpaper(
                    imagePath = data.movieDetails.backdropPath,
                    genre = data.movieDetails.genre,
                    releaseYear = data.movieDetails.releaseYear,
                    duration = data.movieDetails.duration.toString(),
                    rating = data.movieDetails.rating.toString(),
                    backDropImagePath = data.movieDetails.backdropPath,
                    posterImagePath = data.movieDetails.posterPath,
                    title = data.movieDetails.title,
                    onNavigateUp = onNavigateUp
                )
                MovieDetail(expandedText = data.movieDetails.description)
                CastSection(casts = data.cast, onNavigateToPerson = onNavigateTo)
                CrewSection(crew = data.crew, onNavigateToPerson = onNavigateTo)
                SimilarMoviesSection(
                    similarMovies = similarMovies,
                    onNavigateToMovie = onNavigateTo
                )
//                DownloadSection()
            }
        }
        }
}


@Composable
fun MovieDetailsScreenScrollable() {

}


@Composable
fun LoadingScreen() {
    Box(
        modifier = Modifier.fillMaxSize(),
        contentAlignment = Alignment.Center
    ) {
        val infiniteTransition = rememberInfiniteTransition()
        val scale by infiniteTransition.animateFloat(
            initialValue = 0.6f,
            targetValue = 1.0f,
            animationSpec = infiniteRepeatable(
                animation = tween(1000),
                repeatMode = RepeatMode.Reverse
            ), label = ""
        )

        CircularProgressIndicator(
            modifier = Modifier.scale(scale),
            color = MaterialTheme.colorScheme.primary
        )
    }
}

@Composable
fun ErrorScreen(
    message: String,
    onRetry: () -> Unit
) {
    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center
    ) {
        Text(
            text = "An Error Occurred",
            style = MaterialTheme.typography.bodySmall,
            color = MaterialTheme.colorScheme.error
        )
        Spacer(modifier = Modifier.height(8.dp))
        Text(
            text = message,
            style = MaterialTheme.typography.bodyLarge,
            textAlign = TextAlign.Center,
            color = MaterialTheme.colorScheme.onSurface
        )
        Spacer(modifier = Modifier.height(16.dp))
        Button(
            onClick = onRetry,
            colors = ButtonDefaults.buttonColors(containerColor = MaterialTheme.colorScheme.primary)
        ) {
            Text("Retry")
        }
    }
}


@Composable
fun MovieWallpaper(
    genre: String,
    duration: String,
    releaseYear: String,
    rating: String,
    imagePath: String,
    backDropImagePath: String,
    posterImagePath: String,
    title: String,
    onNavigateUp: () -> Unit,
) {

    val movieTitle = if(title.length > 32){
        title.substring(0,30).plus("...").toString()
    } else title


    Box{

        val imageUrl = Constant.IMAGE_PATH+imagePath

        val posterImageUrl = "${Constant.IMAGE_PATH}$posterImagePath"
        val backDropImageUrl = "${Constant.IMAGE_PATH}$backDropImagePath"

        CoilImage(
            imageModel = backDropImageUrl,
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
                    modifier = Modifier
                        .fillMaxSize()
                        .border(
                            width = 1.dp,
                            color = Color.LightGray,
                            shape = RoundedCornerShape(8.dp)
                        )
                ) {
                    Image(
                        painter = painterResource(id = R.drawable.filter),
                        contentDescription = "no image"
                    )
                }
            },
            previewPlaceholder = R.drawable.home,
            contentScale = ContentScale.Crop,
            circularReveal = CircularReveal(duration = 1000),
            modifier = Modifier
                .fillMaxWidth()
                .height(400.dp),
            contentDescription = movieTitle
        )

        Box(
            modifier = Modifier
                .fillMaxWidth()
                .height(400.dp)
                .background(
                    brush = Brush.verticalGradient(
                        listOf(
//                            Color.Transparent,
                            Color(0XFF180E36).copy(alpha = 0.3F),
                            Color(0XFF180E36).copy(alpha = 0.4F),
                            Color(0XFF180E36).copy(alpha = 0.5F),
                            Color(0XFF180E36).copy(alpha = 0.6F),
                            Color(0XFF180E36).copy(alpha = 0.7F),
                            Color(0XFF180E36).copy(alpha = 0.8F),
                            Color(0XFF180E36).copy(alpha = 0.9F),
                        ),
                        startY = 0.1F
                    )
                )

        )

        Card(
            modifier= Modifier
                .align(Alignment.Center)
                .clip(RoundedCornerShape(15.dp)),
        ){
            CoilImage(
                imageModel = posterImageUrl,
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
                        modifier = Modifier
                            .fillMaxSize()
                            .border(
                                width = 1.dp,
                                color = Color.LightGray,
                                shape = RoundedCornerShape(8.dp)
                            )
                    ) {
                        Image(
                            painter = painterResource(id = R.drawable.filter),
                            contentDescription = "no image"
                        )
                    }
                },
                previewPlaceholder = R.drawable.home,
                contentScale = ContentScale.Crop,
                circularReveal = CircularReveal(duration = 1000),
                modifier = Modifier
                    .width(180.dp)
                    .height(250.dp),
                contentDescription = "Movie item"
            )
        }

        Row(
            modifier = Modifier
                .fillMaxWidth()
                .align(Alignment.TopCenter)
//                .background(MaterialTheme.colorScheme.background.copy(alpha = 0.5f))
                .padding(horizontal = 10.dp, vertical = 10.dp),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically
        ) {
            IconButton(
                onClick = onNavigateUp,
            ) {
                Icon(
                    Icons.AutoMirrored.Default.KeyboardArrowLeft,
                    contentDescription = null,
                    modifier = Modifier
                        .background(Color.DarkGray, shape = RoundedCornerShape(7.dp))
                        .padding(4.dp)
                )
            }

//            val movieTitle = (title.length > 19) ?title.substring(15).plus("...") : title



            Text(
                text=movieTitle,
                Modifier.padding(start=10.dp,end=10.dp),
                maxLines = 1,
                overflow = TextOverflow.Ellipsis,
                style = MaterialTheme.typography.titleMedium.copy(fontWeight = FontWeight.Bold)
            )

            IconButton(
                onClick = { /*TODO*/ },
                modifier = Modifier
                    .wrapContentSize(Alignment.CenterEnd)
                    .clip(CircleShape)
            ) {
                Icon(
                    Icons.Filled.Favorite,
                    contentDescription = null,
                    tint = Color.Red
                )
            }
        }
        
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .align(Alignment.BottomCenter),
            horizontalArrangement = Arrangement.Center
        ){
            MovieContentDetails(
                releaseYear = releaseYear,
                duration = duration,
                genre = genre,
                rating = rating
            )
        }

    }
}

@Composable
fun MovieContentDetails(
    releaseYear: String,
    duration: String,
    genre: String,
    rating: String
) {

    Column(
        horizontalAlignment = Alignment.CenterHorizontally,
    ){
        Row(
            horizontalArrangement = Arrangement.Center,
            verticalAlignment = Alignment.CenterVertically
        ){
            Icon(Icons.Default.DateRange, contentDescription = releaseYear)
            Spacer(modifier = Modifier.width(4.dp))
            Text(text = releaseYear)
            Spacer(modifier = Modifier.width(4.dp))
            Stick()
            Spacer(modifier = Modifier.width(4.dp))
            Icon(Icons.Default.Info, contentDescription = duration)
            Spacer(modifier = Modifier.width(4.dp))
            Text(text = "${duration}mins")
            Spacer(modifier = Modifier.width(4.dp))
            Stick()
            Spacer(modifier = Modifier.width(4.dp))
            Icon(Icons.Filled.Menu, contentDescription = genre)
            Spacer(modifier = Modifier.width(4.dp))
            Text(text = genre)
        }
        Spacer(Modifier.height(4.dp))
        Row(
            verticalAlignment = Alignment.CenterVertically,
        ){
            Icon(Icons.Filled.Star, contentDescription = rating)
            Spacer(modifier = Modifier.width(4.dp))
            Text(text = rating)
        }
    }
}

@Composable
fun Stick() {
    Box(modifier = Modifier
        .width(2.dp)
        .height(12.dp)
        .background(LocalContentColor.current.copy(alpha = LocalContentAlpha.current))
    )
}


@Composable
fun CastSection(
    casts: List<CastMember>,
    onNavigateToPerson: (String) -> Unit,
    ) {
    Column(modifier = Modifier.padding(vertical = 16.dp)) {
        HeaderText(text = "Cast")
        Spacer(modifier = Modifier.height(10.dp))
        LazyRow(
            horizontalArrangement = Arrangement.spacedBy(8.dp),
            contentPadding = PaddingValues(horizontal = 16.dp)
        ) {
            items(casts) { cast ->
                CastProfile(cast){
                    onNavigateToPerson(it)
                }
            }
        }
    }
}

@Composable
fun CrewSection(
    crew: List<CrewMember>,
    onNavigateToPerson: (String) -> Unit
) {
    Column(modifier = Modifier.padding(vertical = 16.dp)) {
        HeaderText(text = "Crew")
        Spacer(modifier = Modifier.height(10.dp))
        LazyRow(
            horizontalArrangement = Arrangement.spacedBy(8.dp),
            contentPadding = PaddingValues(horizontal = 16.dp)
        ) {
            items(crew) { crewMember ->
                CrewProfile(crewMember){
                    onNavigateToPerson(it)
                }
            }
        }
    }
}


@Composable
fun CastProfile(
    cast: CastMember,
    onNavigateToPerson: (String) -> Unit,
) {
    Column(
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        ProfileImage(
            imageSource = "${Constant.IMAGE_PATH}${cast.profilePath}" ?: "",
            modifier = Modifier.size(80.dp)
        ) {
            onNavigateToPerson((Screens.PersonDetails.route+ "/${cast.id}"))
        }
        Spacer(modifier = Modifier.padding(bottom = 4.dp))
        Text(
            text = cast.name,
            style = MaterialTheme.typography.displayMedium.copy(fontSize = 16.sp),
            maxLines = 2,
            overflow = TextOverflow.Ellipsis
        )
        Text(
            text = cast.character.take(13).let { if (it.length == 13) "$it..." else it },
            style = MaterialTheme.typography.bodyMedium,
            maxLines = 1,
            overflow = TextOverflow.Ellipsis
        )
    }
}

@Composable
fun CrewProfile(
    crew: CrewMember,
    onNavigateToPerson: (String) -> Unit
) {
    Column(horizontalAlignment = Alignment.CenterHorizontally) {
        ProfileImage(
            imageSource = "${Constant.IMAGE_PATH}${crew.profilePath}" ?: "",
            modifier = Modifier.size(80.dp)
        ) {
            onNavigateToPerson((Screens.PersonDetails.route+ "/${crew.id}"))
        }
        Spacer(modifier = Modifier.padding(bottom = 4.dp))
        Text(
            text = crew.name,
            style = MaterialTheme.typography.displayMedium.copy(fontSize = 16.sp),
            maxLines = 2,
            overflow = TextOverflow.Ellipsis
        )
        Text(
            text = crew.job.take(13).let { if (it.length == 13) "$it..." else it },
            style = MaterialTheme.typography.bodyMedium,
            maxLines = 1,
            overflow = TextOverflow.Ellipsis
        )
    }
}

@Composable
fun SimilarMoviesSection(
    similarMovies: LazyPagingItems<KwatchMovie>,
    onNavigateToMovie: (String) -> Unit,
    ) {
    Column(modifier = Modifier.padding(vertical = 16.dp)) {
        HeaderText(text = "Similar Movies")
//        LazyRow(
//            horizontalArrangement = Arrangement.spacedBy(8.dp),
//            contentPadding = PaddingValues(horizontal = 16.dp)
//        ) {
//            items(similarMovies) { movie ->
//                movie?.let { SimilarMovieItem(it) }
//            }
//        }
        ScrollableMovieList(
            movies = similarMovies,
            onNavigateToMovie = onNavigateToMovie
        )
    }
}

@Composable
fun SimilarMovieItem(movie: KwatchMovie) {
    Column(
        horizontalAlignment = Alignment.CenterHorizontally,
        modifier = Modifier.width(120.dp)
    ) {
        CoilImage(
            imageModel = "${Constant.IMAGE_PATH}${movie.poster_path}",
            contentDescription = movie.title,
            modifier = Modifier
                .height(180.dp)
                .fillMaxWidth()
                .clip(RoundedCornerShape(8.dp)),
            contentScale = ContentScale.Crop
        )
        Spacer(modifier = Modifier.height(4.dp))
        Text(
            text = movie.title,
            style = MaterialTheme.typography.bodyMedium.copy(fontSize = 14.sp),
            maxLines = 2,
            overflow = TextOverflow.Ellipsis
        )
        Text(
            text = "${movie.release_date.take(4)} • ${movie.vote_average}",
            style = MaterialTheme.typography.labelSmall,
            maxLines = 1,
            overflow = TextOverflow.Ellipsis
        )
    }
}



@Composable
fun MovieDetail(
    expandedText: String
) {
    Column(
        modifier=Modifier
            .padding(horizontal = 16.dp, vertical=10.dp)
    ) {
        Text(
            text="Story Line",
            style = MaterialTheme.typography.displaySmall.copy(fontWeight = FontWeight.Bold)
        )

        ExpandedText(text = expandedText)
    }
}


@Composable
fun DownloadSection() {
    Row(
        modifier = Modifier.fillMaxWidth(),
        verticalAlignment = Alignment.CenterVertically,
        horizontalArrangement = Arrangement.Center
    ){
        PlayButton()
        Icon(
            imageVector = ImageVector.vectorResource(id = R.drawable.downl),
            contentDescription = null,
            modifier = Modifier
                .padding(8.dp)
                .clip(CircleShape)
                .background(Color.DarkGray)
                .padding(8.dp)
        )
        Icon(
            imageVector = ImageVector.vectorResource(id = R.drawable.launch),
            contentDescription = null,
            modifier = Modifier
                .padding(8.dp)
                .clip(CircleShape)
                .background(Color.DarkGray)
                .padding(8.dp)
        )
    }
}


@Composable
fun PlayButton() {
    Row(
        modifier = Modifier
            .padding(8.dp)
            .clip(CircleShape)
            .background(Color.Cyan)
            .padding(vertical = 8.dp, horizontal = 16.dp),
        horizontalArrangement = Arrangement.spacedBy(10.dp),
        verticalAlignment = Alignment.CenterVertically
    ){
        Icon(Icons.Default.PlayArrow, contentDescription = null)
        Text(text="Play", style = MaterialTheme.typography.titleMedium)
    }
}


@SuppressLint("UnrememberedMutableInteractionSource")
@Composable
fun ExpandedText(
    text: String,
    modifier: Modifier = Modifier,
    minimizedMaxLines: Int = 2
) {
    var cutText by remember(text){ mutableStateOf<String?>(null) }
    var expanded by remember { mutableStateOf(false) }
    val textLayoutResultState = remember { mutableStateOf<TextLayoutResult?>(null) }
    val seeMoreSizeState = remember {
        mutableStateOf<IntSize?>(null)
    }
    val seeMoreOffsetState = remember {
        mutableStateOf<Offset?>(null)
    }

    val textLayoutResult = textLayoutResultState.value
    val seeMoreSize = seeMoreSizeState.value
    val seeMoreOffset = seeMoreOffsetState.value


    LaunchedEffect(text, expanded, textLayoutResult, seeMoreSize){
        val lastLineIndex = minimizedMaxLines -1
        if(!expanded && textLayoutResult != null && seeMoreSize != null &&
            lastLineIndex + 1 == textLayoutResult.lineCount &&
                textLayoutResult.isLineEllipsized(lastLineIndex)
        ){
            var lastCharIndex = textLayoutResult.getLineEnd(lastLineIndex, visibleEnd = true) + 1
            var charRect: Rect

            do {
                lastCharIndex -= 1
                charRect = textLayoutResult.getCursorRect(lastCharIndex)
            } while(
                charRect.left > textLayoutResult.size.width - seeMoreSize.width
            )
            seeMoreOffsetState.value = Offset(charRect.left,
                charRect.bottom - seeMoreSize.height)
            cutText = text.substring(startIndex = 0, endIndex = lastCharIndex)
        }
    }

    Box(modifier){
        Text(
            text= cutText ?: text,
            modifier = Modifier
                .clickable(
                    interactionSource = MutableInteractionSource(),
                    indication = null
                ){
                    if(expanded){
                        expanded = false
                    }
                },
            style = MaterialTheme.typography.bodyLarge.copy(fontSize = 16.sp),
//            fontSize = 20.sp,
//            lineHeight = 17.sp,
            maxLines = if(expanded) Int.MAX_VALUE else minimizedMaxLines,
            overflow = TextOverflow.Ellipsis,
            onTextLayout = { textLayoutResultState.value = it }
        )

        if(!expanded){
            val density = LocalDensity.current
            Text(
                color = Color(0x2DFF978C).copy(alpha = 0.78F),
                text = "...See More",
                fontWeight = FontWeight.Bold,
                fontSize = 16.sp,
                onTextLayout = { seeMoreSizeState.value = it.size },
                modifier = Modifier
                    .then(
                        if (seeMoreOffset != null)
                            Modifier.offset(
                                x = with(density) { seeMoreOffset.x.toDp() },
                                y = with(density) { seeMoreOffset.y.toDp() },
                            )
                        else Modifier
                    )
                    .clickable(
                        interactionSource = MutableInteractionSource(),
                        indication = null
                    ) {
                        expanded = true
                        cutText = null
                    }
                    .alpha(if (seeMoreOffset != null) 1f else 0f)
//                    .verticalScroll(
//                        enabled = true,
//                        state = rememberScrollState()
//                    )
            )
        }
    }
}
