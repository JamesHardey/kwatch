package com.jcoding.kwatch.domain.use_case

import android.util.Log
import com.jcoding.kwatch.core.util.Resource
import com.jcoding.kwatch.domain.mapper.toPerson
import com.jcoding.kwatch.domain.model.Person
import com.jcoding.kwatch.domain.repository.MovieAppRepository
import kotlinx.coroutines.cancel
import kotlinx.coroutines.channels.awaitClose
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.callbackFlow
import retrofit2.HttpException
import java.io.IOException
import javax.inject.Inject

class GetPersonDetailsUseCase @Inject constructor(
    private val repository: MovieAppRepository
) {

    operator fun invoke(id: Int): Flow<Resource<Person>> = callbackFlow {
        try {
            send(Resource.Loading())
            Log.d("GetPersonDetailsUseCase", "$id")
            val personDetails = repository.getPersonDetails(id)
            send(Resource.Success(personDetails.toPerson()))
        } catch (e: HttpException) {
            send(Resource.Error(e.localizedMessage ?: "Unexpected Error"))
        } catch (e: IOException) {
            send(Resource.Error("Couldn't reach server. Check your internet connection."))
        }
        awaitClose { cancel() }
    }
}
