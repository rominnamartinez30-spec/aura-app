package com.gsh.aura.data.database.dao

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.Query
import com.gsh.aura.data.database.entity.UsuarioEntity

@Dao
interface UsuarioDao {
    @Insert
    suspend fun insertarUsuario(usuario: UsuarioEntity): Long

    @Query("SELECT * FROM usuarios WHERE correo = :correo AND contrasena = :contrasena LIMIT 1")
    suspend fun login(correo: String, contrasena: String): UsuarioEntity?
}

