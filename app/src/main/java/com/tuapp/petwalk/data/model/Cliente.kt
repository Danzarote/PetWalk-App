package com.tuapp.petwalk.data.model


import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "clientes")
data class Cliente(
    @PrimaryKey(autoGenerate = true)
    val id: Long = 0,
    val nombre: String,
    val telefono: String,
    val direccion: String,
    val tarifaPorHora: Double = 10.0 // Tarifa por defecto
)