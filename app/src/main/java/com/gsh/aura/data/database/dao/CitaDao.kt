package com.gsh.aura.data.database.dao

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.Query
import com.gsh.aura.data.database.entity.CitaEntity
import kotlinx.coroutines.flow.Flow

@Dao
interface CitaDao {
    @Insert
    suspend fun insertarCita(cita: CitaEntity)

    @Query("SELECT * FROM citas WHERE usuarioId = :usuarioId ORDER BY fecha ASC")
    fun obtenerCitasPorUsuario(usuarioId: Int): Flow<List<CitaEntity>>

    @Query("DELETE FROM citas WHERE id = :citaId")
    suspend fun eliminarCita(citaId: Int)
}

