package com.gsh.aura.domain.repository

import com.gsh.aura.domain.model.Cita
import kotlinx.coroutines.flow.Flow

interface CitaRepository {
    fun obtenerCitas(usuarioId: Int): Flow<List<Cita>>
    suspend fun agregarCita(cita: Cita)
    suspend fun eliminarCita(citaId: Int)
}
