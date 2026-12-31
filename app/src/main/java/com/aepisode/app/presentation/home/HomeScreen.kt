package com.aepisode.app.presentation.home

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
fun HomeRoute(
    onStoryCollectionClick: () -> Unit,
    onStoryClick: (String) -> Unit,
    modifier: Modifier = Modifier,
    viewModel: HomeViewModel = hiltViewModel(),
) {
    val uiState by viewModel.uiState.collectAsStateWithLifecycle()

    HomeScreen(
        uiState = uiState,
        onStoryCollectionClick = onStoryCollectionClick,
        onStoryClick = onStoryClick,
        modifier = modifier,
    )
}

@Composable
fun HomeScreen(
    uiState: HomeUiState,
    onStoryCollectionClick: () -> Unit,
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
            DebugNavigationContent("홈") {
                DebugNavigationButton("동화 더보기", onStoryCollectionClick)
                DebugNavigationButton("동화 재생") { onStoryClick("story-1") }
            }
        }
    }
}

@Preview
@Composable
private fun HomeScreenPreview() {
    AepisodeANDROIDTheme {
        HomeScreen(
            uiState = HomeUiState(),
            onStoryCollectionClick = {},
            onStoryClick = {},
        )
    }
}
