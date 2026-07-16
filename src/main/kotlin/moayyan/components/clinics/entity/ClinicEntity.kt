package org.example.moayyan.components.clinic.entity

import jakarta.persistence.Column
import jakarta.persistence.Entity
import jakarta.persistence.EnumType
import jakarta.persistence.Enumerated
import jakarta.persistence.FetchType
import jakarta.persistence.GeneratedValue
import jakarta.persistence.GenerationType
import jakarta.persistence.Id
import jakarta.persistence.JoinColumn
import jakarta.persistence.ManyToOne
import jakarta.persistence.OneToOne
import jakarta.persistence.PrePersist
import jakarta.persistence.Table
import java.util.Date
import moayyan.components.clinics.enums.ClinicStatusEnum
import org.example.moayyan.components.users.entity.UserEntity

@Entity
@Table(name = "clinics")
class ClinicEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    var id: Long? = null

    @Column(nullable = false)
    var name: String? = null

    @Column(nullable = false)
    var address: String? = null

    @Column(nullable = false)
    var phone: String? = null

    @Column(nullable = false)
    var latitude: Double? = null

    @Column(nullable = false)
    var longitude: Double? = null

    @Column(name = "status")
    @Enumerated(EnumType.STRING)
    var status: ClinicStatusEnum? = null

    @OneToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "admin_user_id")
    var adminUser: UserEntity? = null

    @Column(name = "created_at")
    var createdAt: Date? = null

    @PrePersist
    fun onCreate() {
        createdAt = Date()
    }
}
