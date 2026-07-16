package org.example.moayyan.components.auth.request

import jakarta.validation.constraints.Email
import jakarta.validation.constraints.NotBlank
import jakarta.validation.constraints.Size
import org.example.moayyan.components.users.enums.UserRoleEnum

data class RegisterRequest(

    @field:Email(message = " The email address is invalid.")
    @field:NotBlank
    val email: String,

    @field:NotBlank
    @field:Size(min = 8, message = "Password must be at least 8 characters long.")
    val password: String,

    @field:NotBlank
    val fullName: String,

    @field:NotBlank
    val phone: String,

    @field:NotBlank
    val role: UserRoleEnum
)