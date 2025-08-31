package com.jcoding.kwatch.paging

import android.util.Log
import androidx.paging.PagingSource
import androidx.paging.PagingState
import com.jcoding.kwatch.core.util.Constant
import com.jcoding.kwatch.data.dto.KwatchMovie
import com.jcoding.kwatch.data.remote.ApiService

class SimilarMovieSource(private val api: ApiService, private val movieId: Int) :
    PagingSource<Int, KwatchMovie>() {

    init {
        Log.d("SimilarSource", "SimilarMovieSource created with movieId: $movieId")
    }

    override fun getRefreshKey(state: PagingState<Int, KwatchMovie>): Int? {
        Log.d("SimilarSource", "getRefreshKey called")
        return state.anchorPosition
    }

    override suspend fun load(params: LoadParams<Int>): LoadResult<Int, KwatchMovie> {
        Log.d("SimilarSource", "load called with key: ${params.key}")
        return try {
            val nextPage = params.key ?: 1
            Log.d("SimilarSource", "Fetching page $nextPage for movie $movieId")

            val similarMovies = api.getSimilarMovies(
                movieId = movieId,
                page = nextPage,
                lang = "en-US",
                apiKey = Constant.KEY
            )

            Log.d("SimilarSource", "Received ${similarMovies.kwatchMovies.size} similar movies")

            LoadResult.Page(
                data = similarMovies.kwatchMovies,
                prevKey = if (nextPage == 1) null else nextPage - 1,
                nextKey = if (similarMovies.kwatchMovies.isEmpty()) null else similarMovies.page + 1
            )
        } catch (e: Exception) {
            Log.e("SimilarSource", "Error loading similar movies", e)
            LoadResult.Error(e)
        }
    }
}