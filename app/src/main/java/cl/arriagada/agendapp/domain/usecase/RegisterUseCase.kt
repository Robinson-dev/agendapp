package cl.arriagada.agendapp.domain.usecase

import cl.arriagada.agendapp.domain.repository.UserRepository
import javax.inject.Inject

class RegisterUseCase @Inject constructor(
    private val userRepository: UserRepository
) {
    suspend operator fun invoke(email: String, password: String) = userRepository.register(email, password)
}