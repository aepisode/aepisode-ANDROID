package com.aepisode.app.presentation.story.storyguide

data class StoryGuideDetailUiState(
    val isLoading: Boolean = false,
)

sealed interface StoryGuideDetailUiEffect
