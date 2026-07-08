package cl.arriagada.agendapp.data.repository

import cl.arriagada.agendapp.data.remote.SupabaseClient
import cl.arriagada.agendapp.domain.model.User
import cl.arriagada.agendapp.domain.repository.UserRepository
import io.github.jan.supabase.gotrue.auth
import io.github.jan.supabase.gotrue.providers.builtin.Email
import javax.inject.Inject
import javax.inject.Singleton

@Singleton
class UserRepositoryImpl @Inject constructor() : UserRepository {

    private val supabaseAuth = SupabaseClient.client.auth

    override suspend fun login(email: String, password: String): Result<User> = runCatching {
        supabaseAuth.signInWith(Email) {
            this.email = email
            this.password = password
        }
        // TODO: This is a placeholder. We need to fetch the user role from the database.
        User(id = supabaseAuth.currentUserOrNull()?.id ?: "", email = email, role = "Cliente")
    }

    override suspend fun register(email: String, password: String): Result<User> = runCatching {
        supabaseAuth.signUpWith(Email) {
            this.email = email
            this.password = password
        }
        // TODO: This is a placeholder. After registration, a user profile with a role should be created.
        User(id = supabaseAuth.currentUserOrNull()?.id ?: "", email = email, role = "Cliente")
    }

    override suspend fun getCurrentUser(): User? {
        val supabaseUser = supabaseAuth.currentUserOrNull()
        // TODO: Fetch user role from database
        return supabaseUser?.let { User(id = it.id, email = it.email ?: "", role = "Cliente") }
    }
}