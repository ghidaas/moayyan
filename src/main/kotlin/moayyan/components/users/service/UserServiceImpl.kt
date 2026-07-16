package org.example.moayyan.components.users.service

import org.example.moayyan.components.users.dto.UserResponseDTO
import org.example.moayyan.components.users.entity.UserEntity
import org.example.moayyan.components.users.repository.UserRepository
import org.example.moayyan.shared.exceptions.ForbiddenException
import org.springframework.stereotype.Service

@Service
class UserServiceImpl(val userRepository: UserRepository) : UserService {


    override fun findByEmail(email: String): UserEntity? {
        return userRepository.findByEmail(email)
    }

    override fun saveEntity(entity: UserEntity) {
        userRepository.save(entity)
    }

    override fun findById(id: Long): UserEntity? {
        return userRepository.findById(id)
            .orElseThrow { RuntimeException("User not found") }
    }

    override fun getAllUsers(currentUser: UserEntity): List<UserResponseDTO> {
        if (!currentUser.role.allowedToViewUsersAndClinics()) {
            throw ForbiddenException("Only super admins can view users")
        }
        return userRepository.findAll().map { UserResponseDTO(it.id, it.fullName, it.email, it.phone, it.role) }
    }

    override fun getUserById(id: Long, currentUser: UserEntity): UserResponseDTO {
        if (!currentUser.role.allowedToViewUsersAndClinics()) {
            throw ForbiddenException("Only super admins can view users")
        }

        val user = userRepository.findById(id)
            .orElseThrow { RuntimeException("User not found") }

        return UserResponseDTO(
            user.id,
            user.fullName,
            user.email,
            user.phone,
            user.role
        )
    }
}

