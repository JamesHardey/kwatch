package com.jcoding.kwatch.screens.movie_detail

import android.util.Log
import androidx.compose.runtime.MutableState
import androidx.compose.runtime.State
import androidx.compose.runtime.mutableStateOf
import androidx.lifecycle.SavedStateHandle
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import androidx.paging.PagingData
import androidx.paging.cachedIn
import androidx.paging.filter
import androidx.paging.map
import com.jcoding.kwatch.core.util.Constant
import com.jcoding.kwatch.core.util.Resource
import com.jcoding.kwatch.data.dto.KwatchMovie
import com.jcoding.kwatch.domain.use_case.MovieUseCase
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.collect
import kotlinx.coroutines.flow.collectLatest
import kotlinx.coroutines.flow.combine
import kotlinx.coroutines.flow.launchIn
import kotlinx.coroutines.flow.map
import kotlinx.coroutines.flow.onEach
import kotlinx.coroutines.launch
import javax.inject.Inject


@HiltViewModel
class MovieDetailViewModel @Inject constructor(
    private val movieUseCase: MovieUseCase,
    savedStateHandle: SavedStateHandle
) : ViewModel() {

    private val _movieDetailState = MutableStateFlow<MovieDetailState>(MovieDetailState.Loading)
    val movieDetailState: StateFlow<MovieDetailState> = _movieDetailState.asStateFlow()


    private val _similarMovies = MutableStateFlow<PagingData<KwatchMovie>>(PagingData.empty())
    val similarMovies: StateFlow<PagingData<KwatchMovie>> = _similarMovies.asStateFlow()

    private var id: String = ""

    init {
        savedStateHandle.get<String>(Constant.PARAM_MOVIE_ID)?.let { movieId ->
            id = movieId
            getMovieDetails(movieId)
            getSimilarMovies(movieId.toInt())
        }

    }

    fun onRetry() {
        if (id.isNotEmpty()) {
            getMovieDetails(id)
            getSimilarMovies(id.toInt())
        }
    }

    private fun getMovieDetails(movieId: String) {
        viewModelScope.launch {
            _movieDetailState.value = MovieDetailState.Loading
            try {
                val movieDetailsFlow = movieUseCase.getMovieDetailUseCase(movieId)
                val castFlow = movieUseCase.getMovieCastUseCase(movieId.toInt())

                combine(
                    movieDetailsFlow,
                    castFlow,
                ) { movieDetailsResource, castResource ->
                    when {
                        movieDetailsResource is Resource.Error -> throw Exception(movieDetailsResource.message)
                        castResource is Resource.Error -> throw Exception(castResource.message)
                        movieDetailsResource is Resource.Success &&
                                castResource is Resource.Success  -> {
                            val data = movieDetailsResource.data!!
                            val casts = castResource.data?.cast?: emptyList()
                            val crewMembers = castResource.data?.crew?: emptyList()
                            MovieDetailState.Success(
                                movieDetails = MovieDetails(
                                    adult = data.adult,
                                    title = data.title,
                                    backdropPath = data.backdropPath,
                                    posterPath = data.posterPath,
                                    releaseYear = data.releaseYear,
                                    duration = data.duration,
                                    genre = data.genres[0].name,
                                    rating = data.rating,
                                    description = data.overview,
                                    isVideoAvailable = data.isVideoAvailable
                                ),
                                cast = casts.map { cast ->
                                     CastMember(
                                         id = cast.id,
                                         name = cast.name,
                                         character = cast.character,
                                         profilePath = cast.profile_path
                                     )
                                },
                                crew =  crewMembers.map { crew ->
                                    CrewMember(
                                        id = crew.id,
                                        name = crew.name,
                                        job = crew.job,
                                        profilePath = crew.profile_path,
                                        department = crew.department
                                    )
                                },
                            )
                        }
                        else -> MovieDetailState.Loading
                    }
                }.collect { state ->
                    _movieDetailState.value = state
                }
            } catch (e: Exception) {
                _movieDetailState.value = MovieDetailState.Error(e.message ?: "An unexpected error occurred")
            }
        }
    }

    private fun getSimilarMovies(movieId: Int) {
        viewModelScope.launch {
            Log.d("MovieDetailViewModel", "Starting to fetch similar movies for movie ID: $movieId")
            try {
                movieUseCase.getSimilarMoviesUseCase(movieId)
                    .cachedIn(viewModelScope)
                    .collect { pagingData ->
                        Log.d("MovieDetailViewModel", "Received new paging data for similar movies")
                        _similarMovies.value = pagingData
                    }
            } catch (e: Exception) {
                Log.e("MovieDetailViewModel", "Error fetching similar movies", e)
            }
        }
    }

}