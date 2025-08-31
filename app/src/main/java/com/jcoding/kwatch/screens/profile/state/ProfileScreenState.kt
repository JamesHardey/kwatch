package com.jcoding.kwatch.screens.profile.state

import com.jcoding.kwatch.screens.sign_up.state.User

sealed class ProfileScreenState(
    val user: User? = null,
    val loading: Boolean = false,

)


