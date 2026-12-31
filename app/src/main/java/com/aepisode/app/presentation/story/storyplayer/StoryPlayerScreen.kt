package com.aepisode.app.presentation.story.storyplayer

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

/**
 * 동화 감상 종료 시 대화 가이드와 동화 모음 중 이동할 화면을 결정합니다.
 *
 * @param storyId 재생할 동화의 식별자입니다.
 * @param onGuideClick 감상을 마친 후 해당 대화 가이드의 ID를 전달합니다.
 * @param onCollectionClick 추천 동화 감상을 마치고 동화 모음으로 이동합니다.
 * @param onBackClick 재생을 닫고 진입 화면으로 돌아갑니다.
 */
@Composable
fun StoryPlayerRoute(
    storyId: String,
    onGuideClick: (String) -> Unit,
    onCollectionClick: () -> Unit,
    onBackClick: () -> Unit,
    modifier: Modifier = Modifier,
    viewModel: StoryPlayerViewModel = hiltViewModel(),
) {
    val uiState by viewModel.uiState.collectAsStateWithLifecycle()

    StoryPlayerScreen(
        uiState = uiState,
        storyId = storyId,
        onGuideClick = onGuideClick,
        onCollectionClick = onCollectionClick,
        onBackClick = onBackClick,
        modifier = modifier,
    )
}

@Composable
fun StoryPlayerScreen(
    uiState: StoryPlayerUiState,
    storyId: String,
    onGuideClick: (String) -> Unit,
    onCollectionClick: () -> Unit,
    onBackClick: () -> Unit,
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
            DebugNavigationContent("동화 재생 · $storyId") {
                DebugNavigationButton("감상 완료 · 대화 가이드") { onGuideClick("guide-1") }
                DebugNavigationButton("추천 동화 모음으로", onCollectionClick)
                DebugNavigationButton("뒤로가기", onBackClick)
            }
        }
    }
}

@Preview
@Composable
private fun StoryPlayerScreenPreview() {
    AepisodeANDROIDTheme {
        StoryPlayerScreen(
            uiState = StoryPlayerUiState(),
            storyId = "preview",
            onGuideClick = {},
            onCollectionClick = {},
            onBackClick = {},
        )
    }
}
