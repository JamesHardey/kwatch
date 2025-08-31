package com.jcoding.kwatch.domain.model

import com.jcoding.kwatch.data.dto.Genre
import java.time.LocalDate
import java.time.format.DateTimeFormatter
import java.time.format.DateTimeParseException

data class KWatch(
    val genres: List<Genre> = arrayListOf(),
    val id: Int = 0,
    val adult: Boolean = false,
    val backdropPath: String = "",
    val overview: String = "",
    val posterPath: String = "",
    val releaseDate: String = "",
    val title: String = "",
    val isVideoAvailable: Boolean = false,
    val duration: Int = 0,
    val rating: Double =  0.0
){
    val releaseYear: String
        get() = extractYearFromDate(releaseDate)

    companion object {
        private fun extractYearFromDate(dateString: String): String {
            return try {
                val date = LocalDate.parse(dateString, DateTimeFormatter.ISO_DATE)
                date.year.toString()
            } catch (e: DateTimeParseException) {
                "Unknown"
            }
        }
    }
}
