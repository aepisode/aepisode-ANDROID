package com.aepisode.app.presentation.auth

import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.hilt.lifecycle.viewmodel.compose.hiltViewModel
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.aepisode.app.core.designsystem.component.DebugNavigationButton
import com.aepisode.app.core.designsystem.component.DebugNavigationContent
import com.aepisode.app.core.designsystem.theme.AepisodeANDROIDTheme

/**
 * 로그인 결과에 따라 홈 진입과 추가 정보 입력을 구분합니다.
 *
 * @param onLoginSuccess 기존 회원의 인증이 완료되면 호출합니다.
 * @param onSignUpRequired 신규 회원의 약관 동의와 아이 정보 입력이 필요하면 호출합니다.
 */
@Composable
fun LoginRoute(
    onLoginSuccess: () -> Unit,
    onSignUpRequired: () -> Unit,
    modifier: Modifier = Modifier,
    viewModel: LoginViewModel = hiltViewModel(),
) {
    val uiState by viewModel.uiState.collectAsStateWithLifecycle()

    LoginScreen(
        uiState = uiState,
        onLoginSuccess = onLoginSuccess,
        onSignUpRequired = onSignUpRequired,
        modifier = modifier,
    )
}

@Composable
fun LoginScreen(
    uiState: LoginUiState,
    onLoginSuccess: () -> Unit,
    onSignUpRequired: () -> Unit,
    modifier: Modifier = Modifier,
) {
    Box(
        modifier = modifier.fillMaxSize(),
        contentAlignment = Alignment.Center,
    ) {
        if (uiState.isLoading) {
            CircularProgressIndicator()
        } else {
            DebugNavigationContent("로그인") {
                DebugNavigationButton("테스트용 홈 진입", onLoginSuccess)
                DebugNavigationButton("신규 회원가입", onSignUpRequired)
            }
        }
    }
}

@Preview
@Composable
private fun AuthScreenPreview() {
    AepisodeANDROIDTheme {
        LoginScreen(
            uiState = LoginUiState(),
            onLoginSuccess = {},
            onSignUpRequired = {},
        )
    }
}
