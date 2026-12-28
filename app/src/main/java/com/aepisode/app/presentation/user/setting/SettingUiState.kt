package com.aepisode.app.presentation.user.setting

data class SettingUiState(
    val isLoading: Boolean = false,
)

sealed interface SettingUiEffect
