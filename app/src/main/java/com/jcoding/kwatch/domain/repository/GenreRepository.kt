package com.jcoding.kwatch.domain.repository

import com.jcoding.kwatch.data.dto.Genre
import com.jcoding.kwatch.data.dto.GenreResponse

interface GenreRepository {

    suspend fun getGenreById(id: String): Genre

    suspend fun getGenres(): GenreResponse

}