package com.tuapp.petwalk.ui.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.tuapp.petwalk.data.model.Paseo
import com.tuapp.petwalk.data.repository.PetWalkRepository
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch
import java.time.LocalDateTime
import java.time.format.DateTimeFormatter

class PaseoViewModel(private val repository: PetWalkRepository) : ViewModel() {

    val paseosCompletos = repository.getPaseosCompletos()

    private val _uiState = MutableStateFlow(PaseoUiState())
    val uiState: StateFlow<PaseoUiState> = _uiState.asStateFlow()

    private val _estadisticas = MutableStateFlow(EstadisticasUiState())
    val estadisticas: StateFlow<EstadisticasUiState> = _estadisticas.asStateFlow()

    init {
        cargarEstadisticas()
    }

    fun updateMascotaId(mascotaId: Long) {
        _uiState.value = _uiState.value.copy(mascotaId = mascotaId)
    }

    fun updateDuracion(duracion: String) {
        _uiState.value = _uiState.value.copy(duracion = duracion)
        calcularCosto()
    }

    fun updateTarifa(tarifa: String) {
        _uiState.value = _uiState.value.copy(tarifa = tarifa)
        calcularCosto()
    }

    fun updateNotas(notas: String) {
        _uiState.value = _uiState.value.copy(notas = notas)
    }

    private fun calcularCosto() {
        val state = _uiState.value
        val duracion = state.duracion.toDoubleOrNull() ?: 0.0
        val tarifa = state.tarifa.toDoubleOrNull() ?: 0.0
        val costo = duracion * tarifa
        _uiState.value = state.copy(costo = costo)
    }

    fun guardarPaseo() {
        val state = _uiState.value
        if (state.mascotaId == 0L || state.duracion.isBlank()) return

        viewModelScope.launch {
            val ahora = LocalDateTime.now()
            val formatter = DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss")

            val paseo = Paseo(
                mascotaId = state.mascotaId,
                fechaInicio = ahora.format(formatter),
                fechaFin = ahora.plusHours(state.duracion.toDoubleOrNull()?.toLong() ?: 1).format(formatter),
                duracionHoras = state.duracion.toDoubleOrNull() ?: 0.0,
                tarifaPorHora = state.tarifa.toDoubleOrNull() ?: 0.0,
                costo = state.costo,
                notas = state.notas
            )

            repository.insertPaseo(paseo)
            limpiarFormulario()
            cargarEstadisticas()
        }
    }

    fun marcarComoPagado(paseo: Paseo) {
        viewModelScope.launch {
            repository.updatePaseo(paseo.copy(pagado = true))
            cargarEstadisticas()
        }
    }

    private fun cargarEstadisticas() {
        viewModelScope.launch {
            val ganado = repository.getTotalGanado()
            val pendiente = repository.getTotalPendiente()
            _estadisticas.value = EstadisticasUiState(
                totalGanado = ganado,
                totalPendiente = pendiente
            )
        }
    }

    private fun limpiarFormulario() {
        _uiState.value = PaseoUiState()
    }
}

data class PaseoUiState(
    val mascotaId: Long = 0L,
    val duracion: String = "",
    val tarifa: String = "10.0",
    val costo: Double = 0.0,
    val notas: String = ""
)

data class EstadisticasUiState(
    val totalGanado: Double = 0.0,
    val totalPendiente: Double = 0.0
)