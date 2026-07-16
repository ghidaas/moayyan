package  org.example.moayyan.components.media.controller

import moayyan.components.media.request.MediaResponse
import org.example.moayyan.components.media.service.MediaService
import org.springframework.web.bind.annotation.GetMapping
import org.springframework.web.bind.annotation.PathVariable
import org.springframework.web.bind.annotation.RequestMapping
import org.springframework.web.bind.annotation.RestController

@RestController
@RequestMapping("/api/media")
class MediaController(
    private val mediaService: MediaService
) {

    @GetMapping("/ticket/{ticketId}")
    fun getTicketMedia(
        @PathVariable ticketId: Long
    ): List<MediaResponse> {
        return mediaService.getTicketMedia(ticketId)
    }
}
