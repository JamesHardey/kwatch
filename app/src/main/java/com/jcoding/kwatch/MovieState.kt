package com.jcoding.kwatch

import com.jcoding.kwatch.data.dto.KwatchMovie

data class MovieState(
    val isLoading:Boolean=false,
    val data:List<KwatchMovie> = emptyList(),
    val error:String=""
)