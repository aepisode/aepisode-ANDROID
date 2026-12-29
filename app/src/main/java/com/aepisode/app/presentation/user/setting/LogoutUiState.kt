package com.aepisode.app.presentation.user.setting

data class LogoutUiState(
    val isLoading: Boolean = false,
)

sealed interface LogoutUiEffect
