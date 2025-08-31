package com.jcoding.kwatch.screens.sign_up.state


data class SignUpUserState(
    val isLoading: Boolean=false,
    val user: User? = null,
    val error: String=""
)


data class User(
    val fullName: String,
    val email: String,
    val image: String? = null
)