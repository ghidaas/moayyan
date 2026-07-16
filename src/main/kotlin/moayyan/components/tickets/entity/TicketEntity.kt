package org.example.moayyan.components.tickets.entity


import jakarta.persistence.*
import org.example.moayyan.components.tickets.enums.TicketStatusEnum
import org.example.moayyan.components.users.entity.UserEntity
import java.util.Date

@Entity
@Table(name = "tickets")
class TicketEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    var id: Long? = null

    @Column(nullable = false)
    var description: String? = null

    @Column(nullable = false)
    var latitude: Double? = null

    @Column(nullable = false)
    var longitude: Double? = null

    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    var status: TicketStatusEnum = TicketStatusEnum.OPEN

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "created_by")
    var createdBy: UserEntity? = null

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "assigned_to")
    var assignedTo: UserEntity? = null

    @Column(name = "created_at")
    var createdAt: Date? = null

    @PrePersist
    fun onCreate() {
        createdAt = Date()
    }
}
