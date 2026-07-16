package org.example.moayyan.components.media.service

import moayyan.components.media.request.MediaResponse
import org.example.moayyan.components.media.entity.MediaEntity
import org.example.moayyan.components.media.repository.MediaRepository
import org.example.moayyan.components.tickets.entity.TicketEntity
import org.springframework.stereotype.Service
import org.springframework.web.bind.annotation.GetMapping
import org.springframework.web.bind.annotation.PathVariable
import org.springframework.web.bind.annotation.RequestMapping
import org.springframework.web.bind.annotation.RestController

@Service
class MediaServiceImpl(
    private val mediaRepository: MediaRepository
) : MediaService {

    override fun getTicketMedia(
        ticketId: Long
    ): List<MediaResponse> {

        return mediaRepository
            .findAllByTicketId(ticketId)
            .map {
                MediaResponse(
                    id = it.id!!,
                    fileName = it.fileName!!,
                    fileUrl = it.fileUrl!!
                )
            }
    }


    override fun saveTicketMedia(
        ticket: TicketEntity,
        imageUrls: List<String>
    ) {
        imageUrls.forEachIndexed { index, url ->

            val media = MediaEntity()

            media.ticket = ticket
            media.fileUrl = url
            media.fileName = "image_${index + 1}"

            mediaRepository.save(media)
        }
    }
}

