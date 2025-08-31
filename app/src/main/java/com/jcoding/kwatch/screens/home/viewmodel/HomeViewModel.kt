package com.jcoding.kwatch.screens.home.viewmodel

import androidx.compose.runtime.MutableState
import androidx.compose.runtime.State
import androidx.compose.runtime.mutableStateListOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.snapshots.SnapshotStateList
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import androidx.paging.PagingData
import androidx.paging.cachedIn
import androidx.paging.filter
import com.google.firebase.auth.FirebaseAuth
import com.google.firebase.auth.FirebaseUser
import com.jcoding.kwatch.core.util.Resource
import com.jcoding.kwatch.data.dto.Genre
import com.jcoding.kwatch.data.dto.KwatchMovie
import com.jcoding.kwatch.domain.datastore.DomainUser
import com.jcoding.kwatch.domain.repository.FirebaseRepository
import com.jcoding.kwatch.domain.repository.GenreRepository
import com.jcoding.kwatch.domain.repository.MovieAppRepository
import com.jcoding.kwatch.domain.use_case.MovieUseCase
import com.jcoding.kwatch.domain.use_case.user.GetUserUseCase
import com.jcoding.kwatch.domain.use_case.user.SaveUserUseCase
import com.jcoding.kwatch.domain.use_case.user.UserUseCase
import com.jcoding.kwatch.screens.home.states.HomeUiState
import com.jcoding.kwatch.screens.home.states.UserState
import com.jcoding.kwatch.screens.sign_up.state.User
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.flow.*
import kotlinx.coroutines.launch
import javax.inject.Inject


