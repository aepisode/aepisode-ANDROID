package com.aepisode.app.presentation.story.storycreation

data class StoryCreationUiState(
    val isLoading: Boolean = false,
)

sealed interface StoryCreationUiEffect
