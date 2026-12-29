package com.aepisode.app.presentation.story.storyguide

import androidx.lifecycle.ViewModel
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import javax.inject.Inject

@HiltViewModel
class StoryGuideDetailViewModel
    @Inject
    constructor() : ViewModel() {
        private val _uiState = MutableStateFlow(StoryGuideDetailUiState())
        val uiState: StateFlow<StoryGuideDetailUiState> = _uiState.asStateFlow()
    }
