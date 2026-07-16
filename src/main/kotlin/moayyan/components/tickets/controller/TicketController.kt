package org.example.moayyan.components.tickets.controller

import org.example.moayyan.components.tickets.enums.TicketStatusEnum
import org.example.moayyan.components.tickets.request.CreateTicketRequest
import org.example.moayyan.components.tickets.service.TicketService
import org.springframework.web.bind.annotation.*

@RestController
@RequestMapping("/api/tickets")
class TicketController(
    private val ticketService: TicketService
) {

    @PostMapping
    fun createTicket(
        @RequestBody request: CreateTicketRequest
    ) = ticketService.createTicket(request)

    @GetMapping("/{id}")
    fun getTicket(
        @PathVariable id: Long
    ) = ticketService.getTicketById(id)

    @GetMapping("/open")
    fun getOpenTickets() =
        ticketService.getOpenTickets()

    @PostMapping("/{id}/assign")
    fun assignTicket(
        @PathVariable id: Long
    ) = ticketService.assignTicket(id)

    @GetMapping("/my-tickets")
    fun getMyAssignedTickets() =
        ticketService.getMyAssignedTickets()

    @PatchMapping("/{id}/status")
    fun updateTicketStatus(
        @PathVariable id: Long,
        @RequestParam status: TicketStatusEnum
    ): String {

        return ticketService.updateTicketStatus(id, status)
    }
}
