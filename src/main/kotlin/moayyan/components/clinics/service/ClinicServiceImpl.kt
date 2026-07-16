package org.example.moayyan.components.clinic.service

import moayyan.components.clinics.enums.ClinicStatusEnum
import moayyan.components.clinics.request.ClinicResponse
import moayyan.components.clinics.request.CreateClinicRequest
import org.example.moayyan.components.auth.service.AuthService
import org.example.moayyan.components.clinic.entity.ClinicEntity
import org.example.moayyan.components.clinic.repository.ClinicRepository
import org.example.moayyan.shared.exceptions.ForbiddenException
import org.example.moayyan.components.users.enums.UserRoleEnum
import org.example.moayyan.components.users.service.UserService
import org.springframework.stereotype.Service

@Service
class ClinicServiceImpl(
    private val clinicRepository: ClinicRepository,
    private val authService: AuthService,
    private var userService: UserService
) : ClinicService {

    override fun createClinic(
        request: CreateClinicRequest
    ): ClinicResponse {

        val currentUser = authService.getCurrentUser()

        if (currentUser.role != UserRoleEnum.SUPER_ADMIN) {
            throw ForbiddenException(
                "Only super admins can create clinics"
            )
        }
        val admin = userService.findById(request.adminId)


        if (admin?.role != UserRoleEnum.CLINIC_ADMIN) {
            throw ForbiddenException("User must be a clinic admin")
        }
        val clinic = ClinicEntity()
        clinic.adminUser = admin
        clinic.name = request.name
        clinic.address = request.address
        clinic.phone = request.phone
        clinic.latitude = request.latitude
        clinic.longitude = request.longitude

        clinicRepository.save(clinic)

        return mapToResponse(clinic)
    }

    override fun getClinicById(
        id: Long
    ): ClinicResponse {

        val clinic = clinicRepository.findById(id)
            .orElseThrow {
                RuntimeException("Clinic not found")
            }
        val currentUser = authService.getCurrentUser()
        if (!currentUser.role.allowedToViewUsersAndClinics()) {
            throw ForbiddenException("Only super admins can view users")
        }
        return mapToResponse(clinic)
    }

    override fun getAllClinics(): List<ClinicResponse> {
        val currentUser = authService.getCurrentUser()
        if (!currentUser.role.allowedToViewUsersAndClinics()) {
            throw ForbiddenException("Only super admins can view Clinics")
        }
        return clinicRepository
            .findAll()
            .map(::mapToResponse)
    }

    override fun getByAdminUserId(
        adminUserId: Long
    ): ClinicEntity {

        return clinicRepository.findByAdminUserId(adminUserId)
            ?: throw ForbiddenException(
                "Clinic not found"
            )
    }


    override fun updateMyClinicStatus(
        status: String
    ): String {

        val currentUser = authService.getCurrentUser()
        if (currentUser.role != UserRoleEnum.CLINIC_ADMIN) {
            throw ForbiddenException(
                "Only clinic admins can update clinic status"
            )
        }

        val clinic = clinicRepository.findByAdminUserId(
            currentUser.id!!
        ) ?: throw ForbiddenException(
            "Clinic not found"
        )

        clinic.status = ClinicStatusEnum.valueOf(status)

        clinicRepository.save(clinic)

        return "Clinic status updated successfully"

    }

    private fun mapToResponse(
        clinic: ClinicEntity
    ): ClinicResponse {

        return ClinicResponse(
            id = clinic.id!!,
            name = clinic.name!!,
            address = clinic.address!!,
            phone = clinic.phone!!
        )
    }
}
