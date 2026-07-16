package org.example.moayyan.components.media.entity

import jakarta.persistence.Column
import jakarta.persistence.Entity
import jakarta.persistence.FetchType
import jakarta.persistence.GeneratedValue
import jakarta.persistence.GenerationType
import jakarta.persistence.Id
import jakarta.persistence.JoinColumn
import jakarta.persistence.ManyToOne
import jakarta.persistence.PrePersist
import jakarta.persistence.Table
import java.util.Date
import org.example.moayyan.components.tickets.entity.TicketEntity

@Entity
@Table(name = "media")
class MediaEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    var id: Long? = null

    @Column(name = "file_name", nullable = false)
    var fileName: String? = null

    @Column(name = "file_url", nullable = false)
    var fileUrl: String? = null

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "ticket_id", nullable = false)
    var ticket: TicketEntity? = null

    @Column(name = "created_at")
    var createdAt: Date? = null

    @PrePersist
    fun onCreate() {
        createdAt = Date()
    }
}
