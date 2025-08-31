package com.jcoding.kwatch.domain.use_case.user

import com.jcoding.kwatch.domain.datastore.DomainUser
import com.jcoding.kwatch.domain.repository.FirebaseRepository

class GetFavoriteUseCase(
    private val firebaseRepository: FirebaseRepository,
) {

    operator fun invoke(movieId: Int) =
        firebaseRepository.addMovieFavorite(movieId)

}