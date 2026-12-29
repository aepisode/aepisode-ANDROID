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

@Composable
fun SettingRoute(
    onTermsClick: () -> Unit,
    onLogoutClick: () -> Unit,
    onWithdrawalClick: () -> Unit,
    onBackClick: () -> Unit,
    modifier: Modifier = Modifier,
    viewModel: SettingViewModel = hiltViewModel(),
) {
    val uiState by viewModel.uiState.collectAsStateWithLifecycle()

    SettingScreen(
        uiState = uiState,
        onTermsClick = onTermsClick,
        onLogoutClick = onLogoutClick,
        onWithdrawalClick = onWithdrawalClick,
        onBackClick = onBackClick,
        modifier = modifier,
    )
}

@Composable
fun SettingScreen(
    uiState: SettingUiState,
    onTermsClick: () -> Unit,
    onLogoutClick: () -> Unit,
    onWithdrawalClick: () -> Unit,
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
            DebugNavigationContent("설정") {
                DebugNavigationButton("약관 및 동의", onTermsClick)
                DebugNavigationButton("로그아웃", onLogoutClick)
                DebugNavigationButton("회원 탈퇴", onWithdrawalClick)
                DebugNavigationButton("뒤로가기", onBackClick)
            }
        }
    }
}

@Preview
@Composable
private fun SettingScreenPreview() {
    AepisodeANDROIDTheme {
        SettingScreen(
            uiState = SettingUiState(),
            onTermsClick = {},
            onLogoutClick = {},
            onWithdrawalClick = {},
            onBackClick = {},
        )
    }
}
