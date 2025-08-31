package com.jcoding.kwatch.domain.use_case

import androidx.paging.PagingData
import androidx.paging.compose.collectAsLazyPagingItems
import com.jcoding.kwatch.core.util.Resource
import com.jcoding.kwatch.data.dto.KwatchMovie
import com.jcoding.kwatch.domain.model.Movie
import com.jcoding.kwatch.domain.repository.MovieAppRepository
import kotlinx.coroutines.cancel
import kotlinx.coroutines.channels.awaitClose
import kotlinx.coroutines.flow.*
import retrofit2.HttpException
import java.io.IOException
import javax.inject.Inject

class GetTrendingMoviesUseCase @Inject constructor(
    private val repository: MovieAppRepository
) {

    operator fun invoke(): Flow<PagingData<KwatchMovie>> {
        return flow{
            repository.getTrendingMovies()
        }
    }

}