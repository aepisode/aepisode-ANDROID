package com.aepisode.app.domain.repository

import com.aepisode.app.domain.type.OnboardingStep

interface AuthRepository {
    /** 구글 계정으로 로그인하고 토큰을 저장한 뒤, 남은 가입 단계를 반환합니다. */
    suspend fun loginWithGoogle(idToken: String): Result<OnboardingStep>
}
