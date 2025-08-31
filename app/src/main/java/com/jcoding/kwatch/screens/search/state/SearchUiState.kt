package com.jcoding.kwatch.screens.search.state

import androidx.paging.PagingData
import com.jcoding.kwatch.data.dto.KwatchMovie

data class SearchUiState(
    val isLoading: Boolean = false,
    val error: String = ""
)
