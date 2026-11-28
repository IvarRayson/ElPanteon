package com.example.elpanteon.data.repository

import com.example.elpanteon.data.local.dao.DiosDao
import com.example.elpanteon.data.local.dao.FavoritoDao
import com.example.elpanteon.data.local.dao.MitoDao
import com.example.elpanteon.data.local.entity.Dios
import com.example.elpanteon.data.local.entity.Favorito
import com.example.elpanteon.data.local.entity.Mito
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map

class FavoritoRepository(
    private val favoritoDao: FavoritoDao,
    private val diosDao: DiosDao,
    private val mitoDao: MitoDao
) {

    // OPERACIONES GENERALES

    suspend fun insertar(favorito: Favorito): Boolean {
        return favoritoDao.insertar(favorito) != -1L
    }

    suspend fun eliminar( tipo: String, elementoId: Int ): Boolean {
        return favoritoDao.eliminar(tipo, elementoId) > 0
    }

    suspend fun esFavorito( tipo: String, elementoId: Int ): Boolean {
        return favoritoDao.esFavorito(tipo, elementoId)
    }

    fun observarTodos(): Flow<List<Favorito>> {
        return favoritoDao.observarTodos()
    }

    fun observarPorTipo(tipo: String): Flow<List<Favorito>> {
        return favoritoDao.observarPorTipo(tipo)
    }

    // DIOSES FAVORITOS

    fun observarDiosesFavoritos(): Flow<List<Dios>> {
        return favoritoDao
            .observarPorTipo(Favorito.TIPO_DIOS)
            .map { favoritos ->
                favoritos.mapNotNull { favorito ->
                    diosDao.obtenerPorId(favorito.elementoId)
                }
            }
    }

    // MITOS FAVORITOS

    fun observarMitosFavoritos(): Flow<List<Mito>> {
        return favoritoDao
            .observarPorTipo(Favorito.TIPO_MITO)
            .map { favoritos ->
                favoritos.mapNotNull { favorito ->
                    mitoDao.obtenerPorId(favorito.elementoId)
                }
            }
    }


    // AÑADIR FAVORITOS

    suspend fun agregarDiosFavorito(dios: Dios): Boolean {
        return insertar(
            Favorito(
                tipo = Favorito.TIPO_DIOS,
                elementoId = dios.id
            )
        )
    }

    suspend fun agregarMitoFavorito(mito: Mito): Boolean {
        return insertar(
            Favorito(
                tipo = Favorito.TIPO_MITO,
                elementoId = mito.id
            )
        )
    }



    // ELIMINAR FAVORITOS

    suspend fun eliminarDiosFavorito(dios: Dios): Boolean {
        return eliminar(Favorito.TIPO_DIOS, dios.id)
    }

    suspend fun eliminarMitoFavorito(mito: Mito): Boolean {
        return eliminar(Favorito.TIPO_MITO, mito.id)
    }
}