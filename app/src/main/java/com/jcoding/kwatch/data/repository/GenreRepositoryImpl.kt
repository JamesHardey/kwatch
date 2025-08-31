package com.jcoding.kwatch.data.repository

import com.jcoding.kwatch.core.util.Constant
import com.jcoding.kwatch.data.dto.Genre
import com.jcoding.kwatch.data.dto.GenreResponse
import com.jcoding.kwatch.data.remote.ApiService
import com.jcoding.kwatch.domain.repository.GenreRepository

class GenreRepositoryImpl(
    private val apiService: ApiService
) : GenreRepository {


    override suspend fun getGenreById(id: String): Genre {
        TODO("Not yet implemented")
    }


    override suspend fun getGenres(): GenreResponse {
        return apiService.getMovieGenre(
            lang = "en-US", apiKey = Constant.KEY
        )
    }


}