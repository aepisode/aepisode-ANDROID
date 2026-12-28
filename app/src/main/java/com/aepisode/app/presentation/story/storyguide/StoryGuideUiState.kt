package com.aepisode.app.presentation.story.storyguide

data class StoryGuideUiState(
    val isLoading: Boolean = false,
)

sealed interface StoryGuideUiEffect
