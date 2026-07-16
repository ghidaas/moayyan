package moayyan.components.clinics.request


data class CreateClinicRequest(
    val name: String,
    val address: String,
    val phone: String,
    val latitude: Double,
    val longitude: Double,
    val adminId: Long
)