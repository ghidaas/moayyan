package org.example.moayyan.components.users.controller

import org.example.moayyan.components.auth.service.AuthService
import org.example.moayyan.components.users.dto.UserResponseDTO
import org.example.moayyan.components.users.service.UserService
import org.springframework.web.bind.annotation.GetMapping
import org.springframework.web.bind.annotation.PathVariable
import org.springframework.web.bind.annotation.RequestMapping
import org.springframework.web.bind.annotation.RestController

@RestController
@RequestMapping("/api/users")
class UserController(
    private val userService: UserService,
    private val authService: AuthService
) {

    @GetMapping
    fun getAllUsers(): List<UserResponseDTO?> {
        val currentUser = authService.getCurrentUser()
        return userService.getAllUsers(currentUser)
    }

    @GetMapping("/{id}")
    fun getUserById(
        @PathVariable id: Long
    ): UserResponseDTO? {
        val currentUser = authService.getCurrentUser()
        return userService.getUserById(id, currentUser)
    }
}