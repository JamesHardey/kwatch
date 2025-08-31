package com.jcoding.kwatch.domain.use_case

import androidx.paging.PagingData
import com.jcoding.kwatch.core.util.Resource
import com.jcoding.kwatch.data.dto.KwatchMovie
import com.jcoding.kwatch.domain.repository.MovieAppRepository
import kotlinx.coroutines.cancel
import kotlinx.coroutines.channels.awaitClose
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.callbackFlow
import kotlinx.coroutines.flow.flow
import retrofit2.HttpException
import java.io.IOException
import javax.inject.Inject

class GetSearchMovieUseCase@Inject constructor(
    private val repository: MovieAppRepository
) {

    suspend operator fun invoke(query: String): Flow<PagingData<KwatchMovie>> =
            repository.getSearchedMovies(query)



}