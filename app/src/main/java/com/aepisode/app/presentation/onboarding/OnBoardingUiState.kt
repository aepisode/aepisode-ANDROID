package com.aepisode.app.presentation.onboarding

data class OnboardingUiState(
    val isLoading: Boolean = false,
)

sealed interface OnboardingUiEffect
