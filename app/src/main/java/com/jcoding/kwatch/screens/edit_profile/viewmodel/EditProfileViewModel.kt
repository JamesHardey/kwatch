package com.jcoding.kwatch.screens.edit_profile.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.jcoding.kwatch.core.util.Resource
import com.jcoding.kwatch.domain.datastore.DomainUser
import com.jcoding.kwatch.domain.use_case.user.SaveUserUseCase
import com.jcoding.kwatch.domain.use_case.user.UpdateUserUseCase
import com.jcoding.kwatch.domain.use_case.user.UserUseCase
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class EditProfileViewModel @Inject constructor(
    private val userUseCase: UserUseCase,
) : ViewModel() {

    private val _user = MutableStateFlow(EditUserState())
    val user: StateFlow<EditUserState> = _user.asStateFlow()

    private val _savingChanges = MutableStateFlow(false)
    val isSavingChanges: StateFlow<Boolean> = _savingChanges.asStateFlow()

    private val _updateResult = MutableStateFlow<UpdateResult>(UpdateResult.Idle)
    val updateResult: StateFlow<UpdateResult> = _updateResult.asStateFlow()

    init {
        getUser()
    }

    private fun getUser() {
        viewModelScope.launch {
            userUseCase.getUserUseCase().collect { domainUser ->
                domainUser?.let {
                    _user.value = EditUserState(
                        fullName = it.userName,
                        email = it.email,
                        imageUrl = it.profileImageUrl ?: "",
                        phoneNumber = it.phoneNumber ?: ""
                    )
                }
            }
        }
    }

    fun updateFullName(name: String) {
        _user.value = _user.value.copy(fullName = name)
    }

    fun updateEmail(email: String) {
        _user.value = _user.value.copy(email = email)
    }

    fun updatePhoneNumber(phone: String) {
        _user.value = _user.value.copy(phoneNumber = phone)
    }

    fun saveChanges() {
        viewModelScope.launch {
            _savingChanges.value = true
            _updateResult.value = UpdateResult.Idle

            val updatedUser = DomainUser(
                userName = _user.value.fullName,
                email = _user.value.email,
                profileImageUrl = _user.value.imageUrl,
                phoneNumber = _user.value.phoneNumber
            )

            // Update Firebase
            userUseCase.updateUserUseCase(updatedUser).collect { result ->
                when (result) {
                    is Resource.Success -> {
                        // If Firebase update is successful, save to DataStore
                        userUseCase.saveUserUseCase(updatedUser)
                        _updateResult.value = UpdateResult.Success
                    }
                    is Resource.Error -> {
                        _updateResult.value = UpdateResult.Error(result.message ?: "An unexpected error occurred")
                    }
                    is Resource.Loading -> {
                        // Loading state is handled by _savingChanges
                    }
                }
            }

            _savingChanges.value = false
        }
    }
}

data class EditUserState(
    val fullName: String = "",
    val email: String = "",
    val phoneNumber: String = "",
    val imageUrl: String = ""
)

sealed class UpdateResult {
    object Idle : UpdateResult()
    object Success : UpdateResult()
    data class Error(val message: String) : UpdateResult()
}