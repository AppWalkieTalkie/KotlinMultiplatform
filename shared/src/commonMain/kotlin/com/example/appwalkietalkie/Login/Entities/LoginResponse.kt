package com.example.appwalkietalkie.Login.Entities

import kotlinx.serialization.Serializable

@Serializable
data class LoginResponse(
    val token: String
)
