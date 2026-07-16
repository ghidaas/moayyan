package org.example.moayyan.components.tickets.repository


import org.example.moayyan.components.tickets.entity.TicketEntity
import org.example.moayyan.components.tickets.enums.TicketStatusEnum
import org.springframework.data.jpa.repository.JpaRepository

interface TicketRepository : JpaRepository<TicketEntity, Long> {

    fun findAllByStatus(status: TicketStatusEnum): List<TicketEntity>

    fun findAllByAssignedToId(
        assignedToId: Long
    ): List<TicketEntity>

}