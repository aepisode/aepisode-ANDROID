package com.aepisode.app.presentation.story.storyguide

import androidx.lifecycle.ViewModel
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import javax.inject.Inject

@HiltViewModel
class StoryGuideViewModel @Inject constructor() : ViewModel() {
    private val _uiState = MutableStateFlow(StoryGuideUiState())
    val uiState: StateFlow<StoryGuideUiState> = _uiState.asStateFlow()
}
