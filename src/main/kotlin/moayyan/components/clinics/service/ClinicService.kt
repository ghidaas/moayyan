package org.example.moayyan.components.clinic.service

import moayyan.components.clinics.request.ClinicResponse
import moayyan.components.clinics.request.CreateClinicRequest
import org.example.moayyan.components.clinic.entity.ClinicEntity

interface ClinicService {

    fun createClinic(
        request: CreateClinicRequest
    ): ClinicResponse

    fun getClinicById(
        id: Long
    ): ClinicResponse

    fun getAllClinics(): List<ClinicResponse>

    fun getByAdminUserId(
        adminUserId: Long
    ): ClinicEntity

    fun updateMyClinicStatus(
        status: String
    ): String

}