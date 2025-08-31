package com.jcoding.kwatch.domain.repository

import androidx.paging.PagingData
import com.jcoding.kwatch.data.dto.CastResponse
import com.jcoding.kwatch.data.dto.KwatchMovie
import com.jcoding.kwatch.data.dto.MovieDetailDto
import com.jcoding.kwatch.data.dto.MovieResponse
import com.jcoding.kwatch.data.dto.PersonDetailDto
import kotlinx.coroutines.flow.Flow

interface MovieAppRepository {

    suspend fun getTrendingMovies(): Flow<PagingData<KwatchMovie>>

    suspend fun getUpcomingMovies(): Flow<PagingData<KwatchMovie>>

    suspend fun getPopularMovies(): Flow<PagingData<KwatchMovie>>

    suspend fun getLatestMovies(): MovieDetailDto

    suspend fun getRecommendedMovies(movieId: String): Flow<PagingData<KwatchMovie>>

    suspend fun getSimilarMovies(movieId: Int): Flow<PagingData<KwatchMovie>>

    suspend fun getMovieCast(movieId: Int): CastResponse

    suspend fun getPersonDetails(personId: Int): PersonDetailDto

    suspend fun getMovieDetails(id: String): MovieDetailDto

    suspend fun getSearchedMovies(query: String): Flow<PagingData<KwatchMovie>>
}