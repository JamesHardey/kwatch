package com.jcoding.kwatch.core.util

sealed class Resource<T>(val data: T? = null, val message: String? = null) {
    class Loading<Nothing>() : Resource<Nothing>()
    class Error<Nothing>(message: String) : Resource<Nothing>(message = message)
    class Success<T>(data: T?) : Resource<T>(data = data)

}