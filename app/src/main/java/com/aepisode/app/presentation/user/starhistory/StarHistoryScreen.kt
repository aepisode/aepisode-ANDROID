package com.aepisode.app.presentation.user.starhistory

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.tooling.preview.Preview
import androidx.hilt.lifecycle.viewmodel.compose.hiltViewModel
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.aepisode.app.core.designsystem.theme.AepisodeANDROIDTheme

@Composable
fun StarHistoryRoute(
    modifier: Modifier = Modifier,
    viewModel: StarHistoryViewModel = hiltViewModel(),
) {
    val uiState by viewModel.uiState.collectAsStateWithLifecycle()

    StarHistoryScreen(
        uiState = uiState,
        modifier = modifier,
    )
}

@Composable
fun StarHistoryScreen(
    uiState: StarHistoryUiState,
    modifier: Modifier = Modifier,
) {
    Box(
        modifier = modifier
            .background(color = Color.White)
            .fillMaxSize(),
        contentAlignment = Alignment.Center,
    ) {
        if (uiState.isLoading) {
            CircularProgressIndicator()
        } else {
            Text("별 사용 내역")
        }
    }
}

@Preview
@Composable
private fun StarHistoryScreenPreview() {
    AepisodeANDROIDTheme {
        StarHistoryScreen(
            uiState = StarHistoryUiState(),
        )
    }
}
