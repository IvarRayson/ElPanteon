package com.example.elpanteon.data.repository

import com.example.elpanteon.data.local.dao.MitoDao
import com.example.elpanteon.data.local.entity.Mito

class MitoRepository(
    private val mitoDao: MitoDao
) {
    suspend fun obtenerPorDios(diosId: Int): List<Mito> {
        return mitoDao.obtenerPorDios(diosId)
    }
}