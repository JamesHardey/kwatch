package com.jcoding.kwatch.domain.use_case

import com.jcoding.kwatch.core.util.Resource
import com.jcoding.kwatch.data.dto.Genre
import com.jcoding.kwatch.domain.repository.GenreRepository
import kotlinx.coroutines.cancel
import kotlinx.coroutines.channels.awaitClose
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.callbackFlow
import retrofit2.HttpException
import java.io.IOException
import javax.inject.Inject

class GetMoviesGenresUseCase@Inject constructor(
    private val genreRepository: GenreRepository
) {

    operator fun invoke(): Flow<Resource<List<Genre>>> = callbackFlow {
        try{
            this.trySend(Resource.Loading())
            val genres = genreRepository.getGenres().genres
            this.trySend(Resource.Success(genres))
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