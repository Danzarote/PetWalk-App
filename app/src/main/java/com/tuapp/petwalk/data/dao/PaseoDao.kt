package com.tuapp.petwalk.data.dao

import androidx.room.*
import com.tuapp.petwalk.data.model.Paseo
import com.tuapp.petwalk.data.model.PaseoCompleto
import kotlinx.coroutines.flow.Flow

@Dao
interface PaseoDao {
    @Query("SELECT * FROM paseos ORDER BY fechaInicio DESC")
    fun getAllPaseos(): Flow<List<Paseo>>

    @Transaction
    @Query("SELECT * FROM paseos ORDER BY fechaInicio DESC")
    fun getPaseosCompletos(): Flow<List<PaseoCompleto>>

    @Query("SELECT * FROM paseos WHERE mascotaId = :mascotaId ORDER BY fechaInicio DESC")
    fun getPaseosByMascota(mascotaId: Long): Flow<List<Paseo>>

    @Query("SELECT SUM(costo) FROM paseos WHERE pagado = 1")
    suspend fun getTotalGanado(): Double?

    @Query("SELECT SUM(costo) FROM paseos WHERE pagado = 0")
    suspend fun getTotalPendiente(): Double?

    @Insert
    suspend fun insertPaseo(paseo: Paseo): Long

    @Update
    suspend fun updatePaseo(paseo: Paseo)

    @Delete
    suspend fun deletePaseo(paseo: Paseo)
}