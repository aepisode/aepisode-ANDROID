package com.aepisode.app.presentation.splash

import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.hilt.lifecycle.viewmodel.compose.hiltViewModel
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.aepisode.app.core.designsystem.theme.AepisodeANDROIDTheme

/**
 * 앱 시작 시 인증 상태 확인 결과를 한 번 전달합니다.
 *
 * @param onSessionChecked 자동 로그인에 성공하면 true를 전달합니다. 인증 연동 전에는 로그인 화면으로 이동합니다.
 */
@Composable
fun SplashRoute(
    onSessionChecked: (Boolean) -> Unit,
    modifier: Modifier = Modifier,
    viewModel: SplashViewModel = hiltViewModel(),
) {
    val uiState by viewModel.uiState.collectAsStateWithLifecycle()

    // TODO: 자동 로그인 연동 시 실제 인증 결과를 전달합니다.
    LaunchedEffect(Unit) { onSessionChecked(false) }

    SplashScreen(
        uiState = uiState,
        modifier = modifier,
    )
}

@Composable
fun SplashScreen(
    uiState: SplashUiState,
    modifier: Modifier = Modifier,
) {
    Box(
        modifier = modifier.fillMaxSize(),
        contentAlignment = Alignment.Center,
    ) {
        if (uiState.isLoading) {
            CircularProgressIndicator()
        } else {
            Text("애피소드")
        }
    }
}

@Preview
@Composable
private fun SplashScreenPreview() {
    AepisodeANDROIDTheme {
        SplashScreen(
            uiState = SplashUiState(),
        )
    }
}
