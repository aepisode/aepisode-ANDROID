package com.aepisode.app.presentation.story.storycollection

import androidx.lifecycle.ViewModel
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import javax.inject.Inject

@HiltViewModel
class StoryCollectionViewModel @Inject constructor() : ViewModel() {
    private val _uiState = MutableStateFlow(StoryCollectionUiState())
    val uiState: StateFlow<StoryCollectionUiState> = _uiState.asStateFlow()
}
