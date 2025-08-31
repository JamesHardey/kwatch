package com.jcoding.kwatch.domain.mapper

import com.jcoding.kwatch.data.dto.CastResponse
import com.jcoding.kwatch.data.dto.Genre
import com.jcoding.kwatch.data.dto.MovieDetailDto
import com.jcoding.kwatch.data.dto.PersonDetailDto
import com.jcoding.kwatch.domain.model.Cast
import com.jcoding.kwatch.domain.model.KWatch
import com.jcoding.kwatch.domain.model.Person


fun MovieDetailDto.toMovie(): KWatch{
    return KWatch(
        genres = genres,
        id = id,
        adult = adult,
        backdropPath = backdrop_path,
        overview = overview,
        posterPath = poster_path.toString(),
        releaseDate = release_date,
        title = title,
        isVideoAvailable = video,
        duration = runtime,
        rating = vote_average
    )
}

fun CastResponse.toCast(): Cast {
    return Cast(
        id = id,
        cast = cast,
        crew = crew
    )
}

fun PersonDetailDto.toPerson(): Person{
   return Person(
       id = id,
       name = name,
       biography = biography?:"",
       birthday = birthday?:"",
       deathDay = deathday?:"",
       placeOfBirth = place_of_birth?:"",
       profilePath = profile_path?:"",
       knownForDepartment = known_for_department,
       popularity = popularity,
       alsoKnownAs = also_known_as
   )
}


fun List<Genre>.toGenreIds(): List<Int>{
    return this.map {
        it.id?:0
    }
}

fun Genre.toInt(): Int{
    return id?:0
}