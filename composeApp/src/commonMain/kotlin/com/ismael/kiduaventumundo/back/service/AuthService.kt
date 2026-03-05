package com.ismael.kiduaventumundo.back.service

import com.ismael.kiduaventumundo.back.model.LoginRequest
import com.ismael.kiduaventumundo.back.model.RegisterRequest
import com.ismael.kiduaventumundo.back.repository.AuthRepository
import com.ismael.kiduaventumundo.core.model.Session
import com.ismael.kiduaventumundo.core.model.User
import com.ismael.kiduaventumundo.core.validation.Validators

class AuthService : AuthRepository {
    private data class StoredUser(val user: User, val password: String)

    private val usersByEmail = mutableMapOf<String, StoredUser>()
    private var activeSession: Session? = null
    private var nextId = 1

    override fun register(request: RegisterRequest): Session {
        require(Validators.isValidName(request.name)) { "Nombre invalido" }
        require(Validators.isValidEmail(request.email)) { "Email invalido" }
        require(Validators.isValidPassword(request.password)) { "Contrasena invalida" }
        require(!usersByEmail.containsKey(request.email)) { "El usuario ya existe" }

        val user = User(
            id = nextId++.toString(),
            name = request.name.trim(),
            email = request.email.trim().lowercase(),
        )
        usersByEmail[user.email] = StoredUser(user = user, password = request.password)

        val session = Session(user = user, token = "token-${user.id}")
        activeSession = session
        return session
    }

    override fun login(request: LoginRequest): Session {
        val email = request.email.trim().lowercase()
        val storedUser = usersByEmail[email] ?: error("Usuario no encontrado")
        require(storedUser.password == request.password) { "Credenciales invalidas" }

        val session = Session(user = storedUser.user, token = "token-${storedUser.user.id}")
        activeSession = session
        return session
    }

    override fun currentSession(): Session? = activeSession

    override fun logout() {
        activeSession = null
    }
}
