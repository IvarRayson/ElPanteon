package com.example.elpanteon.data.seed

import androidx.room.withTransaction
import com.example.elpanteon.data.AppDatabase
import com.example.elpanteon.data.local.entity.Mito

object DatosMitosIniciales {

    suspend fun insertarMitos(database: AppDatabase) {
        database.withTransaction {

            val dioses = database.diosDao().obtenerDiosesOriginales()

            // Convertir a mapa la list (clave .nombre - valor obj. Dios)
            val diosesPorNombre = dioses.associateBy { it.nombre }

            val dao = database.mitoDao()

            // Obtener los mitos existentes junto con su dioses. Añadirlo al conjunto mutable
            val mitosExistentes = dao.obtenerTodos()
                .map { it.diosId to it.titulo }
                .toMutableSet()

            ListaInicialMito.mitosIniciales.forEach { leyenda ->

                val dios = diosesPorNombre[leyenda.dios]
                    ?: return@forEach

                val clave = dios.id to leyenda.titulo

                // Inserta únicamente si no existe.
                if (mitosExistentes.add(clave)) {
                    dao.insertar(
                        Mito(
                            diosId = dios.id,
                            titulo = leyenda.titulo,
                            historia = leyenda.historia
                        )
                    )
                }
            }
        }
    }
}