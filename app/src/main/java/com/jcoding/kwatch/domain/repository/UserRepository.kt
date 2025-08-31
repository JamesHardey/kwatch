package com.jcoding.kwatch.domain.repository

import com.jcoding.kwatch.domain.datastore.DomainUser
import kotlinx.coroutines.flow.Flow

interface UserRepository {

    fun getUser(): Flow<DomainUser?>
    suspend fun saveUser(user: DomainUser)
    suspend fun clear()
}