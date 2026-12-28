package com.aepisode.app.presentation.story.storyplayer

data class StoryPlayerUiState(
    val isLoading: Boolean = false,
)

sealed interface StoryPlayerUiEffect
