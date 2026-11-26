package com.gsh.aura.ui.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.gsh.aura.domain.model.Cita
import com.gsh.aura.domain.repository.CitaRepository
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class CitaViewModel @Inject constructor(
    private val citaRepository: CitaRepository
) : ViewModel() {

    private val _citas = MutableStateFlow<List<Cita>>(emptyList())
    val citas: StateFlow<List<Cita>> = _citas.asStateFlow()

    // Cargar las citas del usuario
    fun cargarCitas(usuarioId: Int) {
        viewModelScope.launch {
            citaRepository.obtenerCitas(usuarioId).collect { lista ->
                _citas.value = lista
            }
        }
    }

    fun agregarCita(doctor: String, especialidad: String, fecha: String, hora: String, usuarioId: Int) {
        viewModelScope.launch {
            citaRepository.agregarCita(
                Cita(
                    usuarioId = usuarioId,
                    doctor = doctor,
                    especialidad = especialidad,
                    fecha = fecha,
                    hora = hora
                )
            )
        }
    }

    fun eliminarCita(citaId: Int) {
        viewModelScope.launch {
            citaRepository.eliminarCita(citaId)
        }
    }
}

