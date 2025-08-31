package com.jcoding.kwatch.domain.repository

import com.google.android.gms.auth.api.identity.SignInCredential
import com.google.android.gms.tasks.Task
import com.google.firebase.auth.AuthResult
import com.jcoding.kwatch.core.util.Resource
import com.jcoding.kwatch.data.dto.KwatchMovie
import com.jcoding.kwatch.data.dto.OneTapSignInResponse
import com.jcoding.kwatch.data.dto.UserDto
import com.jcoding.kwatch.domain.datastore.DomainUser
import com.jcoding.kwatch.domain.model.FirebaseSignInResponse
import kotlinx.coroutines.flow.Flow

interface FirebaseRepository {

    fun getUserId(): Flow<String>

    fun signUpWithEmailAndPassword(email: String, password: String): Flow<Resource<AuthResult>>

    fun signInWithEmailAndPassword(email: String, password: String): Flow<Resource<AuthResult>>

    fun isCurrentUseExist(): Flow<Boolean>

    fun getCurrentUserEmail(): Flow<String>

    fun getCurrentUser(): Flow<DomainUser?>

    fun signOut()

    fun updateUser(userId: String, user: DomainUser): Flow<Resource<Unit>>

    fun addMovieFavorite(movieId: Int): Flow<Resource<Task<Void>>>

    fun removeMovieFavorite(movieId: Int): Flow<Resource<Task<Void>>>

    fun addUser(user: DomainUser, auth: AuthResult): Flow<Resource<Task<Void>>>

    fun addProfileImage(): Flow<Resource<Task<Void>>>

//    fun updateUser(movieId: Int): Flow<Resource<Task<Void>>>

    fun deleteMovieFavorite(movieId: Int): Flow<Resource<Task<Void>>>

    fun getMovieFavorites(): Flow<Resource<List<Int>>>

//    suspend fun onTapSignIn(): OneTapSignInResponse

    suspend fun signInWithGoogle(credential: SignInCredential): FirebaseSignInResponse
}