package com.example.elpanteon.ui.viewmodel

import android.app.Application
import android.util.Log
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.viewModelScope
import com.example.elpanteon.data.AppDatabase
import com.example.elpanteon.data.local.entity.Dios
import com.example.elpanteon.data.repository.DiosRepository
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.launch
import kotlin.coroutines.cancellation.CancellationException

class DiosViewModel(application: Application) : AndroidViewModel(application) {

    private val repository = DiosRepository(
        diosDao = AppDatabase.obtenerBaseDatos(application).diosDao(),
        database = AppDatabase.obtenerBaseDatos(application)
    )

    private val _dioses = MutableStateFlow<List<Dios>>(emptyList())
    val dioses: StateFlow<List<Dios>> = _dioses

    private val _cargando = MutableStateFlow(true)
    val cargando: StateFlow<Boolean> = _cargando

    init {
        cargarDioses()
    }

    fun cargarDioses() {
        viewModelScope.launch {
            _cargando.value = true

            try {
                _dioses.value = repository.cargarDioses()
            } catch (e: CancellationException) {
                throw e
            } catch (e: Exception) {
                Log.e("DiosViewModel", "Error al cargar los dioses", e)
            } finally {
                _cargando.value = false
            }
        }
    }
}