@HiltViewModel
class HomeViewModel @Inject constructor(
    private val movieUseCase: MovieAppRepository,
    private val genreUseCase: MovieUseCase,
    private val getUserUseCase: UserUseCase
) : ViewModel() {

    private val _movieGenres = mutableStateListOf(Genre(null,"All"))
    val movieGenres: SnapshotStateList<Genre> = _movieGenres

    var selectedGenre: MutableState<Genre> = mutableStateOf(Genre(null, "All"))

    private val _user = MutableStateFlow(UserState(user = null))
    val user: StateFlow<UserState> = _user.asStateFlow()


    private val _upcomingMoviesState = mutableStateOf<Flow<PagingData<KwatchMovie>>>(emptyFlow())
    val upcomingMoviesState: State<Flow<PagingData<KwatchMovie>>> = _upcomingMoviesState

    private val _trendingMoviesState = mutableStateOf<Flow<PagingData<KwatchMovie>>>(emptyFlow())
    val trendingMoviesState: State<Flow<PagingData<KwatchMovie>>> = _trendingMoviesState

    private val _popularMoviesState = mutableStateOf<Flow<PagingData<KwatchMovie>>>(emptyFlow())
    val popularMoviesState: State<Flow<PagingData<KwatchMovie>>> = _popularMoviesState

   /* private val _latestMoviesState = MutableStateFlow(HomeUiState())
    val latestMoviesState: StateFlow<HomeUiState> = _latestMoviesState*/



    init{
        viewModelScope.launch {
            getUser()
            refreshAll()
        }
    }

    private fun getMoviesGenre(){
        val defaultGenre = Genre(null, "All")
        genreUseCase.getMoviesGenresUseCase().onEach { result->
//            println("Homer $result")
            when(result){
                is Resource.Success ->{
                    _movieGenres.clear()
                    _movieGenres.add(defaultGenre)
                    selectedGenre.value = defaultGenre
                    result.data?.forEach {
                        _movieGenres.add(it)
                    }
                }
                is Resource.Error -> {

                }
                is Resource.Loading ->{

                }
            }
        }.launchIn(viewModelScope)
    }

    private suspend fun getUser() {
            getUserUseCase.getUserUseCase().collectLatest{
                it?.let { it1->
                    _user.update {
                        UserState(
                            user = User(
                                fullName = it1.userName,
                                email = it1.email,
                                image = it1.profileImageUrl
                            )
                        )
                    }
                }
           }
    }

    fun refreshAll(genreId: Int? = selectedGenre.value.id){
        if(_movieGenres.size == 1) {
            getMoviesGenre()
        }

        if(genreId == null){
            selectedGenre.value = Genre(null, "All")
        }
        getUpcomingMovies(genreId)
        getTrendingMovies(genreId)
        getPopularMovies(genreId)
    }

    private fun getLatestMovies() {
    }

//    private fun getPopularMovies(genreId: Int?) {
//        movieUseCase.getPopularMoviesUseCase().onEach { result->
//            when(result){
//                is Resource.Success ->{
//                    if(genreId != null){
//
//                        result.data?.filter { it->
//                            it.genre_ids.contains(genreId)
//                        }.let { it2->
//                            _popularMoviesState.emit(
//                                HomeUiState(
//                                data = it2?: emptyList()
//                            )
//                            )
//                        }
//                    }
//
//                    else{
//                        result.data?.let { it2->
//                            _popularMoviesState.emit(
//                                HomeUiState(
//                                data = it2?: emptyList()
//                            )
//                            )
//                        }
//                    }
//                }
//
//                is Resource.Error -> {
//                    _popularMoviesState.emit(
//                        HomeUiState(
//                        error = result.message?: "Unexpected Error"
//                    )
//                    )
//                }
//
//                is Resource.Loading ->{
//                    _popularMoviesState.emit(HomeUiState(isLoading = true))
//                }
//
//            }
//        }.launchIn(viewModelScope)
//    }


    /*private fun getTrendingMovies(genreId: Int?) {
        movieUseCase.getTrendingMoviesUseCase().onEach { result->
            when(result){
                is Resource.Success ->{
                    if(genreId != null){
                        result.data?.filter { it->
                            it.genre_ids!!.contains(genreId)
                        }.let { it2->
                            _trendingMoviesState.emit(
                                HomeUiState(
                                data = it2?: emptyList()
                            )
                            )
                        }
                    }

                    else {
                        result.data?.let { it2->
                            _trendingMoviesState.emit(
                                HomeUiState(
                                data = it2?: emptyList()
                            )
                            )
                        }
                    }

                }

                is Resource.Error -> {
                    _trendingMoviesState.emit(
                        HomeUiState(
                        error = result.message?: "Unexpected Error"
                    )
                    )
                }

                is Resource.Loading ->{
                    _trendingMoviesState.emit(HomeUiState(isLoading = true))
                }

            }
        }.launchIn(viewModelScope)
    }
*/

    private fun getTrendingMovies(genreId: Int?) {
        viewModelScope.launch {
            _trendingMoviesState.value = if (genreId != null) {
                movieUseCase.getTrendingMovies().map { results ->
                    results.filter { movie ->
                        movie.genre_ids.contains(genreId)
                    }
                }.cachedIn(viewModelScope)
            } else {
                movieUseCase.getTrendingMovies().cachedIn(viewModelScope)
            }
        }
    }

    private fun getUpcomingMovies(genreId: Int?) {
        viewModelScope.launch {
            _upcomingMoviesState.value = if (genreId != null) {
                movieUseCase.getUpcomingMovies().map { results ->
                    results.filter { movie ->
                        movie.genre_ids.contains(genreId)
                    }
                }.cachedIn(viewModelScope)
            } else {
                movieUseCase.getUpcomingMovies().cachedIn(viewModelScope)
            }
        }
    }

    private fun getPopularMovies(genreId: Int?) {
        viewModelScope.launch {
            _popularMoviesState.value = if (genreId != null) {
                movieUseCase.getPopularMovies()
                    .map { results ->
                        results.filter { movie ->
                            movie.genre_ids.contains(genreId)
                        }
                    }.cachedIn(viewModelScope)
            } else {
                movieUseCase.getPopularMovies().cachedIn(viewModelScope)
            }
        }
    }

//    private fun getUpcomingMovies(genreId: Int?) {
//        movieUseCase.getUpcomingMoviesUseCase().onEach { result->
//            when(result){
//                is Resource.Success ->{
//                    if(genreId != null){
//                        result.data?.filter { it->
//                            it.genre_ids!!.contains(genreId)
//                        }.let { it2->
//                            _upcomingMoviesState.emit(
//                                HomeUiState(
//                                data = it2?: emptyList()
//                            )
//                            )
//                        }
//                    }
//
//                    else{
//                        result.data?.let { it2->
//                            _upcomingMoviesState.emit(
//                                HomeUiState(
//                                data = it2?: emptyList()
//                            )
//                            )
//                        }
//                    }
//
//                }
//
//                is Resource.Error -> {
//                    _upcomingMoviesState.emit(
//                        HomeUiState(
//                        error = result.message?: "Unexpected Error"
//                    )
//                    )
//                }
//
//                is Resource.Loading ->{
//                    _upcomingMoviesState.emit(HomeUiState(isLoading = true))
//                }
//
//            }
//        }.launchIn(viewModelScope)
//    }

}