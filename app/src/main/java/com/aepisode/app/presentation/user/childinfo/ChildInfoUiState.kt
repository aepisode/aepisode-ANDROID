package com.aepisode.app.presentation.user.childinfo

data class ChildInfoUiState(
    val isLoading: Boolean = false,
)

sealed interface ChildInfoUiEffect
