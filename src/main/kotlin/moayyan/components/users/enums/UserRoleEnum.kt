package org.example.moayyan.components.users.enums

enum class UserRoleEnum {
    USER, CLINIC_ADMIN, SUPER_ADMIN;

    fun allowedToCreateTicket(): Boolean {
        return this == USER || this == SUPER_ADMIN
    }

    fun allowedToViewOpenTickets(): Boolean {
        return this == CLINIC_ADMIN || this == SUPER_ADMIN
    }

    fun allowedToAssignTicket(): Boolean {
        return this == CLINIC_ADMIN
    }

    fun allowedToViewUsersAndClinics(): Boolean {
        return this == SUPER_ADMIN
    }
}
