package com.jcoding.kwatch.data.repository

import androidx.paging.PagingSource
import androidx.paging.PagingState
import com.jcoding.kwatch.core.util.Constant
import com.jcoding.kwatch.data.dto.KwatchMovie
import com.jcoding.kwatch.data.remote.ApiService
import retrofit2.HttpException
import java.io.IOException

class RecommendedMovieSource (private val api: ApiService) :
    PagingSource<Int, KwatchMovie>() {
    override fun getRefreshKey(state: PagingState<Int, KwatchMovie>): Int? = state.anchorPosition

    override suspend fun load(params: LoadParams<Int>): LoadResult<Int, KwatchMovie> {
        return try {
            val nextPage = params.key ?: 1
            val popularMovies = api.getPopularMovies(
                page = nextPage, lang = "en-US", apiKey = Constant.KEY
            )

            LoadResult.Page(
                data = popularMovies.kwatchMovies,
                prevKey = if (nextPage == 1) null else nextPage - 1,
                nextKey = if (popularMovies.kwatchMovies.isEmpty()) null
                else popularMovies.page + 1
            )
        } catch (e: IOException) {
            return LoadResult.Error(e)
        } catch (e: HttpException) {
            return LoadResult.Error(e)
        }
    }
}