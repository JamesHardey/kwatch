package com.jcoding.kwatch.data.dto

import com.google.android.gms.auth.api.identity.BeginSignInResult
import com.jcoding.kwatch.domain.model.Response

data class UserDto(
    val fullName: String,
    val email: String,
    val password: String,
    val imageUrl: String? = null
)

typealias OneTapSignInResponse = Response<BeginSignInResult>

