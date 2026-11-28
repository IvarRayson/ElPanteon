package com.example.elpanteon.data.seed

import androidx.room.withTransaction
import com.example.elpanteon.data.AppDatabase
import com.example.elpanteon.data.local.dao.DiosDao
import com.example.elpanteon.data.local.entity.Dios

object DatosDiosesIniciales {

    suspend fun insertarDioses(database: AppDatabase) {

        database.withTransaction {

            val glosario = ListaInicialDios.dioses

            val dao = database.diosDao()

            val originales = dao.obtenerDiosesOriginales()

            val nombresOriginales = originales
                .map { it.nombre }
                .toSet()

            val diosesNuevos = glosario.filter {
                it.nombre !in nombresOriginales
            }

            diosesNuevos.forEach {
                dao.insertar(it)
            }

            actualizarImagenesIniciales(dao, glosario)
        }
    }

    private suspend fun actualizarImagenesIniciales(
        dao: DiosDao,
        glosario: List<Dios>
    ) {
        glosario.forEach { dios ->
            dao.actualizarImagen(
                nombre = dios.nombre,
                nuevaUrl = dios.imagen
            )
        }
    }
}