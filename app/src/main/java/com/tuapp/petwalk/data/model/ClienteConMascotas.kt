package com.tuapp.petwalk.data.model

import androidx.room.Embedded
import androidx.room.Relation

// Cliente con sus mascotas
data class ClienteConMascotas(
    @Embedded val cliente: Cliente,
    @Relation(
        parentColumn = "id",
        entityColumn = "clienteId"
    )
    val mascotas: List<Mascota>
)

// Paseo con información de mascota y cliente
data class PaseoCompleto(
    @Embedded val paseo: Paseo,
    @Relation(
        parentColumn = "mascotaId",
        entityColumn = "id"
    )
    val mascota: Mascota
)