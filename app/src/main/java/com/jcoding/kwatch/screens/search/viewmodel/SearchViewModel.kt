package com.jcoding.kwatch.screens.search.viewmodel

import android.util.Log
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
import com.jcoding.kwatch.core.util.Resource
import com.jcoding.kwatch.data.dto.Genre
import com.jcoding.kwatch.data.dto.KwatchMovie
import com.jcoding.kwatch.domain.use_case.MovieUseCase
import com.jcoding.kwatch.screens.home.states.HomeUiState
import com.jcoding.kwatch.screens.search.state.SearchUiState
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.delay
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.collectLatest
import kotlinx.coroutines.flow.emptyFlow
import kotlinx.coroutines.flow.flow
import kotlinx.coroutines.flow.launchIn
import kotlinx.coroutines.flow.map
import kotlinx.coroutines.flow.onEach
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch
import javax.inject.Inject


@HiltViewModel
class SearchViewModel @Inject constructor(
    private val movieUseCase: MovieUseCase
) : ViewModel() {

    private val _searchedListState = MutableStateFlow(SearchUiState())
    val searchListSate: StateFlow<SearchUiState> = _searchedListState

    private val _searchMovies = MutableStateFlow<PagingData<KwatchMovie>>(PagingData.empty())
    val searchMovies: StateFlow<PagingData<KwatchMovie>> = _searchMovies


    private val _movieGenres = mutableStateListOf(Genre(null,"All"))
    val movieGenres: SnapshotStateList<Genre> = _movieGenres

    var selectedGenre: MutableState<Genre> = mutableStateOf(Genre(null, "All"))

    private val _searchText = MutableStateFlow("")
    val searchText: StateFlow<String> = _searchText.asStateFlow()


    init{
        getMoviesGenre()
    }

    fun changeSearchText(text: String){
        _searchText.value = text
        searchItem(genreId = selectedGenre.value.id)
    }

    private fun getMoviesGenre(){
        val defaultGenre = Genre(null, "All")
        movieUseCase.getMoviesGenresUseCase().onEach { result->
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

                else -> {}
            }
        }.launchIn(viewModelScope)
    }

    fun refreshAll(genreId: Int? = selectedGenre.value.id){
        if(_movieGenres.size == 1) {
            getMoviesGenre()
        }

        if(genreId == null){
            selectedGenre.value = Genre(null, "All")
        }

        searchItem(genreId)
    }


    fun searchItem(genreId: Int? = null, buttonClicked: Boolean = false) {
        viewModelScope.launch {
            if (!buttonClicked) {
                delay(400) // Debounce for 400ms when not triggered by button click
            }

            _searchedListState.update { it.copy(isLoading = true) }
            Log.d("SearchViewModel", "Searching with query: ${_searchText.value}")

            try {
                if (_searchText.value.isBlank()) {
                    _searchMovies.value = PagingData.empty()
                    _searchedListState.update { it.copy(isLoading = false, error = "") }
                    return@launch
                }

                val searchFlow = movieUseCase.getSearchMovieUseCase(_searchText.value)

                val filteredFlow = if (genreId != null) {
                    searchFlow.map { pagingData ->
                        pagingData.filter { movie ->
                            movie.genre_ids.contains(genreId)
                        }
                    }
                } else {
                    searchFlow
                }

                filteredFlow.cachedIn(viewModelScope).collect { pagingData ->
                    _searchMovies.value = pagingData
                    _searchedListState.update { it.copy(isLoading = false, error = "") }
                }
            } catch (e: Exception) {
                Log.e("SearchViewModel", "Error during search: ${e.message}", e)
                _searchedListState.update {
                    it.copy(
                        isLoading = false,
                        error = e.message ?: "An unexpected error occurred"
                    )
                }
                _searchMovies.value = PagingData.empty()
            }
        }
    }}


