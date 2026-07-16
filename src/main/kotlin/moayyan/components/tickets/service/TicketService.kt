package org.example.moayyan.components.tickets.service

import org.example.moayyan.components.tickets.enums.TicketStatusEnum
import org.example.moayyan.components.tickets.request.CreateTicketRequest
import org.example.moayyan.components.tickets.request.OpenTicketResponse
import org.example.moayyan.components.tickets.request.TicketResponse

interface TicketService {

    fun createTicket(
        request: CreateTicketRequest
    ): TicketResponse

    fun getTicketById(
        id: Long
    ): TicketResponse

    fun getOpenTickets(): List<OpenTicketResponse>

    fun assignTicket(
        ticketId: Long
    ): TicketResponse

    fun getMyAssignedTickets(): List<TicketResponse>

    fun updateTicketStatus(
        ticketId: Long,
        status: TicketStatusEnum
    ): String
}