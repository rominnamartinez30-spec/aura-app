package com.gsh.aura.ui.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.gsh.aura.domain.model.Usuario
import com.gsh.aura.domain.repository.UsuarioRepository
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class AuthViewModel @Inject constructor(
    private val usuarioRepository: UsuarioRepository
) : ViewModel() {

    // Estado que la pantalla observará
    private val _usuarioLogueado = MutableStateFlow<Usuario?>(null)
    val usuarioLogueado: StateFlow<Usuario?> = _usuarioLogueado.asStateFlow()

    fun login(correo: String, contrasena: String) {
        viewModelScope.launch {
            val user = usuarioRepository.login(correo, contrasena)
            _usuarioLogueado.value = user
        }
    }

    // Función extra por si quieres registrar un usuario de prueba rápido
    fun registrarUsuarioPrueba() {
        viewModelScope.launch {
            usuarioRepository.registrar(
                Usuario(nombre = "Gladys", correo = "gladys@test.com", contrasena = "123456")
            )
        }
    }
}

