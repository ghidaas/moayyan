package org.example.moayyan.components.clinic.repository

import org.example.moayyan.components.clinic.entity.ClinicEntity
import org.springframework.data.jpa.repository.JpaRepository

interface ClinicRepository : JpaRepository<ClinicEntity, Long> {
    fun findByAdminUserId(
        adminUserId: Long
    ): ClinicEntity?

}
