package com.example.elpanteon.data.local.dao

import androidx.room.Dao
import androidx.room.Delete
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import com.example.elpanteon.data.local.entity.Dios

@Dao
interface DiosDao {

    @Insert(onConflict = OnConflictStrategy.ABORT)
    suspend fun insertar(dios: Dios): Long

    @Query("SELECT * FROM dioses ORDER BY nombre ASC")
    suspend fun obtenerTodos(): List<Dios>

    @Query("SELECT * FROM dioses WHERE id = :id")
    suspend fun obtenerPorId(id: Int): Dios?

    @Query("""UPDATE dioses SET imagen = :nuevaUrl
        WHERE nombre = :nombre AND creadoPorUsuario = 0 AND imagen != :nuevaUrl""")
    suspend fun actualizarImagen(nombre: String, nuevaUrl: String)

    @Delete
    suspend fun eliminar(dios: Dios)

    @Query("""SELECT * FROM dioses WHERE creadoPorUsuario = 1 ORDER BY nombre ASC""")
    suspend fun obtenerDiosesCreados(): List<Dios>

    @Query("""SELECT * FROM dioses WHERE creadoPorUsuario = 0 ORDER BY nombre ASC""")
    suspend fun obtenerDiosesOriginales(): List<Dios>
}