package com.aepisode.app.core.network

import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable

/** 모든 API가 공통으로 사용하는 응답 형식입니다. */
@Serializable
data class BaseResponse<T>(
    @SerialName("success")
    val isSuccess: Boolean,
    @SerialName("data")
    val data: T?,
    @SerialName("error")
    val error: ErrorResponse?,
)

@Serializable
data class ErrorResponse(
    @SerialName("code")
    val code: String,
    @SerialName("message")
    val message: String,
    @SerialName("errorMessage")
    val errorMessage: String?,
)
