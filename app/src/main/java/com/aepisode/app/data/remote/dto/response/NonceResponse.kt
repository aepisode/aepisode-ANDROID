package com.aepisode.app.data.remote.dto.response

import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable

@Serializable
data class NonceResponse(
    @SerialName("nonce")
    val nonce: String,
)
