package com.jcoding.kwatch.domain.use_case

import android.util.Log
import androidx.paging.PagingData
import com.jcoding.kwatch.data.dto.KwatchMovie
import com.jcoding.kwatch.domain.repository.MovieAppRepository
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.flow
import javax.inject.Inject

class GetSimilarMoviesUseCase@Inject constructor(
    private val repository: MovieAppRepository
) {
    suspend operator fun invoke(movieId: Int): Flow<PagingData<KwatchMovie>> =
            repository.getSimilarMovies(movieId)

}