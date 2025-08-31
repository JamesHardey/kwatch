package com.jcoding.kwatch.screens.cast_details

import com.jcoding.kwatch.domain.model.Person

sealed class CastDetailsState {
    object Loading : CastDetailsState()
    data class Success(val personDetails: Person) : CastDetailsState()
    data class Error(val message: String) : CastDetailsState()
}

