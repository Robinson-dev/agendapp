package cl.arriagada.agendapp.domain.repository

import cl.arriagada.agendapp.domain.model.User

interface UserRepository {
    suspend fun login(email: String, password: String): Result<User>
    suspend fun register(email: String, password: String): Result<User>
    suspend fun getCurrentUser(): User?
}