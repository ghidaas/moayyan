package org.example.moayyan.components.media.service

import moayyan.components.media.request.MediaResponse
import org.example.moayyan.components.media.entity.MediaEntity
import org.example.moayyan.components.tickets.entity.TicketEntity

interface MediaService {

    fun getTicketMedia(
        ticketId: Long
    ): List<MediaResponse>

    fun saveTicketMedia(
        ticket: TicketEntity,
        imageUrls: List<String>
    )
}
