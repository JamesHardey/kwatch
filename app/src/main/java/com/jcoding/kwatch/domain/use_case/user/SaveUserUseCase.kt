package com.jcoding.kwatch.domain.use_case.user

import com.jcoding.kwatch.domain.datastore.DomainUser
import com.jcoding.kwatch.domain.repository.FirebaseRepository
import com.jcoding.kwatch.domain.repository.UserRepository

class SaveUserUseCase(
    private val userRepository: UserRepository,
) {

    suspend operator fun invoke(user: DomainUser){
        userRepository.saveUser(user)
    }
}