package com.aepisode.app.presentation.user.account

data class AccountUiState(
    val isLoading: Boolean = false,
)

sealed interface AccountUiEffect
