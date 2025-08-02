package com.tuapp.petwalk.ui.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.tuapp.petwalk.data.model.Mascota
import com.tuapp.petwalk.data.repository.PetWalkRepository
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch

class MascotaViewModel(private val repository: PetWalkRepository) : ViewModel() {

    val mascotas = repository.getAllMascotas()

    private val _uiState = MutableStateFlow(MascotaUiState())
    val uiState: StateFlow<MascotaUiState> = _uiState.asStateFlow()

    fun updateNombre(nombre: String) {
        _uiState.value = _uiState.value.copy(nombre = nombre)
    }

    fun updateTipo(tipo: String) {
        _uiState.value = _uiState.value.copy(tipo = tipo)
    }

    fun updateRaza(raza: String) {
        _uiState.value = _uiState.value.copy(raza = raza)
    }

    fun updateClienteId(clienteId: Long) {
        _uiState.value = _uiState.value.copy(clienteId = clienteId)
    }

    fun guardarMascota() {
        val state = _uiState.value
        if (state.nombre.isBlank() || state.clienteId == 0L) return

        viewModelScope.launch {
            val mascota = Mascota(
                nombre = state.nombre,
                tipo = state.tipo,
                raza = state.raza,
                clienteId = state.clienteId
            )
            repository.insertMascota(mascota)
            limpiarFormulario()
        }
    }

    private fun limpiarFormulario() {
        _uiState.value = MascotaUiState()
    }
}

data class MascotaUiState(
    val nombre: String = "",
    val tipo: String = "",
    val raza: String = "",
    val clienteId: Long = 0L
)