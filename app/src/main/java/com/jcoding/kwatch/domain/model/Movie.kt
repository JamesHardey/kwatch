package com.jcoding.kwatch.domain.model

import androidx.compose.ui.graphics.painter.Painter
import com.jcoding.kwatch.data.dto.Genre

data class Movie(
    val title: String,
    val image: Painter,
    val rating: Float,
    val size: Float,
    val downloadUrl: String,
    val genre: List<Genre>
)
