package com.aepisode.app.presentation.auth

data class LoginUiState(
    val isLoading: Boolean = false,
)

sealed interface LoginUiEffect
