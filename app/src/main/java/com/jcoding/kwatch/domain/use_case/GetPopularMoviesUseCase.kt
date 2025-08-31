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

class GetPopularMoviesUseCase@Inject constructor(
    private val repository: MovieAppRepository
) {

    operator fun invoke(): Flow<PagingData<KwatchMovie>> = callbackFlow {
        repository.getPopularMovies()
        awaitClose{ this.cancel()}
    }

//    operator fun invoke(): Flow<Resource<List<KwatchMovie>>> = callbackFlow {
//        try{
//            this.trySend(Resource.Loading())
//            val movies = repository.getPopularMovies().kwatchMovies
//            this.trySend(Resource.Success(movies))
//        }
//        catch (e: HttpException){
//            this.trySend(Resource.Error(e.localizedMessage?: "Unexpected Error"))
//        }
//        catch (e: IOException){
//            this.trySend(Resource.Error("Couldnt reach server"))
//        }
//        awaitClose{ this.cancel()}
//    }
}