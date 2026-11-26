package com.gsh.aura.data.repository

import com.gsh.aura.data.database.dao.CitaDao
import com.gsh.aura.data.mapper.toDomain
import com.gsh.aura.data.mapper.toEntity
import com.gsh.aura.domain.model.Cita
import com.gsh.aura.domain.repository.CitaRepository
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map
import javax.inject.Inject

class CitaRepositoryImpl @Inject constructor(
    private val citaDao: CitaDao
) : CitaRepository {

    override fun obtenerCitas(usuarioId: Int): Flow<List<Cita>> {
        return citaDao.obtenerCitasPorUsuario(usuarioId).map { lista ->
            lista.map { it.toDomain() }
        }
    }

    override suspend fun agregarCita(cita: Cita) {
        citaDao.insertarCita(cita.toEntity())
    }

    override suspend fun eliminarCita(citaId: Int) {
        citaDao.eliminarCita(citaId)
    }
}