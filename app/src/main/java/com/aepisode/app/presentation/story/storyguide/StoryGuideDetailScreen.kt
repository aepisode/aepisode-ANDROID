package com.aepisode.app.presentation.story.storyguide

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
fun StoryGuideDetailRoute(
    guideId: String,
    modifier: Modifier = Modifier,
    viewModel: StoryGuideDetailViewModel = hiltViewModel(),
) {
    val uiState by viewModel.uiState.collectAsStateWithLifecycle()

    StoryGuideDetailScreen(
        guideId = guideId,
        uiState = uiState,
        modifier = modifier,
    )
}

@Composable
fun StoryGuideDetailScreen(
    guideId: String,
    uiState: StoryGuideDetailUiState,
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
            Text("함께 나눌 이야기 · $guideId")
        }
    }
}

@Preview
@Composable
private fun StoryGuideDetailScreenPreview() {
    AepisodeANDROIDTheme {
        StoryGuideDetailScreen(
            guideId = "preview",
            uiState = StoryGuideDetailUiState(),
        )
    }
}
