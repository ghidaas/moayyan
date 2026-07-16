package org.example.moayyan.components.users.service

import org.example.moayyan.components.users.dto.UserResponseDTO
import org.example.moayyan.components.users.entity.UserEntity

interface UserService {
    fun findByEmail(email: String): UserEntity?

    fun saveEntity(entity: UserEntity)

    fun findById(id: Long): UserEntity?

    fun getAllUsers(currentUser: UserEntity): List<UserResponseDTO>

    fun getUserById(id: Long, currentUser: UserEntity): UserResponseDTO
}