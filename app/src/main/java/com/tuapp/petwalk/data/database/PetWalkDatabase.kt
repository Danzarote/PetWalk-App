package com.tuapp.petwalk.data.database

import androidx.room.Room
import androidx.room.RoomDatabase
import android.content.Context
import androidx.room.Database
import com.tuapp.petwalk.data.dao.*
import com.tuapp.petwalk.data.model.*

@Database(
    entities = [Cliente::class, Mascota::class, Paseo::class],
    version = 1,
    exportSchema = false
)
abstract class PetWalkDatabase : RoomDatabase() {
    abstract fun clienteDao(): ClienteDao
    abstract fun mascotaDao(): MascotaDao
    abstract fun paseoDao(): PaseoDao

    companion object {
        @Volatile
        private var INSTANCE: PetWalkDatabase? = null

        fun getDatabase(context: Context): PetWalkDatabase {
            return INSTANCE ?: synchronized(this) {
                val instance = Room.databaseBuilder(
                    context.applicationContext,
                    PetWalkDatabase::class.java,
                    "petwalk_database"
                ).build()
                INSTANCE = instance
                instance
            }
        }
    }
}