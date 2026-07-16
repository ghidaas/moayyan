package org.example.moayyan.components.auth.service

import org.apache.coyote.BadRequestException
import org.example.moayyan.components.auth.request.AuthResponse
import org.example.moayyan.components.auth.request.LoginRequest
import org.example.moayyan.components.auth.request.RegisterRequest
import org.example.moayyan.components.users.entity.UserEntity
import org.example.moayyan.components.users.service.UserService
import org.example.moayyan.shared.exceptions.ForbiddenException
import org.example.moayyan.shared.exceptions.UnauthorizedException
import org.example.moayyan.shared.service.JwtService
import org.springframework.beans.factory.annotation.Autowired
import org.springframework.security.core.context.SecurityContextHolder
import org.springframework.stereotype.Service
import org.springframework.security.crypto.password.PasswordEncoder

@Service
class AuthServiceImpl() : AuthService {
    @Autowired
    private lateinit var userService: UserService

    @Autowired
    private lateinit var passwordEncoder: PasswordEncoder

    @Autowired
    private lateinit var jwtService: JwtService

    override fun register(request: RegisterRequest): String {

        if (userService.findByEmail(request.email) != null) {
            throw ForbiddenException("Email already exists")
        }

        val user = UserEntity()
        user.fullName = request.fullName
        user.email = request.email
        user.passwordHash = passwordEncoder.encode(request.password)
        user.role = request.role
        user.phone = request.phone

        userService.saveEntity(user)

        return "User registered successfully"

    }

    override fun login(request: LoginRequest): AuthResponse {

        val user = userService.findByEmail(request.email)
            ?: throw UnauthorizedException("Invalid email or password")

        if (!passwordEncoder.matches(request.password, user.passwordHash)) {
            throw UnauthorizedException("Invalid email or password")
        }

        val token = jwtService.generateToken(user)

        return AuthResponse(
            accessToken = token,
            userId = user.id!!,
            email = user.email!!,
            fullName = user.fullName!!,
            role = user.role
        )
    }

    override fun getCurrentUser(): UserEntity {

        val email = (SecurityContextHolder
            .getContext()
            .authentication
            .principal as UserEntity).email

        return userService.findByEmail(email!!)
            ?: throw UnauthorizedException("User not found")
    }
}
