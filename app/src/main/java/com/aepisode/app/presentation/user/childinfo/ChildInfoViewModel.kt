package com.aepisode.app.presentation.user.childinfo

import androidx.lifecycle.ViewModel
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import javax.inject.Inject

@HiltViewModel
class ChildInfoViewModel @Inject constructor() : ViewModel() {
    private val _uiState = MutableStateFlow(ChildInfoUiState())
    val uiState: StateFlow<ChildInfoUiState> = _uiState.asStateFlow()
}
