package com.jcoding.kwatch.screens.profile.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.jcoding.kwatch.domain.datastore.DomainUser
import com.jcoding.kwatch.domain.use_case.user.UserUseCase
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.delay
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.collectLatest
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class ProfileScreenViewModel @Inject constructor(
    private val userUseCase: UserUseCase
) : ViewModel() {

    private val _profileState = MutableStateFlow(ProfileState())
    val profileState: StateFlow<ProfileState> = _profileState.asStateFlow()

    init {
        getUser()
    }

    private fun getUser() {
        viewModelScope.launch {
            userUseCase.getUserUseCase().collectLatest { user ->
                user?.let {
                    _profileState.update { it.copy(user =  user) }
                }
            }
        }
    }

    fun logOut(){
        viewModelScope.launch {
            _profileState.update { it.copy(isSigningOut = true) }
            userUseCase.userSignOutUseCase()
            userUseCase.clearUserUseCase()
            delay(1000)
            _profileState.update { it.copy(isSigningOut = false, isSignedOut = true) }
        }
    }


    fun updateAfterSignOut(){
        _profileState.update { it.copy(isSigningOut = false, isSignedOut = false) }
    }
}


data class ProfileState(
    val isSigningOut: Boolean = false,
    val isSignedOut: Boolean = false,
    val user: DomainUser? = null
)
