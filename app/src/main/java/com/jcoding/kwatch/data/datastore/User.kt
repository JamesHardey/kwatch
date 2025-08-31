package com.jcoding.kwatch.data.datastore

data class DataUser(
    val userName: String,
    val email: String,
    val profileImageUrl: String?,
    val phoneNumber: String? = null
)
