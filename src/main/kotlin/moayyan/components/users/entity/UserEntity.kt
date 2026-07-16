package org.example.moayyan.components.users.entity

import jakarta.persistence.Column
import jakarta.persistence.Entity
import jakarta.persistence.EnumType
import jakarta.persistence.Enumerated
import jakarta.persistence.GeneratedValue
import jakarta.persistence.GenerationType
import jakarta.persistence.Id
import jakarta.persistence.PrePersist
import jakarta.persistence.PreUpdate
import jakarta.persistence.Table
import java.util.Date
import java.util.UUID
import org.example.moayyan.components.users.enums.UserRoleEnum


@Entity
@Table(name = "users")
class UserEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id", unique = true, nullable = false, updatable = false)
    val id: Long? = null

    @Column(name = "email", nullable = false, unique = true)
    var email: String? = null

    @Column(name = "password_hash")
    var passwordHash: String? = null

    @Column(name = "full_name", nullable = false)
    var fullName: String? = null

    @Column(name = "phone", nullable = false)
    var phone: String? = null

    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    var role: UserRoleEnum = UserRoleEnum.USER

    @Column(name = "created_at")
    var createdAt: Date? = null

    @Column(name = "updated_at")
    var updatedAt: Date? = null

    @PrePersist
    fun onCreate() {
        updatedAt = Date()
        createdAt = updatedAt
    }

    @PreUpdate
    fun onUpdate() {
        updatedAt = Date()
    }

}
