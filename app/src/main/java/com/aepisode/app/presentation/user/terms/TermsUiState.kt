package com.aepisode.app.presentation.user.terms

data class TermsUiState(
    val isLoading: Boolean = false,
)

sealed interface TermsUiEffect
