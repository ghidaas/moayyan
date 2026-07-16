package org.example.moayyan.shared.filter

import jakarta.servlet.FilterChain
import jakarta.servlet.http.HttpServletRequest
import jakarta.servlet.http.HttpServletResponse
import org.example.moayyan.components.users.service.UserService
import org.example.moayyan.shared.service.JwtService
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken
import org.springframework.security.core.authority.SimpleGrantedAuthority
import org.springframework.security.core.context.SecurityContextHolder
import org.springframework.security.web.authentication.WebAuthenticationDetailsSource
import org.springframework.stereotype.Component
import org.springframework.web.filter.OncePerRequestFilter

@Component
class JwtAuthenticationFilter(
    private val jwtService: JwtService,
    private val userService: UserService
) : OncePerRequestFilter() {

    override fun doFilterInternal(
        request: HttpServletRequest,
        response: HttpServletResponse,
        filterChain: FilterChain
    ) {
        println("Filter entered")

        val authHeader = request.getHeader("Authorization")

        if (authHeader == null || !authHeader.startsWith("Bearer ")) {
            filterChain.doFilter(request, response)
            return
        }

        val token = authHeader.substring(7)

        val email = jwtService.extractUsername(token)
        println("Email: $email")

        if (SecurityContextHolder.getContext().authentication == null) {

            val user = userService.findByEmail(email)
            println("User: $user")
            if (user != null && jwtService.validateToken(token, user)) {

                val authentication = UsernamePasswordAuthenticationToken(
                    user,
                    null,
                    listOf(SimpleGrantedAuthority("ROLE_${user.role.name}"))
                )

                authentication.details =
                    WebAuthenticationDetailsSource()
                        .buildDetails(request)

                SecurityContextHolder
                    .getContext()
                    .authentication = authentication
            }
        }
        filterChain.doFilter(request, response)
        println("Authentication: ${SecurityContextHolder.getContext().authentication}")
    }
}
