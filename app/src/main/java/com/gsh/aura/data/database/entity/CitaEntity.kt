package com.gsh.aura.data.database.entity

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "citas")
data class CitaEntity(
    @PrimaryKey(autoGenerate = true) val id: Int = 0,
    val usuarioId: Int,
    val doctor: String,
    val especialidad: String,
    val fecha: String,
    val hora: String
)
