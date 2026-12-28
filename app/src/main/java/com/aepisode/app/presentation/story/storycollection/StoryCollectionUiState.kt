package com.aepisode.app.presentation.story.storycollection

data class StoryCollectionUiState(
    val isLoading: Boolean = false,
)

sealed interface StoryCollectionUiEffect
