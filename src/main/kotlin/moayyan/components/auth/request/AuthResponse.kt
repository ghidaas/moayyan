package org.example.moayyan.components.auth.request

import org.example.moayyan.components.users.enums.UserRoleEnum

data class AuthResponse(
    val accessToken: String,
    val tokenType: String = "Bearer",
    val userId: Long,
    val email: String,
    val fullName: String,
    val role: UserRoleEnum
)