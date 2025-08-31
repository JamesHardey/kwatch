package com.jcoding.kwatch.domain.use_case.user

import com.jcoding.kwatch.core.util.Resource
import com.jcoding.kwatch.domain.datastore.DomainUser
import com.jcoding.kwatch.domain.repository.FirebaseRepository
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.first
import kotlinx.coroutines.flow.flatMapLatest

class UpdateUserUseCase(
    private val firebaseRepository: FirebaseRepository,
) {
    suspend operator fun invoke(user: DomainUser): Flow<Resource<Unit>> {
        return firebaseRepository.getUserId().flatMapLatest { userId ->
            firebaseRepository.updateUser(userId, user)
        }
    }
}