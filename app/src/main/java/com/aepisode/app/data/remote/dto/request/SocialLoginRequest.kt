package com.aepisode.app.data.remote.dto.request

import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable

@Serializable
data class SocialLoginRequest(
    @SerialName("provider")
    val provider: String,
    @SerialName("identityToken")
    val identityToken: String,
    @SerialName("nonce")
    val nonce: String,
)
