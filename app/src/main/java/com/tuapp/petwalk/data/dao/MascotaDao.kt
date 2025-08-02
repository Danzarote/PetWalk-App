package com.tuapp.petwalk.data.dao

import androidx.room.*
import com.tuapp.petwalk.data.model.Mascota
import kotlinx.coroutines.flow.Flow

@Dao
interface MascotaDao {
    @Query("SELECT * FROM mascotas WHERE clienteId = :clienteId")
    fun getMascotasByCliente(clienteId: Long): Flow<List<Mascota>>

    @Query("SELECT * FROM mascotas ORDER BY nombre")
    fun getAllMascotas(): Flow<List<Mascota>>

    @Query("SELECT * FROM mascotas WHERE id = :id")
    suspend fun getMascotaById(id: Long): Mascota?

    @Insert
    suspend fun insertMascota(mascota: Mascota): Long

    @Update
    suspend fun updateMascota(mascota: Mascota)

    @Delete
    suspend fun deleteMascota(mascota: Mascota)
}