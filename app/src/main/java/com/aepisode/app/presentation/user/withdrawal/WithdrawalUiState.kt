package com.aepisode.app.presentation.user.withdrawal

data class WithdrawalUiState(
    val isLoading: Boolean = false,
)

sealed interface WithdrawalUiEffect
