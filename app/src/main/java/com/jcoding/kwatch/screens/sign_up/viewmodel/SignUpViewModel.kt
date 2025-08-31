package com.jcoding.kwatch.screens.sign_up.viewmodel

import androidx.compose.ui.text.intl.Locale
import androidx.compose.ui.text.toLowerCase
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.google.android.gms.auth.api.signin.GoogleSignInAccount
import com.google.android.gms.auth.api.signin.GoogleSignInOptions
import com.google.android.gms.common.api.ApiException
import com.google.firebase.auth.AuthCredential
import com.google.firebase.auth.AuthResult
import com.google.firebase.auth.FirebaseAuth
import com.google.firebase.auth.GoogleAuthProvider
import com.jcoding.kwatch.R
import com.jcoding.kwatch.core.util.Resource
import com.jcoding.kwatch.domain.datastore.DomainUser
import com.jcoding.kwatch.domain.repository.FirebaseRepository
import com.jcoding.kwatch.screens.sign_up.state.SignUpUserState
import com.jcoding.kwatch.screens.sign_up.state.User
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.launchIn
import kotlinx.coroutines.flow.onEach
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class SignUpViewModel @Inject constructor(
    private val firebaseRepository: FirebaseRepository,
    private val firebaseAuth: FirebaseAuth
) : ViewModel() {

    private val _signUp = MutableStateFlow(SignUpUserState())
    val signUp: StateFlow<SignUpUserState> = _signUp

//    private val googleSignInOptions = GoogleSignInOptions.Builder(GoogleSignInOptions.DEFAULT_SIGN_IN)
//        .requestIdToken(getString(R.string.default_web_client_id))
//        .requestEmail()
//        .build()
//
//    private val googleSignInClient = GoogleSignIn.getClient(this, googleSignInOptions)

    fun clear() {
        viewModelScope.launch {
            _signUp.emit(SignUpUserState())
        }
    }

    fun signUp(user: User, password: String) {
        firebaseRepository.signUpWithEmailAndPassword(
            user.email,
            password
        ).onEach { result ->
            when (result) {
                is Resource.Success -> {
                    addUser(user, result.data as AuthResult)
                }
                is Resource.Error -> {
                    _signUp.emit(
                        SignUpUserState(
                            error = result.message ?: "Unexpected Error"
                        )
                    )
                }
                is Resource.Loading -> {
                    _signUp.emit(SignUpUserState(isLoading = true))
                }

                else -> {}
            }
        }.launchIn(viewModelScope)
    }

//    fun signInWithGoogle() {
//        val signInIntent = googleSignInClient.signInIntent
//        // startActivityForResult(signInIntent, RC_SIGN_IN)
//    }

//    fun handleSignInResult(task: Task<GoogleSignInAccount>) {
//        try {
//            val account = task.getResult(ApiException::class.java)
//            firebaseAuthWithGoogle(account)
//        } catch (e: ApiException) {
//            // Google Sign In failed, update UI appropriately
//            _signUp.emit(
//                SignUpUserState(
//                    error = "Google Sign In failed"
//                )
//            )
//        }
//    }

//    private fun firebaseAuthWithGoogle(account: GoogleSignInAccount) {
//        val credential = GoogleAuthProvider.getCredential(account.idToken, null)
//        firebaseAuth.signInWithCredential(credential)
//            .addOnCompleteListener { task ->
//                if (task.isSuccessful) {
//                    // Sign in success, update UI with the signed-in user's information
//                    val user = firebaseAuth.currentUser
//                    // Update UI with the signed-in user's information
//                    _signUp.emit(
//                        SignUpUserState(
//                            user = User(
//                                fullName = user?.displayName ?: "",
//                                email = user?.email ?: "",
//                                profileImageUrl = user?.photoUrl?.toString() ?: ""
//                            )
//                        )
//                    )
//                    addUser(
//                        User(
//                            fullName = user?.displayName ?: "",
//                            email = user?.email ?: "",
//                            profileImageUrl = user?.photoUrl?.toString() ?: ""
//                        ),
//                        task.result as AuthResult
//                    )
//                } else {
//                    // If sign in fails, display a message to the user.
//                    _signUp.emit(
//                        SignUpUserState(
//                            error = "Firebase Authentication failed"
//                        )
//                    )
//                }
//            }
//    }

    private fun addUser(user: User, auth: AuthResult) {
        val domainUser = DomainUser(
            userName = user.fullName,
            email = user.email,
            profileImageUrl = null,
        )
        firebaseRepository.addUser(domainUser, auth).onEach { result ->
            when (result) {
                is Resource.Success -> {
                    _signUp.emit(SignUpUserState(
                        user = user
                    ))
                }
                is Resource.Error -> {
                    _signUp.emit(
                        SignUpUserState(
                            error = result.message ?: "Failed to create an account"
                        )
                    )
                }
                is Resource.Loading -> {
                    _signUp.emit(SignUpUserState(isLoading = true))
                }
            }
        }.launchIn(viewModelScope)
    }


//    private fun performSignIn(email: String, password: String) {
//        viewModelScope.launch {
//            _signInState.update { it.copy(isLoading = true) }
//            firebaseRepository.signInWithEmailAndPassword(email, password).collect { result ->
//                when (result) {
//                    is Resource.Loading -> {
//                        _signInState.update { it.copy(isLoading = true) }
//                    }
//                    is Resource.Success -> {
//                        getCurrentUser()
//                        _signInState.update { it.copy(isLoading = false, user = result.data) }
//                    }
//                    is Resource.Error -> {
//                        _signInState.update {
//                            it.copy(
//                                isLoading = false,
//                                error = result.message ?: "Unexpected error occurred",
//                                isError = true
//                            )
//                        }
//                    }
//                    else -> {}
//                }
//            }
//        }
//    }
}