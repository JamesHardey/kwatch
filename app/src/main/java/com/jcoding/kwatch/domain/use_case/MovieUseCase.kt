package com.jcoding.kwatch.domain.use_case

data class MovieUseCase(
    val getTrendingMoviesUseCase: GetTrendingMoviesUseCase,
    val getLatestMoviesUseCase: GetLatestMoviesUseCase,
    val getUpcomingMoviesUseCase: GetUpcomingMoviesUseCase,
    val getPopularMoviesUseCase: GetPopularMoviesUseCase,
    val getRecommendedMoviesUseCase: GetRecommendedMoviesUseCase,
    val getMovieDetailUseCase: GetMovieDetailUseCase,
    val getMoviesGenresUseCase: GetMoviesGenresUseCase,
    val getSearchMovieUseCase: GetSearchMovieUseCase,
    //New usecase
    val getMovieCastUseCase: GetMovieCastUseCase,
    val getSimilarMoviesUseCase: GetSimilarMoviesUseCase,
    val getPersonDetailsUseCase: GetPersonDetailsUseCase
)