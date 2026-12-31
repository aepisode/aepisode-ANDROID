package com.aepisode.app.presentation.story.storycreation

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
 * 동화 제작이 완료되면 재생 또는 동화 모음으로 이동합니다.
 *
 * @param onPlayStoryClick 완성된 동화의 ID를 전달합니다. 닫은 재생 화면에서 제작 과정으로 돌아가지 않습니다.
 * @param onCollectionClick 제작 화면을 닫고 동화 모음을 엽니다.
 * @param onBackClick 작성 취소가 확정되면 진입 화면으로 돌아갑니다.
 */
@Composable
fun StoryCreationRoute(
    onPlayStoryClick: (String) -> Unit,
    onCollectionClick: () -> Unit,
    onBackClick: () -> Unit,
    modifier: Modifier = Modifier,
    viewModel: StoryCreationViewModel = hiltViewModel(),
) {
    val uiState by viewModel.uiState.collectAsStateWithLifecycle()

    StoryCreationScreen(
        uiState = uiState,
        onPlayStoryClick = onPlayStoryClick,
        onCollectionClick = onCollectionClick,
        onBackClick = onBackClick,
        modifier = modifier,
    )
}

@Composable
fun StoryCreationScreen(
    uiState: StoryCreationUiState,
    onPlayStoryClick: (String) -> Unit,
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
            DebugNavigationContent("동화 생성") {
                DebugNavigationButton("완성된 동화 보기") { onPlayStoryClick("created-1") }
                DebugNavigationButton("내 동화에서 보기", onCollectionClick)
                DebugNavigationButton("뒤로가기", onBackClick)
            }
        }
    }
}

@Preview
@Composable
private fun StoryCreationScreenPreview() {
    AepisodeANDROIDTheme {
        StoryCreationScreen(
            uiState = StoryCreationUiState(),
            onPlayStoryClick = {},
            onCollectionClick = {},
            onBackClick = {},
        )
    }
}
