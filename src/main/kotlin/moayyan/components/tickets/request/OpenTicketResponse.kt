package org.example.moayyan.components.tickets.request

data class OpenTicketResponse(
    val id: Long,
    val description: String,
    val latitude: Double,
    val longitude: Double
)