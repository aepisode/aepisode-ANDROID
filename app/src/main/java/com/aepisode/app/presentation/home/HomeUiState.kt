package com.aepisode.app.presentation.home

data class HomeUiState(
    val isLoading: Boolean = false,
)

sealed interface HomeUiEffect
