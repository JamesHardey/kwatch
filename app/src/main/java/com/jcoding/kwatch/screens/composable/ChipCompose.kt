package com.jcoding.kwatch.screens.composable

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Text
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.jcoding.kwatch.data.dto.Genre
import com.jcoding.kwatch.screens.home.viewmodel.HomeViewModel

@Composable
fun ChipGroupCompose(
    genres: List<Genre>,
    selectedGenre: Genre,
    onSelected: (Genre) -> Unit
) {

//    val genres = viewModel.movieGenres
//    val selectedGenre = viewModel.selectedGenre.value

    LazyRow(
        modifier = Modifier
            .fillMaxWidth(),
        contentPadding = PaddingValues(horizontal=16.dp, vertical=8.dp)
    ) {

        items(genres){it ->
            Chip(
                genre = it,
                selected = selectedGenre,
                onSelected = {onSelected(it)}
            )
        }
    }

}



@Composable
fun Chip(
    genre: Genre,
    selected: Genre,
    onSelected: (Genre) -> Unit
) {

    val isSelected = selected == genre

    val background = if (isSelected) Color.Blue else Color.LightGray
    val contentColor = if (isSelected) Color.White else Color.Black

    Box(
        modifier = Modifier
            .padding(end = 10.dp)
            .height(30.dp)
            .clip(RoundedCornerShape(10.dp))
            .background(background)
            .clickable(
                onClick = {
                    onSelected(genre)
                }
            ),
        contentAlignment = Alignment.Center

    ) {
        Row(
            modifier = Modifier.padding(horizontal = 15.dp),
            verticalAlignment = Alignment.CenterVertically,
//            horizontalArrangement = Arrangement.spacedBy(4.dp)
        ) {

            /*AnimatedVisibility(visible = isSelected) {
                Icon(
                    imageVector = Icons.Filled.Check,
                    contentDescription = "check",
                    tint = Color.White
                )
            }*/

            Text(text = genre.name, color = contentColor, fontSize = 14.sp)

        }
    }

}
