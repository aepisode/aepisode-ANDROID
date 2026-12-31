package com.aepisode.app.presentation.story.storycollection

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.tooling.preview.Preview
import androidx.hilt.lifecycle.viewmodel.compose.hiltViewModel
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.aepisode.app.core.designsystem.component.DebugNavigationButton
import com.aepisode.app.core.designsystem.component.DebugNavigationContent
import com.aepisode.app.core.designsystem.theme.AepisodeANDROIDTheme

@Composable
fun StoryCollectionRoute(
    onStoryClick: (String) -> Unit,
    modifier: Modifier = Modifier,
    viewModel: StoryCollectionViewModel = hiltViewModel(),
) {
    val uiState by viewModel.uiState.collectAsStateWithLifecycle()

    StoryCollectionScreen(
        uiState = uiState,
        onStoryClick = onStoryClick,
        modifier = modifier,
    )
}

@Composable
fun StoryCollectionScreen(
    uiState: StoryCollectionUiState,
    onStoryClick: (String) -> Unit,
    modifier: Modifier = Modifier,
) {
    Box(
        modifier =
            modifier
                .background(color = Color.White)
                .fillMaxSize(),
        contentAlignment = Alignment.Center,
    ) {
        if (uiState.isLoading) {
            CircularProgressIndicator()
        } else {
            DebugNavigationContent("동화 모음") {
                DebugNavigationButton("동화 재생") { onStoryClick("story-1") }
            }
        }
    }
}

@Preview
@Composable
private fun StoryCollectionScreenPreview() {
    AepisodeANDROIDTheme {
        StoryCollectionScreen(
            uiState = StoryCollectionUiState(),
            onStoryClick = {},
        )
    }
}
