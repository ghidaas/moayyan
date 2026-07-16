package org.example.moayyan.components.tickets.request

import org.example.moayyan.components.tickets.enums.TicketStatusEnum

data class TicketResponse(
    val id: Long,
    val description: String,
    val latitude: Double,
    val longitude: Double,
    val status: TicketStatusEnum
)