package com.jcoding.kwatch.data.remote

import com.jcoding.kwatch.core.util.Constant
import com.jcoding.kwatch.data.dto.*
import retrofit2.http.GET
import retrofit2.http.Path
import retrofit2.http.Query

interface ApiService{

    val key: String
        get() = Constant.KEY

    @GET("movie/popular")
    suspend fun getPopularMovies(
        @Query("api_key") apiKey: String,
        @Query("page") page: Int,
        @Query("language") lang: String
    ): MovieResponse


    @GET("movie/{movie_id}")
    suspend fun getMovieById(
        @Path("movie_id") movieId: String,
        @Query("api_key") apiKey: String,
        @Query("language") lang: String
    ): MovieDetailDto


    @GET("movie/latest")
    suspend fun getLatestMovie(
        @Query("api_key") apiKey: String,
        @Query("language") lang: String
    ): MovieDetailDto


    @GET("movie/{movie_id}/recommendations")
    suspend fun getMovieRecommendation(
        @Path("movie_id") movieId: String,
        @Query("api_key") apiKey: String,
        @Query("language") lang: String
    ): RecommendedMovies


    @GET("movie/upcoming")
    suspend fun getUpcomingMovies(
        @Query("api_key") apiKey: String,
        @Query("page") page: Int,
        @Query("language") lang: String
    ): MovieResponse

    /*@GET("/genre/movie/list")
    suspend fun getGenreMovies(
        @Query("api_key") apiKey: String
    )*/

    @GET("trending/{media_type}/{time_window}")
    suspend fun getTrendingMovies(
        @Path("media_type") media: String = "movie",
        @Path("time_window") time: String = "week",
        @Query("api_key") apiKey: String,
        @Query("page") page: Int
    ): MovieResponse

    @GET("genre/movie/list")
    suspend fun getMovieGenre(
        @Query("api_key") apiKey: String,
        @Query("language") lang: String
    ): GenreResponse


    @GET("search/movie")
    suspend fun searchMovie(
        @Query("api_key") apiKey: String,
        @Query("language") lang: String,
        @Query("query") query: String,
        @Query("include_adult") includeAdult: Boolean,
        @Query("page") page: Int
    ): MovieResponse

    /*****/

    @GET("movie/{movie_id}/credits")
    suspend fun getMovieCast(
        @Path("movie_id") movieId: Int,
        @Query("api_key") apiKey: String,
        @Query("language") lang: String
    ): CastResponse

    @GET("person/{person_id}")
    suspend fun getCastMemberDetails(
        @Path("person_id") personId: Int,
        @Query("api_key") apiKey: String,
        @Query("language") lang: String
    ): PersonDetailDto

    @GET("movie/{movie_id}/similar")
    suspend fun getSimilarMovies(
        @Path("movie_id") movieId: Int,
        @Query("api_key") apiKey: String,
        @Query("language") lang: String,
        @Query("page") page: Int
    ): MovieResponse


}