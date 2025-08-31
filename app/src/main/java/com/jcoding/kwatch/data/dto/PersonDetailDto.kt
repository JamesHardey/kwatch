package com.jcoding.kwatch.data.dto

data class PersonDetailDto(
    val id: Int,
    val name: String = "",
    val biography: String? = "",
    val birthday: String? = "",
    val deathday: String? = "",
    val place_of_birth: String? = "",
    val profile_path: String? = "",
    val known_for_department: String = "",
    val popularity: Double = 0.0,
    val also_known_as: List<String> = emptyList()
)