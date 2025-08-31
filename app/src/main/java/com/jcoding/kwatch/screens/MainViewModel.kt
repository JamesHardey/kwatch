package com.jcoding.kwatch.screens

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.jcoding.kwatch.domain.use_case.user.UserUseCase
import com.jcoding.kwatch.navigation.Graph
import com.jcoding.kwatch.screens.home.states.UserState
import com.jcoding.kwatch.screens.sign_up.state.User
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.collectLatest
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class MainViewModel @Inject constructor(
    private val userUseCase: UserUseCase
): ViewModel() {

    private val _uiState = MutableStateFlow(UiState())
    val uiState: StateFlow<UiState> = _uiState.asStateFlow()

    init {
        checkUser()
    }

    private fun checkUser(){
        viewModelScope.launch {
            userUseCase.getUserUseCase().collectLatest{ user ->
                if(user != null){
                    _uiState.update { it.copy(startDestination = Graph.MAIN)}
                }
                else {
                    _uiState.update { it.copy(startDestination = Graph.ON_BOARDING)}
                }
            }
        }
    }
}


data class UiState(
    val startDestination: String? = null
)