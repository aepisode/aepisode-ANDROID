package com.aepisode.app.data.remote.service

import com.aepisode.app.core.network.BaseResponse
import com.aepisode.app.data.remote.dto.request.NonceRequest
import com.aepisode.app.data.remote.dto.request.SocialLoginRequest
import com.aepisode.app.data.remote.dto.response.NonceResponse
import com.aepisode.app.data.remote.dto.response.SocialLoginResponse
import retrofit2.http.Body
import retrofit2.http.POST

interface AuthService {
    @POST("api/v1/auth/social/nonce")
    suspend fun issueNonce(
        @Body request: NonceRequest,
    ): BaseResponse<NonceResponse>

    @POST("api/v1/auth/social/login")
    suspend fun socialLogin(
        @Body request: SocialLoginRequest,
    ): BaseResponse<SocialLoginResponse>
}
