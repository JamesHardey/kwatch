package com.jcoding.kwatch.data.dto


data class CastResponse(
    val id: Int,
    val cast: List<CastMember>,
    val crew: List<CrewMember>
)

data class CastMember(
    val id: Int,
    val character: String,
    val name: String,
    val profile_path: String?
)

data class CrewMember(
    val id: Int,
    val job: String,
    val department: String,
    val name: String,
    val profile_path: String?
)
