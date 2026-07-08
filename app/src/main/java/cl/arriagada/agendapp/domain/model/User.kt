package cl.arriagada.agendapp.domain.model

data class User(
    val id: String,
    val email: String,
    val role: String // "Negocio" or "Cliente"
)