package com.jcoding.kwatch.domain.use_case

import androidx.paging.PagingData
import com.jcoding.kwatch.core.util.Resource
import com.jcoding.kwatch.data.dto.KwatchMovie
import com.jcoding.kwatch.domain.repository.MovieAppRepository
import kotlinx.coroutines.cancel
import kotlinx.coroutines.channels.awaitClose
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.callbackFlow
import retrofit2.HttpException
import java.io.IOException
import javax.inject.Inject

class GetRecommendedMoviesUseCase @Inject constructor(
    private val repository: MovieAppRepository
) {

    operator fun invoke(movieId: Int):  Flow<PagingData<KwatchMovie>> = callbackFlow {
//        repository.getRecommendedMovies(movieId)
////        repository.getUpcomingMovies()
//        awaitClose { this.cancel() }
    }

}