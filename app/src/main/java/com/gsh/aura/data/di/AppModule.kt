package com.gsh.aura.data.di

import android.content.Context
import androidx.room.Room
import com.gsh.aura.data.database.AppDatabase
import com.gsh.aura.data.database.dao.CitaDao
import com.gsh.aura.data.database.dao.UsuarioDao
import com.gsh.aura.data.repository.CitaRepositoryImpl
import com.gsh.aura.data.repository.UsuarioRepositoryImpl
import com.gsh.aura.domain.repository.CitaRepository
import com.gsh.aura.domain.repository.UsuarioRepository
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.android.qualifiers.ApplicationContext
import dagger.hilt.components.SingletonComponent
import javax.inject.Singleton

@Module
@InstallIn(SingletonComponent::class)
object AppModule {

    @Provides
    @Singleton
    fun provideAppDatabase(@ApplicationContext context: Context): AppDatabase {
        return Room.databaseBuilder(
            context,
            AppDatabase::class.java,
            "aura_database"
        ).build()
    }

    @Provides
    fun provideUsuarioDao(database: AppDatabase): UsuarioDao {
        return database.usuarioDao()
    }

    @Provides
    fun provideCitaDao(database: AppDatabase): CitaDao {
        return database.citaDao()
    }

    @Provides
    @Singleton
    fun provideUsuarioRepository(usuarioDao: UsuarioDao): UsuarioRepository {
        return UsuarioRepositoryImpl(usuarioDao)
    }

    @Provides
    @Singleton
    fun provideCitaRepository(citaDao: CitaDao): CitaRepository {
        return CitaRepositoryImpl(citaDao)
    }
}