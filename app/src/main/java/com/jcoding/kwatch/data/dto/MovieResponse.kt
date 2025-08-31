package com.jcoding.kwatch.data.dto

import com.google.gson.annotations.SerializedName
import com.jcoding.kwatch.data.dto.KwatchMovie

data class MovieResponse(
    val page: Int,
    @SerializedName("results")
    val kwatchMovies: List<KwatchMovie>,
    val total_pages: Int,
    val total_results: Int
)