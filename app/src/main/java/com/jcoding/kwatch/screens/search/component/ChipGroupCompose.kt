package com.jcoding.kwatch.screens.search.component

import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.jcoding.kwatch.data.dto.Genre
import com.jcoding.kwatch.screens.composable.Chip
import com.jcoding.kwatch.screens.home.viewmodel.HomeViewModel
import com.jcoding.kwatch.screens.search.viewmodel.SearchViewModel

@Composable
fun ChipGroupCompose(
    genres: List<Genre>,
    selectedGenre: Genre,
    onChipClicked: (Genre) -> Unit
    ) {


    LazyRow(
        modifier = Modifier
            .fillMaxWidth(),
        contentPadding = PaddingValues(horizontal=16.dp, vertical=8.dp)
    ) {

        items(genres){it ->
            Chip(
                genre = it,
                selected = selectedGenre,
                onSelected = {
                    onChipClicked(it)
                }
            )
        }
    }

}