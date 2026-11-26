package com.gsh.aura.domain.model

data class Cita(
    val id: Int = 0,
    val usuarioId: Int,
    val doctor: String,
    val especialidad: String,
    val fecha: String,
    val hora: String
)
