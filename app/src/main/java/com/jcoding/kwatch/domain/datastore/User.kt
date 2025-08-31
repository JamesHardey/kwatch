package com.jcoding.kwatch.domain.datastore

data class DomainUser(
    val userName: String,
    val email: String,
    val profileImageUrl: String?,
    val phoneNumber: String? = null
)
