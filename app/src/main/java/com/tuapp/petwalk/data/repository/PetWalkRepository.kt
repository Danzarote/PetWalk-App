package com.tuapp.petwalk.data.repository

import com.tuapp.petwalk.data.dao.*
import com.tuapp.petwalk.data.model.*
import kotlinx.coroutines.flow.Flow

class PetWalkRepository(
    private val clienteDao: ClienteDao,
    private val mascotaDao: MascotaDao,
    private val paseoDao: PaseoDao
) {
    // Clientes
    fun getAllClientes() = clienteDao.getAllClientes()
    fun getClientesConMascotas() = clienteDao.getClientesConMascotas()
    suspend fun insertCliente(cliente: Cliente) = clienteDao.insertCliente(cliente)
    suspend fun updateCliente(cliente: Cliente) = clienteDao.updateCliente(cliente)
    suspend fun deleteCliente(cliente: Cliente) = clienteDao.deleteCliente(cliente)

    // Mascotas
    fun getAllMascotas() = mascotaDao.getAllMascotas()
    fun getMascotasByCliente(clienteId: Long) = mascotaDao.getMascotasByCliente(clienteId)
    suspend fun insertMascota(mascota: Mascota) = mascotaDao.insertMascota(mascota)
    suspend fun updateMascota(mascota: Mascota) = mascotaDao.updateMascota(mascota)
    suspend fun deleteMascota(mascota: Mascota) = mascotaDao.deleteMascota(mascota)

    // Paseos
    fun getAllPaseos() = paseoDao.getAllPaseos()
    fun getPaseosCompletos() = paseoDao.getPaseosCompletos()
    suspend fun insertPaseo(paseo: Paseo) = paseoDao.insertPaseo(paseo)
    suspend fun updatePaseo(paseo: Paseo) = paseoDao.updatePaseo(paseo)
    suspend fun deletePaseo(paseo: Paseo) = paseoDao.deletePaseo(paseo)

    // Estadísticas
    suspend fun getTotalGanado() = paseoDao.getTotalGanado() ?: 0.0
    suspend fun getTotalPendiente() = paseoDao.getTotalPendiente() ?: 0.0
}