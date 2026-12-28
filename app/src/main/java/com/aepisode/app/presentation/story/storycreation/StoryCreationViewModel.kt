package com.aepisode.app.presentation.story.storycreation

import androidx.lifecycle.ViewModel
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import javax.inject.Inject

@HiltViewModel
class StoryCreationViewModel @Inject constructor() : ViewModel() {
    private val _uiState = MutableStateFlow(StoryCreationUiState())
    val uiState: StateFlow<StoryCreationUiState> = _uiState.asStateFlow()
}
