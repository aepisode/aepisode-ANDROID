package com.aepisode.app.data.remote.dto.request

import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable

@Serializable
data class NonceRequest(
    @SerialName("provider")
    val provider: String,
)
