package com.aepisode.app.presentation.story.storyplayer

import androidx.lifecycle.ViewModel
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import javax.inject.Inject

@HiltViewModel
class StoryPlayerViewModel @Inject constructor() : ViewModel() {
    private val _uiState = MutableStateFlow(StoryPlayerUiState())
    val uiState: StateFlow<StoryPlayerUiState> = _uiState.asStateFlow()
}
