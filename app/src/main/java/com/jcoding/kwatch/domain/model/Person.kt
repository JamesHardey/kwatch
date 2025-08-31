package com.jcoding.kwatch.domain.model

data class Person(
    val id: Int = 0,
    val name: String = "",
    val biography: String = "",
    val birthday: String = "",
    val deathDay: String = "",
    val placeOfBirth: String = "",
    val profilePath: String = "",
    val knownForDepartment: String = "",
    val popularity: Double = 0.0,
    val alsoKnownAs: List<String> = emptyList()
)
