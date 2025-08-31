package com.jcoding.kwatch.screens.cast_details

import android.util.Log
import androidx.lifecycle.SavedStateHandle
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.jcoding.kwatch.core.util.Constant
import com.jcoding.kwatch.core.util.Resource
import com.jcoding.kwatch.domain.use_case.MovieUseCase
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.collectLatest
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class CastDetailsViewModel @Inject constructor(
    private val movieUseCase: MovieUseCase,
    savedStateHandle: SavedStateHandle
) : ViewModel() {

    private val _state = MutableStateFlow<CastDetailsState>(CastDetailsState.Loading)
    val state: StateFlow<CastDetailsState> = _state.asStateFlow()

    private var id: String = ""

    init {
        savedStateHandle.get<String>(Constant.PARAM_PERSON_ID)?.let { personId ->
            id = personId
            loadCastDetails(personId.toInt())
        }
    }

    fun onRetry() {
        if (id.isNotEmpty()) {
            loadCastDetails(id.toInt())
        }
    }

    private fun loadCastDetails(personId: Int) {
        viewModelScope.launch {
            _state.value = CastDetailsState.Loading
            movieUseCase.getPersonDetailsUseCase(personId).collectLatest { result ->
                when (result) {
                    is Resource.Loading -> {
                        Log.d("GetPersonDetailsViewModel", "Loading person details")
                        _state.value = CastDetailsState.Loading
                    }
                    is Resource.Success -> {
                        result.data?.let { personDetails ->
                            Log.d("GetPersonDetailsViewModelSuccess", "$personDetails")
                            _state.value = CastDetailsState.Success(personDetails)
                        } ?: run {
                            Log.d("GetPersonDetailsViewModelError", "No data received")
                            _state.value = CastDetailsState.Error("No person details available")
                        }
                    }
                    is Resource.Error -> {
                        Log.d("GetPersonDetailsViewModelError", result.message ?: "Unknown error")
                        _state.value = CastDetailsState.Error("Failed to load cast details: ${result.message}")
                    }
                }
            }
        }
    }
}
