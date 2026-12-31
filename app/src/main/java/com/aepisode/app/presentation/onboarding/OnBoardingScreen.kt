package com.aepisode.app.presentation.onboarding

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
 * 가입 완료 시 인증 기록을 정리하고, 취소하면 로그인 화면으로 돌아갑니다.
 *
 * @param onSignUpComplete 모든 가입 단계가 성공한 뒤 호출합니다.
 * @param onBackClick 온보딩 내부에서 이전 단계로 돌아갈 수 없을 때 호출합니다.
 */
@Composable
fun OnboardingRoute(
    onSignUpComplete: () -> Unit,
    onBackClick: () -> Unit,
    modifier: Modifier = Modifier,
    viewModel: OnboardingViewModel = hiltViewModel(),
) {
    val uiState by viewModel.uiState.collectAsStateWithLifecycle()

    OnboardingScreen(
        uiState = uiState,
        onSignUpComplete = onSignUpComplete,
        onBackClick = onBackClick,
        modifier = modifier,
    )
}

@Composable
fun OnboardingScreen(
    uiState: OnboardingUiState,
    onSignUpComplete: () -> Unit,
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
            DebugNavigationContent("온보딩") {
                DebugNavigationButton("회원가입 완료", onSignUpComplete)
                DebugNavigationButton("뒤로가기", onBackClick)
            }
        }
    }
}

@Preview
@Composable
private fun OnboardingScreenPreview() {
    AepisodeANDROIDTheme {
        OnboardingScreen(
            uiState = OnboardingUiState(),
            onSignUpComplete = {},
            onBackClick = {},
        )
    }
}
