package com.jcoding.kwatch.data.repository

import com.jcoding.kwatch.data.datastore.UserPreferencesDataSource
import com.jcoding.kwatch.domain.datastore.DomainUser
import com.jcoding.kwatch.domain.repository.UserRepository
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.firstOrNull
import kotlinx.coroutines.flow.flow

class UserRepositoryImpl(
    private val userPreference: UserPreferencesDataSource
) : UserRepository {

    override fun getUser(): Flow<DomainUser?> = flow {
        val username = userPreference.getString(USER_NAME).firstOrNull()
        val email = userPreference.getString(EMAIL).firstOrNull()
        val profileImageUrl = userPreference.getString(IMAGE_URL).firstOrNull()
        val phoneNumber = userPreference.getString(PHONE).firstOrNull()
        if (username.isNullOrEmpty() && email.isNullOrEmpty()) {
            emit(null)
        } else {
            emit(
                DomainUser(
                    userName = username?:"",
                    email = email?:"",
                    profileImageUrl = profileImageUrl,
                    phoneNumber = phoneNumber
                )
            )
        }
    }

    override suspend fun saveUser(user: DomainUser) {
        userPreference.apply {
            saveString(USER_NAME, user.userName)
            saveString(EMAIL, user.email)
            user.profileImageUrl?.let { saveString(IMAGE_URL, it) }
            user.phoneNumber?.let { saveString(PHONE, it) }
        }
    }

    override suspend fun clear() {
        userPreference.apply {
            saveString(USER_NAME, "")
            saveString(EMAIL, "")
            saveString(IMAGE_URL, "")
            saveString(PHONE, "")
        }
    }

    companion object {
        private const val USER_NAME = "user_name"
        private const val EMAIL = "email"
        private const val IMAGE_URL = "image_url"
        private const val PHONE = "phone"
    }
}