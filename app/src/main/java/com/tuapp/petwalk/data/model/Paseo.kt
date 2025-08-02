package com.tuapp.petwalk.data.model
import androidx.room.Entity
import androidx.room.PrimaryKey
import androidx.room.ForeignKey
import kotlinx.datetime.LocalDateTime

@Entity(
    tableName = "paseos",
    foreignKeys = [
        ForeignKey(
            entity = Mascota::class,
            parentColumns = ["id"],
            childColumns = ["mascotaId"],
            onDelete = ForeignKey.CASCADE
        )
    ]
)
data class Paseo(
    @PrimaryKey(autoGenerate = true)
    val id: Long = 0,
    val mascotaId: Long,
    val fechaInicio: String, // Usaremos String para simplificar
    val fechaFin: String,
    val duracionHoras: Double,
    val tarifaPorHora: Double,
    val costo: Double,
    val pagado: Boolean = false,
    val notas: String = ""
)