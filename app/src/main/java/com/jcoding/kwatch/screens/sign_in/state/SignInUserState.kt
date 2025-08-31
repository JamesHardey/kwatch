package com.jcoding.kwatch.screens.sign_in.state

import com.jcoding.kwatch.data.dto.KwatchMovie

//data class SignInUserState(
//    val isLoading: Boolean = false,
//    val user: Any? = null,
//    val error: String=""
//)

data class SignInUserState(
    val email: String = "",
    val password: String = "",
    val isLoading: Boolean = false,
    val isError: Boolean = false,
    val error: String = "",
    val user: Any? = null
)


data class UserLogin(
    val email: String,
    val password: String
)


sealed class SignInUserEvent{
    data class OnValidatedSignin(
        val email: String,
        val password: String,

    )
}