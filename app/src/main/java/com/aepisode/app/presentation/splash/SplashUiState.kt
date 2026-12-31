package com.aepisode.app.presentation.splash

data class SplashUiState(
    val isLoading: Boolean = false,
)

sealed interface SplashUiEffect
