package org.example.moayyan.components.auth.controller

import org.example.moayyan.components.auth.request.LoginRequest
import org.example.moayyan.components.auth.request.RegisterRequest
import org.example.moayyan.components.auth.service.AuthService
import org.example.moayyan.components.auth.service.AuthServiceImpl
import org.springframework.web.bind.annotation.PostMapping
import org.springframework.web.bind.annotation.RequestBody
import org.springframework.web.bind.annotation.RequestMapping
import org.springframework.web.bind.annotation.RestController

@RestController
@RequestMapping("/api/auth")
class AuthController(
    private val authService: AuthService
) {

    @PostMapping("/register")
    fun register(
        @RequestBody request: RegisterRequest
    ) = authService.register(request)

    @PostMapping("/login")
    fun login(
        @RequestBody request: LoginRequest
    ) = authService.login(request)
}
