package com.example.elpanteon.data.repository

import androidx.room.withTransaction
import com.example.elpanteon.data.AppDatabase
import com.example.elpanteon.data.seed.DatosDiosesIniciales
import com.example.elpanteon.data.seed.DatosMitosIniciales
import com.example.elpanteon.data.local.dao.DiosDao
import com.example.elpanteon.data.local.entity.Dios
import com.example.elpanteon.data.local.entity.Favorito

class DiosRepository(
    private val diosDao: DiosDao,
    private val database: AppDatabase
) {

    suspend fun cargarDioses(): List<Dios> {
        DatosDiosesIniciales.insertarDioses(database)
        DatosMitosIniciales.insertarMitos(database)

        return diosDao.obtenerTodos()
    }

    suspend fun insertar(dios: Dios): Long {
        return diosDao.insertar(dios)
    }

    suspend fun obtenerTodos(): List<Dios> {
        return diosDao.obtenerTodos()
    }

    // metodo de recurso (Obtener un dios por su ID desde la bdd)
    suspend fun obtenerPorId(id: Int): Dios? {
        return diosDao.obtenerPorId(id)
    }

    suspend fun actualizarImagen(
        nombre: String,
        nuevaUrl: String
    ) {
        diosDao.actualizarImagen(nombre, nuevaUrl)
    }

    suspend fun eliminar(dios: Dios) {
        if (!dios.creadoPorUsuario) {
            throw IllegalArgumentException(
                "Solo puedes eliminar creaciones"
            )
        }
        database.withTransaction {
            // eliminar el favorito asociado, si existe
            database.favoritoDao().eliminar(
                tipo = Favorito.TIPO_DIOS,
                elementoId = dios.id
            )
            // eliminar el dios
            diosDao.eliminar(dios)
        }
    }

    suspend fun obtenerDiosesCreados(): List<Dios> {
        return diosDao.obtenerDiosesCreados()
    }
}