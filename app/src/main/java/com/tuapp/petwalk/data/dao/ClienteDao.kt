package com.tuapp.petwalk.data.dao

import androidx.room.*
import com.tuapp.petwalk.data.model.Cliente
import com.tuapp.petwalk.data.model.ClienteConMascotas
import kotlinx.coroutines.flow.Flow

@Dao
interface ClienteDao {
    @Query("SELECT * FROM clientes ORDER BY nombre")
    fun getAllClientes(): Flow<List<Cliente>>

    @Query("SELECT * FROM clientes WHERE id = :id")
    suspend fun getClienteById(id: Long): Cliente?

    @Transaction
    @Query("SELECT * FROM clientes ORDER BY nombre")
    fun getClientesConMascotas(): Flow<List<ClienteConMascotas>>

    @Insert
    suspend fun insertCliente(cliente: Cliente): Long

    @Update
    suspend fun updateCliente(cliente: Cliente)

    @Delete
    suspend fun deleteCliente(cliente: Cliente)
}