package com.jcoding.kwatch.data.repository

import com.google.android.gms.auth.api.identity.BeginSignInRequest
import com.google.android.gms.auth.api.identity.SignInClient
import com.google.android.gms.auth.api.identity.SignInCredential
import com.google.android.gms.tasks.Task
import com.google.firebase.auth.AuthCredential
import com.google.firebase.auth.AuthResult
import com.google.firebase.auth.FirebaseAuth
import com.google.firebase.auth.GoogleAuthProvider
import com.google.firebase.firestore.FieldValue
import com.google.firebase.firestore.FirebaseFirestore
import com.jcoding.kwatch.core.util.Resource
import com.jcoding.kwatch.data.dto.OneTapSignInResponse
import com.jcoding.kwatch.domain.datastore.DomainUser
import com.jcoding.kwatch.domain.model.FirebaseSignInResponse
import com.jcoding.kwatch.domain.model.Response
import com.jcoding.kwatch.domain.repository.FirebaseRepository
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.catch
import kotlinx.coroutines.flow.first
import kotlinx.coroutines.flow.flow
import kotlinx.coroutines.tasks.await
import javax.inject.Inject
import javax.inject.Named


class FirebaseRepositoryImpl @Inject constructor(
    private val firebaseAuth: FirebaseAuth,
    private val firebaseFirestore: FirebaseFirestore,
//    private var oneTapClient: SignInClient,
//    @Named("signInRequest") private var signInRequest: BeginSignInRequest,
//    @Named("signUpRequest") private var signUpRequest: BeginSignInRequest,

    ): FirebaseRepository {

    override fun getUserId(): Flow<String> {
        return flow {
            firebaseAuth.currentUser?.uid?.let {
                emit(it)
            }
        }
    }

    override fun signUpWithEmailAndPassword(
        email: String,
        password: String
    ): Flow<Resource<AuthResult>> {
        return flow {
            emit(Resource.Loading())
            emit(
                Resource.Success(
                    firebaseAuth.createUserWithEmailAndPassword(email.trim(), password).await()
                )
            )
        }.catch {
            emit(Resource.Error(it.message ?: "Unexpected Message"))
        }
    }

    override fun signInWithEmailAndPassword(
        email: String,
        password: String
    ): Flow<Resource<AuthResult>> {
        return flow {
            emit(Resource.Loading())
            emit(
                Resource.Success(
                    firebaseAuth.signInWithEmailAndPassword(
                        email,
                        password
                    ).await()
                )
            )
        }.catch {
            emit(Resource.Error(it.message ?: "Unexpected Message"))
        }
    }

    override fun isCurrentUseExist(): Flow<Boolean> {
        return flow {
            emit(firebaseAuth.currentUser != null)
        }
    }

    override fun getCurrentUserEmail(): Flow<String> {
        return flow {
            firebaseAuth.currentUser?.email?.let {
                emit(it)
            }
        }
    }

    override fun getCurrentUser(): Flow<DomainUser?> = flow{

        emit(null)
        // Assuming getUserId returns a Flow
        getUserId().collect {
            val userRef =  firebaseFirestore
                .collection("users")
                .document(it)
                .get()
                .await()

            val user = DomainUser(
                userName = userRef.get("name").toString(),
                email = userRef.get("email").toString(),
                profileImageUrl = userRef.get("profileImageUrl").toString(),
                phoneNumber = userRef.get("phoneNumber").toString()
            )
            emit(user)
        }
    }


    override fun signOut() {
        return firebaseAuth.signOut()
    }

    override fun addMovieFavorite(movieId: Int): Flow<Resource<Task<Void>>> = flow {
        emit(Resource.Loading())
        try {
            val userId = getUserId().first() // Assuming getUserId() returns a Flow<String>

            val favoriteRef = firebaseFirestore
                .collection("favorites")
                .document(userId)
                .collection("movies")
                .document(movieId.toString())

            val movieData = hashMapOf(
                "movieId" to movieId,
                "addedAt" to FieldValue.serverTimestamp()
            )

            val task = favoriteRef.set(movieData)
            emit(Resource.Success(task))
        } catch (e: Exception) {
            emit(Resource.Error(e.message ?: "An unexpected error occurred"))
        }
    }

    override fun removeMovieFavorite(movieId: Int): Flow<Resource<Task<Void>>> = flow {
        emit(Resource.Loading())
        try {
            val userId = getUserId().first()
            val favoriteRef = firebaseFirestore
                .collection("favorites")
                .document(userId)
                .collection("movies")
                .document(movieId.toString())

            val task = favoriteRef.delete()
            emit(Resource.Success(task))
        } catch (e: Exception) {
            emit(Resource.Error(e.message ?: "An unexpected error occurred"))
        }
    }


    override fun addUser(user: DomainUser, auth: AuthResult): Flow<Resource<Task<Void>>> {
        return flow {
            emit(Resource.Loading())

            val mapUser = hashMapOf(
                "name" to user.userName,
                "email" to user.email,
                "profileImageUrl" to user.profileImageUrl,
                "phoneNumber" to user.phoneNumber
            )

            val id = auth.user?.uid
            val userRef = firebaseFirestore.collection("users")
                .document(id.toString())
                .set(mapUser)
            userRef.await()
            emit(Resource.Success(userRef))
        }.catch {
            emit(Resource.Error(it.toString()))
        }
    }

    override fun updateUser(userId: String, user: DomainUser): Flow<Resource<Unit>> = flow {
        emit(Resource.Loading())
        try {
            val userRef = firebaseFirestore.collection("users").document(userId)

            val updates = hashMapOf<String, Any>(
                "name" to user.userName,
                "email" to user.email,
                "profileImageUrl" to (user.profileImageUrl ?: ""),
                "phoneNumber" to (user.phoneNumber ?: "")
            )

            userRef.update(updates).await()
            emit(Resource.Success(Unit))
        } catch (e: Exception) {
            emit(Resource.Error(e.message ?: "An unexpected error occurred"))
        }
    }

    override fun addProfileImage(): Flow<Resource<Task<Void>>> {
        return flow {
            emit(Resource.Loading())
            val user = DomainUser("","", null)
            val mapUser = hashMapOf(
                "name" to user.userName,
                "email" to user.email,
                "imageUrl" to null
            )

            val id = "auth.user?.uid"
            getUserId().collect{
                val favoriteRef = firebaseFirestore.collection("users")
                    .document(id)
                    .set(mapUser)

                favoriteRef.await()

                emit(Resource.Success(favoriteRef))
            }
        }.catch {
            emit(Resource.Error(it.toString()))
        }
    }


    override fun deleteMovieFavorite(movieId: Int): Flow<Resource<Task<Void>>> {
        return flow {
            emit(Resource.Loading())
            getUserId().collect{
                val favoriteRef = firebaseFirestore.collection("")
                    .document(it)
                    .collection("").document()
                    .set(movieId)

                favoriteRef.await()

                emit(Resource.Success(favoriteRef))
            }
        }.catch {
            emit(Resource.Error(it.toString()))
        }
    }


    override fun getMovieFavorites(): Flow<Resource<List<Int>>> = flow {
        emit(Resource.Loading())
        try {
            val userId = getUserId().first() // Assuming getUserId() returns a Flow<String>

            val favoritesRef = firebaseFirestore
                .collection("favorites")
                .document(userId)
                .collection("movies")

            val snapshot = favoritesRef.get().await()
            val favoriteMovieIds = snapshot.documents.mapNotNull { document ->
                document.getLong("movieId")?.toInt()
            }

            emit(Resource.Success(favoriteMovieIds))
        } catch (e: Exception) {
            emit(Resource.Error(e.message ?: "An unexpected error occurred"))
        }
    }

    private suspend fun authenticateUser(credential: AuthCredential): FirebaseSignInResponse {
        return if (firebaseAuth.currentUser != null) {
            authLink(credential)
        } else {
            authSignIn(credential)
        }
    }

    private suspend fun authSignIn(credential: AuthCredential): FirebaseSignInResponse {
        return try {
            val authResult = firebaseAuth.signInWithCredential(credential).await()
            Response.Success(authResult)
        }
        catch (error: Exception) {
            Response.Failure(error)
        }
    }

    private suspend fun authLink(credential: AuthCredential): FirebaseSignInResponse {
        return try {
            val authResult = firebaseAuth.currentUser?.linkWithCredential(credential)?.await()
//            DataProvider.updateAuthState(authResult?.user)
            Response.Success(authResult)
        }
        catch (error: Exception) {
            Response.Failure(error)
        }
    }


//    override suspend fun onTapSignIn(): OneTapSignInResponse {
//        return try {
//            val signInResult = oneTapClient.beginSignIn(signInRequest).await()
//            Response.Success(signInResult)
//        } catch (e: Exception) {
//            try {
//                val signUpResult = oneTapClient.beginSignIn(signUpRequest).await()
//                Response.Success(signUpResult)
//            } catch(e: Exception) {
//                Response.Failure(e)
//            }
//        }
//    }


    override suspend fun signInWithGoogle(credential: SignInCredential): FirebaseSignInResponse {
        val googleCredential = GoogleAuthProvider
            .getCredential(credential.googleIdToken, null)
        return authenticateUser(googleCredential)
    }

}