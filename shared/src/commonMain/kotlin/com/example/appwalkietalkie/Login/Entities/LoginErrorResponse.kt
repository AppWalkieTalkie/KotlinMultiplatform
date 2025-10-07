package com.example.appwalkietalkie.Login.Entities

import kotlinx.serialization.Serializable

@Serializable
data class LoginErrorResponse(
    val error: String
)
