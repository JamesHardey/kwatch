package com.jcoding.kwatch.data.repository

import android.util.Log
import androidx.paging.Pager
import androidx.paging.PagingConfig
import androidx.paging.PagingData
import com.jcoding.kwatch.core.util.Constant
import com.jcoding.kwatch.data.dto.CastResponse
import com.jcoding.kwatch.data.dto.KwatchMovie
import com.jcoding.kwatch.data.dto.MovieDetailDto
import com.jcoding.kwatch.data.dto.PersonDetailDto
import com.jcoding.kwatch.data.remote.ApiService
import com.jcoding.kwatch.domain.repository.MovieAppRepository
import com.jcoding.kwatch.paging.PopularMovieSource
import com.jcoding.kwatch.paging.SearchMovieSource
import com.jcoding.kwatch.paging.SimilarMovieSource
import com.jcoding.kwatch.paging.TrendingMovieSource
import com.jcoding.kwatch.paging.UpcomingMovieSource
import kotlinx.coroutines.flow.Flow
import javax.inject.Inject

class MovieAppRepositoryImpl @Inject constructor(
    private val apiService: ApiService
): MovieAppRepository
{

    override suspend fun getTrendingMovies():
            Flow<PagingData<KwatchMovie>> {
        return Pager(
            config = PagingConfig(enablePlaceholders = false, pageSize = 20),
            pagingSourceFactory = {
                TrendingMovieSource(api = apiService)
            }
        ).flow
    }

    override suspend fun getUpcomingMovies(): Flow<PagingData<KwatchMovie>> {
        return Pager(
            config = PagingConfig(enablePlaceholders = false, pageSize = 20),
            pagingSourceFactory = {
                UpcomingMovieSource(api = apiService)
            }
        ).flow
    }

    override suspend fun getPopularMovies(): Flow<PagingData<KwatchMovie>> {
        return Pager(
            config = PagingConfig(enablePlaceholders = false, pageSize = 20),
            pagingSourceFactory = {
                PopularMovieSource(api = apiService)
            }
        ).flow
    }

    override suspend fun getLatestMovies(): MovieDetailDto {
        return apiService.getLatestMovie(
            lang = "en-US", apiKey = Constant.KEY
        )
    }

    override suspend fun getRecommendedMovies(movieId: String): Flow<PagingData<KwatchMovie>> {
        return Pager(
            config = PagingConfig(enablePlaceholders = false, pageSize = 20),
            pagingSourceFactory = {
                PopularMovieSource(api = apiService)
            }
        ).flow
    }

    override suspend fun getSimilarMovies(movieId: Int): Flow<PagingData<KwatchMovie>> {
        return Pager(
            config = PagingConfig(enablePlaceholders = false, pageSize = 20),
            pagingSourceFactory = {
                Log.d("SimilarSource", "Pager: $movieId")
                SimilarMovieSource(api = apiService, movieId = movieId)
            }
        ).flow

    }

    override suspend fun getMovieCast(movieId: Int): CastResponse {
        return apiService.getMovieCast(
            movieId = movieId, lang = "en-Us", apiKey = Constant.KEY
        )
    }

    override suspend fun getPersonDetails(personId: Int): PersonDetailDto {
        Log.d("GetPersonDetailsRepo", "$personId")
        Log.d("GetPersonDetailsRepo", "$personId")
        val value =  apiService.getCastMemberDetails(
            personId = personId, lang = "en-Us", apiKey = Constant.KEY
        )
        Log.d("GetPersonDetails", "$value")
        return value
    }

    override suspend fun getMovieDetails(id: String): MovieDetailDto {
        return apiService.getMovieById(id,lang = "en-US", apiKey = Constant.KEY )
    }


    override suspend fun getSearchedMovies(query: String): Flow<PagingData<KwatchMovie>> {
        return Pager(
            config = PagingConfig(enablePlaceholders = false, pageSize = 20),
            pagingSourceFactory = {
                SearchMovieSource(api = apiService, query = query)
            }
        ).flow
    }
}