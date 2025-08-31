package com.jcoding.kwatch.screens.movie_detail


sealed class MovieDetailState {
    object Loading : MovieDetailState()
    data class Error(val error: String) : MovieDetailState()
    data class Success(
        val movieDetails: MovieDetails = MovieDetails(),
        val cast: List<CastMember> = emptyList(),
        val crew: List<CrewMember> = emptyList(),
        val similarMovies: List<SimilarMovie> = emptyList()
    ) : MovieDetailState()
}

data class MovieDetails(
    val adult: Boolean = false,
    val title: String = "",
    val backdropPath: String = "",
    val posterPath: String = "",
    val releaseYear: String = "",
    val duration: Int = 0,
    val genre: String = "",
    val rating: Double = 0.0,
    val description: String = "",
    val isVideoAvailable: Boolean = false,
)

data class SimilarMovie(
    val id: Int,
    val backdropPath: String,
    val posterPath: String,
    val title: String,
    val releaseYear: String,
    val rating: Double
)

data class CastMember(
    val id: Int,
    val name: String,
    val character: String,
    val profilePath: String?
)

data class CrewMember(
    val id: Int,
    val name: String,
    val job: String,
    val department: String,
    val profilePath: String?
)