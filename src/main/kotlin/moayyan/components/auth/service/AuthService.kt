package org.example.moayyan.components.auth.service

import org.example.moayyan.components.auth.request.AuthResponse
import org.example.moayyan.components.auth.request.LoginRequest
import org.example.moayyan.components.auth.request.RegisterRequest
import org.example.moayyan.components.users.entity.UserEntity

interface AuthService {
    fun register(request: RegisterRequest): String
    fun login(request: LoginRequest): AuthResponse
    fun getCurrentUser(): UserEntity
}