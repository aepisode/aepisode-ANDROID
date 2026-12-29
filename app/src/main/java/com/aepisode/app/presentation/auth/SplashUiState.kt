package com.aepisode.app.presentation.auth

data class SplashUiState(
    val isLoading: Boolean = false,
)

sealed interface SplashUiEffect
