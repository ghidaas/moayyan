package org.example.moayyan.components.tickets.request

data class CreateTicketRequest(
    val description: String,
    val latitude: Double,
    val longitude: Double,
    val imageUrls: List<String>
)