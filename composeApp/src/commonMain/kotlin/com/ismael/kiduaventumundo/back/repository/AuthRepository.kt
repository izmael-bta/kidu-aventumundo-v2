package com.ismael.kiduaventumundo.back.repository

import com.ismael.kiduaventumundo.back.model.LoginRequest
import com.ismael.kiduaventumundo.back.model.RegisterRequest
import com.ismael.kiduaventumundo.core.model.Session

interface AuthRepository {
    fun register(request: RegisterRequest): Session
    fun login(request: LoginRequest): Session
    fun currentSession(): Session?
    fun logout()
}
