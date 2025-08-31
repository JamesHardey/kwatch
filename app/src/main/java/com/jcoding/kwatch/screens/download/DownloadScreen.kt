package com.jcoding.kwatch.screens.download

import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material.icons.filled.Favorite
import androidx.compose.material3.*

import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import androidx.navigation.NavController
import com.jcoding.kwatch.R
import com.jcoding.kwatch.domain.model.Movie
import com.jcoding.kwatch.ui.theme.PrimarySoft
import com.jcoding.kwatch.ui.theme.Soft
import com.jcoding.kwatch.ui.theme.TextColorWhite

@Composable
fun DownloadScreen(
    navController: NavController,
    paddingValues: PaddingValues
) {

    val downloads = listOf<Movie>()

    Column(
        modifier = Modifier
            .background(Soft)
            .fillMaxSize()
            .padding(paddingValues = paddingValues)
    ) {
        TopBarHeader(onBackClicked = {
            navController.navigateUp()
        })
        LazyColumn(
            contentPadding = PaddingValues(16.dp),
            verticalArrangement = Arrangement.spacedBy(8.dp)
        ){
            items(downloads){
                MovieCard(movie = it, onClick = { /*TODO*/ })
            }
        }
    }
}




@Composable
fun TopBarHeader(
    title: String = "Download",
    onBackClicked: ()-> Unit
) {

    Row(
        modifier = Modifier
            .padding( vertical = 8.dp)
            .fillMaxWidth(),
        verticalAlignment = Alignment.CenterVertically,
        horizontalArrangement = Arrangement.SpaceBetween
    ){
        Icon(
            Icons.AutoMirrored.Default.ArrowBack,
            contentDescription = null,
            modifier = Modifier
                .clickable {
                    onBackClicked()
                }
                .background(PrimarySoft, shape = RoundedCornerShape(7.dp))
                .padding(6.dp),
            tint = TextColorWhite
        )

        Text(
            text = title,
            style = MaterialTheme.typography.titleMedium.copy(fontWeight = FontWeight.Bold),
            color = Color.White
        )

        Text(
            text = "    ",
            modifier = Modifier
                .background(Color.Transparent)
                .padding(4.dp)
        )
    }
}


@Composable
fun MovieCard(
    movie: Movie,
    downloadContent: String = "",
    onClick: () -> Unit,
    isDownload: Boolean = false
) {
    Card(
        modifier = Modifier
            .fillMaxWidth()
            .padding(4.dp),
        shape = RoundedCornerShape(10.dp),
//        elevation = 8.dp
    ){
        Row{
            Image(
                painter = movie.image,
                contentDescription = "",
                modifier = Modifier
                    .width(130.dp)
                    .height(130.dp)
            )

            Column(
                modifier = Modifier
                    .weight(1f),
                verticalArrangement = Arrangement.SpaceBetween
            ){
                Text(text = movie.genre.first().name)
                Text(
                    text = movie.title,
                    overflow = TextOverflow.Ellipsis,
                    maxLines = 2
                )

                if(isDownload){
                    Row(){
                        IconButton(onClick = { /*TODO*/ }) {
                            Icon(painter = painterResource(id = R.drawable.downl), contentDescription = null)
                        }
                        Text(
                            text = downloadContent,
                            style = MaterialTheme.typography.titleMedium
                        )
                    }
                }
                else{
                    Row{
                        Row(
                            modifier = Modifier
                                .weight(1f),
                            horizontalArrangement = Arrangement.spacedBy(4.dp)
                        ){
                            Text(text = "Movie")
                            Text(text=movie.rating.toString())
                        }
                        Icon(Icons.Default.Favorite, contentDescription = null)
                    }
                }
            }
        }
    }
}