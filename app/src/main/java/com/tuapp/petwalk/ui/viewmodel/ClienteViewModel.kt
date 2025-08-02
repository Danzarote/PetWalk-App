package com.tuapp.petwalk.ui.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.tuapp.petwalk.data.model.Cliente
import com.tuapp.petwalk.data.repository.PetWalkRepository
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch

class ClienteViewModel(private val repository: PetWalkRepository) : ViewModel() {

    val clientes = repository.getAllClientes()
    val clientesConMascotas = repository.getClientesConMascotas()

    private val _uiState = MutableStateFlow(ClienteUiState())
    val uiState: StateFlow<ClienteUiState> = _uiState.asStateFlow()

    fun updateNombre(nombre: String) {
        _uiState.value = _uiState.value.copy(nombre = nombre)
    }

    fun updateTelefono(telefono: String) {
        _uiState.value = _uiState.value.copy(telefono = telefono)
    }

    fun updateDireccion(direccion: String) {
        _uiState.value = _uiState.value.copy(direccion = direccion)
    }

    fun updateTarifa(tarifa: String) {
        _uiState.value = _uiState.value.copy(tarifa = tarifa)
    }

    fun guardarCliente() {
        val state = _uiState.value
        if (state.nombre.isBlank()) return

        viewModelScope.launch {
            val cliente = Cliente(
                nombre = state.nombre,
                telefono = state.telefono,
                direccion = state.direccion,
                tarifaPorHora = state.tarifa.toDoubleOrNull() ?: 10.0
            )
            repository.insertCliente(cliente)
            limpiarFormulario()
        }
    }

    private fun limpiarFormulario() {
        _uiState.value = ClienteUiState()
    }
}

data class ClienteUiState(
    val nombre: String = "",
    val telefono: String = "",
    val direccion: String = "",
    val tarifa: String = "10.0"
)