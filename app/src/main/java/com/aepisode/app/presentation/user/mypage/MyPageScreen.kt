package com.aepisode.app.presentation.user.mypage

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
fun MyPageRoute(
    onAccountClick: () -> Unit,
    onChildInfoClick: () -> Unit,
    onStarHistoryClick: () -> Unit,
    onStoryGuideClick: () -> Unit,
    onSettingClick: () -> Unit,
    modifier: Modifier = Modifier,
    viewModel: MyPageViewModel = hiltViewModel(),
) {
    val uiState by viewModel.uiState.collectAsStateWithLifecycle()

    MyPageScreen(
        uiState = uiState,
        onAccountClick = onAccountClick,
        onChildInfoClick = onChildInfoClick,
        onStarHistoryClick = onStarHistoryClick,
        onStoryGuideClick = onStoryGuideClick,
        onSettingClick = onSettingClick,
        modifier = modifier,
    )
}

@Composable
fun MyPageScreen(
    uiState: MyPageUiState,
    onAccountClick: () -> Unit,
    onChildInfoClick: () -> Unit,
    onStarHistoryClick: () -> Unit,
    onStoryGuideClick: () -> Unit,
    onSettingClick: () -> Unit,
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
            DebugNavigationContent("마이페이지") {
                DebugNavigationButton("계정 정보", onAccountClick)
                DebugNavigationButton("아이 정보 관리", onChildInfoClick)
                DebugNavigationButton("별 사용 내역", onStarHistoryClick)
                DebugNavigationButton("함께 나눌 이야기", onStoryGuideClick)
                DebugNavigationButton("설정", onSettingClick)
            }
        }
    }
}

@Preview
@Composable
private fun MyPageScreenPreview() {
    AepisodeANDROIDTheme {
        MyPageScreen(
            uiState = MyPageUiState(),
            onAccountClick = {},
            onChildInfoClick = {},
            onStarHistoryClick = {},
            onStoryGuideClick = {},
            onSettingClick = {},
        )
    }
}
