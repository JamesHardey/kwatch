package com.jcoding.kwatch.domain.use_case

import com.jcoding.kwatch.core.util.Resource
import com.jcoding.kwatch.data.dto.KwatchMovie
import com.jcoding.kwatch.data.dto.MovieDetailDto
import com.jcoding.kwatch.domain.mapper.toMovie
import com.jcoding.kwatch.domain.model.KWatch
import com.jcoding.kwatch.domain.repository.MovieAppRepository
import kotlinx.coroutines.cancel
import kotlinx.coroutines.channels.awaitClose
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.callbackFlow
import retrofit2.HttpException
import java.io.IOException
import javax.inject.Inject

class GetMovieDetailUseCase @Inject constructor(
    private val repository: MovieAppRepository
) {

    operator fun invoke(id: String): Flow<Resource<KWatch>> = callbackFlow {
        try{
            this.trySend(Resource.Loading())
            val movie = repository.getMovieDetails(id)
            this.trySend(Resource.Success(movie.toMovie()))
        }
        catch (e: HttpException){
            this.trySend(Resource.Error(e.localizedMessage?: "Unexpected Error"))
        }
        catch (e: IOException){
            this.trySend(Resource.Error("Couldnt reach server"))
        }
        awaitClose{ this.cancel()}
    }
}