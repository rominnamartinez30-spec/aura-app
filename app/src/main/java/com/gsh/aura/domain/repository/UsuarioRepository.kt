package com.gsh.aura.domain.repository

import com.gsh.aura.domain.model.Usuario

interface UsuarioRepository {
    suspend fun login(correo: String, contrasena: String): Usuario?
    suspend fun registrar(usuario: Usuario)
}