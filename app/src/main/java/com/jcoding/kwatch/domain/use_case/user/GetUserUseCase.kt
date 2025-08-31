package com.jcoding.kwatch.domain.use_case.user

import com.jcoding.kwatch.domain.datastore.DomainUser
import com.jcoding.kwatch.domain.repository.UserRepository
import kotlinx.coroutines.flow.Flow

class GetUserUseCase(private val userRepository: UserRepository)  {

    operator fun invoke(): Flow<DomainUser?> {
        return userRepository.getUser()
    }
}