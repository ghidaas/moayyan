package org.example.moayyan.components.tickets.service

import moayyan.components.clinics.enums.ClinicStatusEnum
import org.example.moayyan.components.auth.service.AuthService
import org.example.moayyan.components.clinic.service.ClinicService
import org.example.moayyan.components.clinic.service.ClinicServiceImpl
import org.example.moayyan.components.media.entity.MediaEntity
import org.example.moayyan.components.media.service.MediaService
import org.example.moayyan.components.tickets.request.TicketResponse
import org.example.moayyan.components.tickets.entity.TicketEntity
import org.example.moayyan.components.tickets.enums.TicketStatusEnum
import org.example.moayyan.components.tickets.repository.TicketRepository
import org.example.moayyan.components.tickets.request.CreateTicketRequest
import org.example.moayyan.components.tickets.request.OpenTicketResponse
import org.example.moayyan.components.users.enums.UserRoleEnum
import org.example.moayyan.components.users.repository.UserRepository
import org.example.moayyan.components.users.service.UserService
import org.example.moayyan.shared.exceptions.ForbiddenException
import org.springframework.stereotype.Service

@Service
class TicketServiceImpl(
    private val ticketRepository: TicketRepository,
    private val authService: AuthService,
    private val clinicService: ClinicService,
    private val mediaService: MediaService
) : TicketService {

    override fun createTicket(
        request: CreateTicketRequest
    ): TicketResponse {

        val currentUser = authService.getCurrentUser()

        if (!currentUser.role.allowedToCreateTicket()) {
            throw ForbiddenException(
                "You are not allowed to create tickets"
            )
        }

        var ticket = TicketEntity()

        ticket.description = request.description
        ticket.latitude = request.latitude
        ticket.longitude = request.longitude

        ticket = ticketRepository.save(ticket)
        mediaService.saveTicketMedia(
            ticket,
            request.imageUrls
        )

        return mapToResponse(ticket)

    }

    override fun getTicketById(id: Long): TicketResponse {

        val currentUser = authService.getCurrentUser()

        val ticket = ticketRepository.findById(id)
            .orElseThrow {
                ForbiddenException("Ticket not found")
            }

        when (currentUser.role) {

            UserRoleEnum.SUPER_ADMIN -> {
            }

            UserRoleEnum.USER -> {
                if (ticket.createdBy?.id != currentUser.id) {
                    throw ForbiddenException(
                        "You are not allowed to view this ticket"
                    )
                }
            }

            UserRoleEnum.CLINIC_ADMIN -> {
                if (ticket.assignedTo?.id != currentUser.id)
                    throw ForbiddenException(
                        "You are not allowed to view this ticket"
                    )
            }
        }

        return mapToResponse(ticket)
    }

    override fun assignTicket(
        ticketId: Long
    ): TicketResponse {

        val currentUser = authService.getCurrentUser()

        if (!currentUser.role.allowedToAssignTicket()) {
            throw ForbiddenException(
                "You are not allowed to assign tickets"
            )
        }

        val ticket = ticketRepository.findById(ticketId)
            .orElseThrow {
                ForbiddenException("Ticket not found")
            }

        if (ticket.status != TicketStatusEnum.OPEN) {
            throw ForbiddenException(
                "Ticket already assigned"
            )
        }

        val clinic = clinicService.getByAdminUserId(
            currentUser.id!!
        )

        if (clinic.status != ClinicStatusEnum.OPEN) {
            throw ForbiddenException(
                "Clinic is not available to receive new tickets"
            )
        }

        ticket.assignedTo = currentUser
        ticket.status = TicketStatusEnum.ASSIGNED

        ticketRepository.save(ticket)

        return mapToResponse(ticket)
    }

    override fun getOpenTickets(): List<OpenTicketResponse> {
        val currentUser = authService.getCurrentUser()

        if (!currentUser.role.allowedToViewOpenTickets()
        ) {
            throw ForbiddenException(
                "You are not allowed to view open tickets"
            )
        }
        return ticketRepository
            .findAllByStatus(TicketStatusEnum.OPEN)
            .map {
                OpenTicketResponse(
                    id = it.id!!,
                    description = it.description!!,
                    latitude = it.latitude!!,
                    longitude = it.longitude!!
                )
            }
    }

    override fun getMyAssignedTickets(): List<TicketResponse> {

        val currentUser = authService.getCurrentUser()

        return ticketRepository
            .findAllByAssignedToId(currentUser.id!!)
            .map(::mapToResponse)
    }

    override fun updateTicketStatus(
        ticketId: Long,
        status: TicketStatusEnum
    ): String {
        val currentUser = authService.getCurrentUser()

        val ticket = ticketRepository.findById(ticketId)
            .orElseThrow {
                ForbiddenException("Ticket not found")
            }

        if (ticket.assignedTo?.id != currentUser.id) {
            throw ForbiddenException(
                "You are not allowed to update this ticket"
            )
        }

        ticket.status = status

        ticketRepository.save(ticket)
        return "Ticket status updated successfully"
    }

    private fun mapToResponse(
        ticket: TicketEntity
    ): TicketResponse {

        return TicketResponse(
            id = ticket.id!!,
            description = ticket.description!!,
            latitude = ticket.latitude!!,
            longitude = ticket.longitude!!,
            status = ticket.status
        )
    }
}
