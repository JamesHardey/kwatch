package com.jcoding.kwatch.screens.sign_in.viewmodel

import android.content.SharedPreferences
import androidx.compose.runtime.MutableState
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.jcoding.kwatch.core.util.Resource
import com.jcoding.kwatch.core.util.isValidEmail
import com.jcoding.kwatch.core.util.isValidPassword
import com.jcoding.kwatch.domain.repository.FirebaseRepository
import com.jcoding.kwatch.domain.use_case.user.GetUserUseCase
import com.jcoding.kwatch.domain.use_case.user.SaveUserUseCase
import com.jcoding.kwatch.domain.use_case.user.UserUseCase
import com.jcoding.kwatch.screens.sign_in.state.SignInUserState
import com.jcoding.kwatch.screens.sign_up.state.SignUpUserState
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.collectLatest
import kotlinx.coroutines.flow.launchIn
import kotlinx.coroutines.flow.onEach
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class SignInViewModel @Inject constructor(
   private val firebaseRepository: FirebaseRepository,
   private val userUseCase: UserUseCase
): ViewModel() {

   private val _signInState = MutableStateFlow(SignInUserState())
   val signInState: StateFlow<SignInUserState> = _signInState

  /* private val _oneTapSignInResponse =
      MutableStateFlow<OneTapSignInResponse>(Response.Success(null))
   val oneTapSignInResponse = _oneTapSignInResponse.asStateFlow()

   private val _signInWithGoogleResponse =
      MutableStateFlow<SignInWithGoogleResponse>(Response.Success(false))
   val signInWithGoogleResponse = _signInWithGoogleResponse.asStateFlow()*/


   fun updateEmail(email: String) {
      _signInState.update { it.copy(email = email, isError = false) }
   }

   fun updatePassword(password: String) {
      _signInState.update { it.copy(password = password, isError = false) }
   }

//
//   fun validatedSignIn(
//      email: String,
//      password: String,
//      isError: Boolean
//   ) {
//      if (isValidEmail(email) && isValidPassword(password)) {
//         signIn(email, password)
//      }
////      else {
////         isError = !isValidEmail(email) || !isValidPassword(password)
////      }
//   }


   fun signIn() {
      val currentState = _signInState.value
      if (isValidEmail(currentState.email) && isValidPassword(currentState.password)) {
         performSignIn(currentState.email, currentState.password)
      } else {
         _signInState.update { it.copy(isError = true, error = "Invalid email or password") }
      }
   }

   fun clearError() {
      _signInState.update { it.copy(error = "", isError = false) }
   }

   private fun performSignIn(email: String, password: String) {
      viewModelScope.launch {
         _signInState.update { it.copy(isLoading = true) }
         firebaseRepository.signInWithEmailAndPassword(email, password).collect { result ->
            when (result) {
               is Resource.Loading -> {
                  _signInState.update { it.copy(isLoading = true) }
               }
               is Resource.Success -> {
                  getCurrentUser()
                  _signInState.update { it.copy(isLoading = false, user = result.data) }
               }
               is Resource.Error -> {
                  _signInState.update {
                     it.copy(
                        isLoading = false,
                        error = result.message ?: "Unexpected error occurred",
                        isError = true
                     )
                  }
               }
               else -> {}
            }
         }
      }
   }

   private suspend fun getCurrentUser() {
      firebaseRepository.getCurrentUser()
         .collectLatest {
            if(it != null){
               userUseCase.saveUserUseCase(it)
            }
         }
   }


   /*  fun oneTapSignIn() = viewModelScope.launch {
        googleServices.oneTapSignInWithGoogle().collect { result ->
           when (result) {
              is Response.Loading -> {
                 _oneTapSignInResponse.emit(Response.Loading)
              }
              is Response.Success -> {
                 _oneTapSignInResponse.emit(Response.Success(result.data))
              }
              is Response.Failure -> {
                 _oneTapSignInResponse.emit(Response.Failure(result.e))
              }
           }
        }
     }

     fun signInWithGoogle(googleCred: AuthCredential) = viewModelScope.launch {
        googleServices.firebaseSignInWithGoogle(googleCred).collect { result ->
           when (result) {
              is Response.Loading -> {
                 _signInWithGoogleResponse.emit(Response.Loading)
              }
              is Response.Success -> {
                 _signInWithGoogleResponse.emit(Response.Success(result.data))
              }
              is Response.Failure -> {
                 _signInWithGoogleResponse.emit(Response.Failure(result.e))
              }
           }
        }
     }*/
}