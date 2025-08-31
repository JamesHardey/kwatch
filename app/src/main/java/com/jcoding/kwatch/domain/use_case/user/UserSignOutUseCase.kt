package com.jcoding.kwatch.domain.use_case.user

import com.jcoding.kwatch.domain.repository.FirebaseRepository

class UserSignOutUseCase(
    private val firebaseRepository: FirebaseRepository,
) {
    operator fun invoke() = firebaseRepository.signOut()
}