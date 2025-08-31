package com.jcoding.kwatch.domain.model

data class Downloads(
    val movie: Movie,
    val isCompleted: Boolean,
    val downloadDetails: String
)
