package org.example.moayyan.components.media.repository

import org.example.moayyan.components.media.entity.MediaEntity
import org.springframework.data.jpa.repository.JpaRepository

interface MediaRepository : JpaRepository<MediaEntity, Long> {

    fun findAllByTicketId(ticketId: Long): List<MediaEntity>

}
