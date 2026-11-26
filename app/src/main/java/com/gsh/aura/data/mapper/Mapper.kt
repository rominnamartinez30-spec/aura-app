package com.gsh.aura.data.mapper

import com.gsh.aura.data.database.entity.CitaEntity
import com.gsh.aura.data.database.entity.UsuarioEntity
import com.gsh.aura.domain.model.Cita
import com.gsh.aura.domain.model.Usuario

fun UsuarioEntity.toDomain(): Usuario = Usuario(id, nombre, correo, contrasena)
fun Usuario.toEntity(): UsuarioEntity = UsuarioEntity(id, nombre, correo, contrasena)

fun CitaEntity.toDomain(): Cita = Cita(id, usuarioId, doctor, especialidad, fecha, hora)
fun Cita.toEntity(): CitaEntity = CitaEntity(id, usuarioId, doctor, especialidad, fecha, hora)
