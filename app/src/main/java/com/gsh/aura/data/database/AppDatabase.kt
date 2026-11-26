package com.gsh.aura.data.database

import androidx.room.Database
import androidx.room.RoomDatabase
import com.gsh.aura.data.database.dao.CitaDao
import com.gsh.aura.data.database.dao.UsuarioDao
import com.gsh.aura.data.database.entity.CitaEntity
import com.gsh.aura.data.database.entity.UsuarioEntity

@Database(
    entities = [UsuarioEntity::class, CitaEntity::class],
    version = 1,
    exportSchema = false
)
abstract class AppDatabase : RoomDatabase() {
    abstract fun usuarioDao(): UsuarioDao
    abstract fun citaDao(): CitaDao
}

