package com.aepisode.app.presentation.user.setting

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
 * 로그아웃 여부를 확인합니다.
 *
 * @param onLogoutComplete 실제 로그아웃 처리가 성공한 뒤에만 호출합니다. 모든 탭의 이동 기록을 초기화합니다.
 * @param onBackClick 로그아웃을 취소하고 설정으로 돌아갑니다.
 */
@Composable
fun LogoutRoute(
    onLogoutComplete: () -> Unit,
    onBackClick: () -> Unit,
    modifier: Modifier = Modifier,
    viewModel: LogoutViewModel = hiltViewModel(),
) {
    val uiState by viewModel.uiState.collectAsStateWithLifecycle()

    LogoutScreen(
        uiState = uiState,
        onLogoutComplete = onLogoutComplete,
        onBackClick = onBackClick,
        modifier = modifier,
    )
}

@Composable
fun LogoutScreen(
    uiState: LogoutUiState,
    onLogoutComplete: () -> Unit,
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
            DebugNavigationContent("로그아웃할까요?") {
                DebugNavigationButton("로그아웃 완료", onLogoutComplete)
                DebugNavigationButton("뒤로가기", onBackClick)
            }
        }
    }
}

@Preview
@Composable
private fun LogoutScreenPreview() {
    AepisodeANDROIDTheme {
        LogoutScreen(
            uiState = LogoutUiState(),
            onLogoutComplete = {},
            onBackClick = {},
        )
    }
}
