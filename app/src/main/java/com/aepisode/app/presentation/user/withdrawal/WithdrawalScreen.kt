package com.aepisode.app.presentation.user.withdrawal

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
 * 회원 탈퇴 확인과 완료 상태를 관리합니다.
 *
 * @param onWithdrawalComplete 탈퇴 성공 후 완료 화면에서 로그인으로 이동할 때 호출합니다.
 * @param onBackClick 탈퇴 확정 전에 취소하고 설정으로 돌아갑니다.
 */
@Composable
fun WithdrawalRoute(
    onWithdrawalComplete: () -> Unit,
    onBackClick: () -> Unit,
    modifier: Modifier = Modifier,
    viewModel: WithdrawalViewModel = hiltViewModel(),
) {
    val uiState by viewModel.uiState.collectAsStateWithLifecycle()

    WithdrawalScreen(
        uiState = uiState,
        onWithdrawalComplete = onWithdrawalComplete,
        onBackClick = onBackClick,
        modifier = modifier,
    )
}

@Composable
fun WithdrawalScreen(
    uiState: WithdrawalUiState,
    onWithdrawalComplete: () -> Unit,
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
            DebugNavigationContent("회원탈퇴") {
                DebugNavigationButton("탈퇴 완료", onWithdrawalComplete)
                DebugNavigationButton("뒤로가기", onBackClick)
            }
        }
    }
}

@Preview
@Composable
private fun WithdrawalScreenPreview() {
    AepisodeANDROIDTheme {
        WithdrawalScreen(
            uiState = WithdrawalUiState(),
            onWithdrawalComplete = {},
            onBackClick = {},
        )
    }
}
