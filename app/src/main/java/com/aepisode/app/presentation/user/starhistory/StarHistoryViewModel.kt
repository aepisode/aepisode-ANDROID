package com.aepisode.app.presentation.user.starhistory

import androidx.lifecycle.ViewModel
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import javax.inject.Inject

@HiltViewModel
class StarHistoryViewModel @Inject constructor() : ViewModel() {
    private val _uiState = MutableStateFlow(StarHistoryUiState())
    val uiState: StateFlow<StarHistoryUiState> = _uiState.asStateFlow()
}
