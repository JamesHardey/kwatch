package com.jcoding.kwatch.data.dto

data class RecommendedMovies(
    val page: Int,
    val results: List<KwatchMovie>,
    val total_pages: Int,
    val total_results: Int
)