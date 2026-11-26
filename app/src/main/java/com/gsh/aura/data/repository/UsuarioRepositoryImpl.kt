package com.gsh.aura.data.repository

import com.gsh.aura.data.database.dao.UsuarioDao
import com.gsh.aura.data.mapper.toDomain
import com.gsh.aura.data.mapper.toEntity
import com.gsh.aura.domain.model.Usuario
import com.gsh.aura.domain.repository.UsuarioRepository
import javax.inject.Inject

class UsuarioRepositoryImpl @Inject constructor(
    private val usuarioDao: UsuarioDao
) : UsuarioRepository {

    override suspend fun login(correo: String, contrasena: String): Usuario? {
        return usuarioDao.login(correo, contrasena)?.toDomain()
    }

    override suspend fun registrar(usuario: Usuario) {
        usuarioDao.insertarUsuario(usuario.toEntity())
    }
}