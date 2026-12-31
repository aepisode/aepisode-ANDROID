package com.aepisode.app.presentation.story.storyguide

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
 * 가이드 목록과 감상 완료 흐름에서 공통으로 사용하는 상세 화면입니다.
 *
 * @param guideId 조회할 대화 가이드의 식별자입니다.
 * @param onBackClick 목록에서 진입했으면 목록으로, 감상 후 진입했으면 재생 이전 화면으로 돌아갑니다.
 */
@Composable
fun StoryGuideDetailRoute(
    guideId: String,
    onBackClick: () -> Unit,
    modifier: Modifier = Modifier,
    viewModel: StoryGuideDetailViewModel = hiltViewModel(),
) {
    val uiState by viewModel.uiState.collectAsStateWithLifecycle()

    StoryGuideDetailScreen(
        guideId = guideId,
        uiState = uiState,
        onBackClick = onBackClick,
        modifier = modifier,
    )
}

@Composable
fun StoryGuideDetailScreen(
    guideId: String,
    uiState: StoryGuideDetailUiState,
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
            DebugNavigationContent("함께 나눌 이야기 · $guideId") {
                DebugNavigationButton("뒤로가기", onBackClick)
            }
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
            onBackClick = {},
        )
    }
}
