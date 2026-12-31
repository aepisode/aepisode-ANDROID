package com.aepisode.app.presentation.user.setting

import androidx.lifecycle.ViewModel
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import javax.inject.Inject

@HiltViewModel
class LogoutViewModel
    @Inject
    constructor() : ViewModel() {
        private val _uiState = MutableStateFlow(LogoutUiState())
        val uiState: StateFlow<LogoutUiState> = _uiState.asStateFlow()
    }
