package com.aepisode.app.presentation.user.starhistory

data class StarHistoryUiState(
    val isLoading: Boolean = false,
)

sealed interface StarHistoryUiEffect
