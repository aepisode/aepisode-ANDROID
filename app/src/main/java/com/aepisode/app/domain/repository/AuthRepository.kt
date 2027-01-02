package com.aepisode.app.domain.repository

import com.aepisode.app.domain.type.OnboardingStep

interface AuthRepository {
    /** 구글 로그인 요청에 사용할 일회용 nonce를 발급받습니다. */
    suspend fun issueGoogleNonce(): Result<String>

    /** 구글 계정으로 로그인하고 토큰을 저장한 뒤, 남은 가입 단계를 반환합니다. */
    suspend fun loginWithGoogle(
        idToken: String,
        nonce: String,
    ): Result<OnboardingStep>
}
