package org.example.moayyan.components.users.dto

import org.example.moayyan.components.users.enums.UserRoleEnum

data class UserResponseDTO(
    val id: Long?,
    val fullName: String?,
    val email: String?,
    val phone: String?,
    val role: UserRoleEnum?
)