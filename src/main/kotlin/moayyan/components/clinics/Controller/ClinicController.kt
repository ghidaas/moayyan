package org.example.moayyan.components.clinics.Controller

import moayyan.components.clinics.request.ClinicResponse
import moayyan.components.clinics.request.CreateClinicRequest
import org.example.moayyan.components.clinic.service.ClinicService
import org.springframework.web.bind.annotation.GetMapping
import org.springframework.web.bind.annotation.PatchMapping
import org.springframework.web.bind.annotation.PathVariable
import org.springframework.web.bind.annotation.PostMapping
import org.springframework.web.bind.annotation.RequestBody
import org.springframework.web.bind.annotation.RequestMapping
import org.springframework.web.bind.annotation.RequestParam
import org.springframework.web.bind.annotation.RestController


@RestController
@RequestMapping("/api/clinics")
class ClinicController(
    private val clinicService: ClinicService
) {

    @PostMapping
    fun createClinic(
        @RequestBody request: CreateClinicRequest
    ): ClinicResponse {
        return clinicService.createClinic(request)
    }

    @GetMapping("/{id}")
    fun getClinic(
        @PathVariable id: Long
    ): ClinicResponse {
        return clinicService.getClinicById(id)
    }

    @GetMapping
    fun getAllClinics(): List<ClinicResponse> {
        return clinicService.getAllClinics()
    }

    @PatchMapping("/my-clinic/status")
    fun updateMyClinicStatus(
        @RequestParam status: String
    ): String {
        return clinicService.updateMyClinicStatus(status)
    }
}
