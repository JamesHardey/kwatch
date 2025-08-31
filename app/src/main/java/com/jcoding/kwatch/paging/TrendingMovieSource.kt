package com.jcoding.kwatch.paging

import androidx.paging.PagingSource
import androidx.paging.PagingState
import com.jcoding.kwatch.core.util.Constant
import com.jcoding.kwatch.data.dto.KwatchMovie
import com.jcoding.kwatch.data.remote.ApiService
import retrofit2.HttpException
import java.io.IOException

class TrendingMovieSource(private val api: ApiService) :
    PagingSource<Int, KwatchMovie>() {
    override fun getRefreshKey(state: PagingState<Int, KwatchMovie>): Int? = state.anchorPosition

    override suspend fun load(params: LoadParams<Int>): LoadResult<Int, KwatchMovie> {
        return try {
            val nextPage = params.key ?: 1
            val trendingMovies = api.getTrendingMovies(
                page = nextPage, apiKey = Constant.KEY
            )


            LoadResult.Page(
                data = trendingMovies.kwatchMovies,
                prevKey = if (nextPage == 1) null else nextPage - 1,
                nextKey = if (trendingMovies.kwatchMovies.isEmpty()) null else trendingMovies.page + 1
            )
        } catch (e: IOException) {
            return LoadResult.Error(e)
        } catch (e: HttpException) {
            return LoadResult.Error(e)
        }
    }
}