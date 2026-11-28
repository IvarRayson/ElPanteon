package com.example.elpanteon.data.local.dao

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import com.example.elpanteon.data.local.entity.Mito

@Dao
interface MitoDao {

    @Insert(onConflict = OnConflictStrategy.ABORT)
    suspend fun insertar(mito: Mito): Long

    @Query("SELECT * FROM mitos WHERE diosId = :diosId ORDER BY titulo ASC")
    suspend fun obtenerPorDios(diosId: Int): List<Mito>

    @Query("SELECT * FROM mitos ORDER BY titulo ASC")
    suspend fun obtenerTodos(): List<Mito>

    @Query("SELECT * FROM mitos WHERE id = :mitoId")
    suspend fun obtenerPorId(mitoId: Int): Mito?
}