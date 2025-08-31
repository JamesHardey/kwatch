package com.jcoding.kwatch.paging

import android.util.Log
import androidx.paging.PagingSource
import androidx.paging.PagingState
import com.jcoding.kwatch.core.util.Constant
import com.jcoding.kwatch.data.dto.KwatchMovie
import com.jcoding.kwatch.data.remote.ApiService
import retrofit2.HttpException
import java.io.IOException


class SearchMovieSource (private val api: ApiService, private val query: String) :
    PagingSource<Int, KwatchMovie>() {

    override fun getRefreshKey(state: PagingState<Int, KwatchMovie>): Int? = state.anchorPosition

    override suspend fun load(params: LoadParams<Int>): LoadResult<Int, KwatchMovie> {
        return try {
            val nextPage = params.key ?: 1
            val upcomingMovies = api.searchMovie(
                page = nextPage,
                lang = "en-US",
                apiKey = Constant.KEY,
                includeAdult = false,
                query = query
            )


            LoadResult.Page(
                data = upcomingMovies.kwatchMovies,
                prevKey = if (nextPage == 1) null else nextPage - 1,
                nextKey = if (upcomingMovies.kwatchMovies.isEmpty()) null else upcomingMovies.page + 1
            )
        } catch (e: IOException) {
            return LoadResult.Error(e)
        } catch (e: HttpException) {
            return LoadResult.Error(e)
        }
    }
}