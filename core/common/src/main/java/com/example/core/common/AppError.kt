package com.example.core.common

sealed interface AppError {
    data object NetworkUnavailable : AppError
    data class Http(val code: Int, val message: String?) : AppError
    data class Business(val code: String, val message: String) : AppError
    data class Unknown(val throwable: Throwable) : AppError
}

