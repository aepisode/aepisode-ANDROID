package com.aepisode.app.data.repository

import com.aepisode.app.core.common.util.suspendRunCatching
import com.aepisode.app.core.datastore.TokenDataStore
import com.aepisode.app.data.remote.dto.request.NonceRequest
import com.aepisode.app.data.remote.dto.request.SocialLoginRequest
import com.aepisode.app.data.remote.service.AuthService
import com.aepisode.app.domain.repository.AuthRepository
import com.aepisode.app.domain.type.OnboardingStep
import javax.inject.Inject

class AuthRepositoryImpl @Inject constructor(
    private val authService: AuthService,
    private val tokenDataStore: TokenDataStore,
) : AuthRepository {
    override suspend fun issueGoogleNonce(): Result<String> =
        suspendRunCatching {
            val response = authService.issueNonce(NonceRequest(provider = PROVIDER_GOOGLE))
            checkNotNull(response.data) { "nonce 응답에 data가 없습니다." }.nonce
        }

    override suspend fun loginWithGoogle(
        idToken: String,
        nonce: String,
    ): Result<OnboardingStep> =
        suspendRunCatching {
            val response = authService.socialLogin(
                SocialLoginRequest(
                    provider = PROVIDER_GOOGLE,
                    identityToken = idToken,
                    nonce = nonce,
                ),
            )
            val loginData = checkNotNull(response.data) { "로그인 응답에 data가 없습니다." }
            // TODO: 서버가 onboardingStep을 제공하면 isNewUser 분기 제거
            val onboardingStep = loginData.onboardingStep?.let { OnboardingStep.valueOf(it) }
                ?: if (loginData.isNewUser) OnboardingStep.TERMS else OnboardingStep.DONE

            tokenDataStore.saveTokens(
                accessToken = loginData.accessToken,
                refreshToken = loginData.refreshToken,
            )
            onboardingStep
        }

    private companion object {
        const val PROVIDER_GOOGLE = "GOOGLE"
    }
}
