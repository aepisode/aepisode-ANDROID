package com.aepisode.app.presentation.user.mypage

data class MyPageUiState(
    val isLoading: Boolean = false,
)

sealed interface MyPageUiEffect
