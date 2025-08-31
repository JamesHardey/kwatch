package com.jcoding.kwatch.domain.use_case.user

import com.jcoding.kwatch.domain.datastore.DomainUser
import com.jcoding.kwatch.domain.repository.UserRepository
import kotlinx.coroutines.flow.Flow

class ClearUserUseCase(private val userRepository: UserRepository)  {
    suspend operator fun invoke()  {
        userRepository.clear()
    }
}