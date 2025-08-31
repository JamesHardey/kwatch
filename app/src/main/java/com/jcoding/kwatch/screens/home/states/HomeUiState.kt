package com.jcoding.kwatch.screens.home.states

import androidx.paging.PagingData
import com.jcoding.kwatch.data.dto.KwatchMovie
import com.jcoding.kwatch.domain.datastore.DomainUser
import com.jcoding.kwatch.screens.sign_up.state.User

data class HomeUiState(
    val isLoading:Boolean=false,
    val data:PagingData<KwatchMovie> = PagingData.empty(),
    val error:String=""
)

data class UserState(
    val user: User? = null
)

//data class AllMovieFetchingState(
//
//)


