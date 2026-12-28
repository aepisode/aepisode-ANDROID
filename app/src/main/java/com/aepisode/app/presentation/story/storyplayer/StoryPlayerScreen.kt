package com.aepisode.app.presentation.story.storyplayer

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
fun StoryPlayerRoute(
    modifier: Modifier = Modifier,
    viewModel: StoryPlayerViewModel = hiltViewModel(),
) {
    val uiState by viewModel.uiState.collectAsStateWithLifecycle()

    StoryPlayerScreen(
        uiState = uiState,
        modifier = modifier,
    )
}

@Composable
fun StoryPlayerScreen(
    uiState: StoryPlayerUiState,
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
            Text("동화 재생")
        }
    }
}

@Preview
@Composable
private fun StoryPlayerScreenPreview() {
    AepisodeANDROIDTheme {
        StoryPlayerScreen(
            uiState = StoryPlayerUiState(),
        )
    }
}
