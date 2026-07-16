package moayyan.components.clinics.request

data class ClinicResponse(
    val id: Long,
    val name: String,
    val address: String,
    val phone: String
)