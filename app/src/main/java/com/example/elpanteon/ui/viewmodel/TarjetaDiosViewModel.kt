package com.example.elpanteon.ui.viewmodel

import android.app.Application
import android.util.Log
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.SavedStateHandle
import androidx.lifecycle.viewModelScope
import androidx.navigation.toRoute
import com.example.elpanteon.data.AppDatabase
import com.example.elpanteon.data.local.entity.Dios
import com.example.elpanteon.data.local.entity.Mito
import com.example.elpanteon.data.repository.DiosRepository
import com.example.elpanteon.data.repository.MitoRepository
import com.example.elpanteon.ui.navigation.TarjetaDios
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch
import kotlin.coroutines.cancellation.CancellationException

class TarjetaDiosViewModel(
    application: Application,
    savedStateHandle: SavedStateHandle
) : AndroidViewModel(application) {

    // PARÁMETROS DE NAVEGACIÓN
    private val ruta: TarjetaDios = savedStateHandle.toRoute()
    val diosId = ruta.diosId

    // BASE DE DATOS
    private val database = AppDatabase.obtenerBaseDatos(application)

    // REPOSITORIOS
    private val diosRepository = DiosRepository(
        diosDao = database.diosDao(),
        database = database
    )

    private val mitoRepository = MitoRepository(
        database.mitoDao()
    )

    // DIOS
    private val _dios = MutableStateFlow<Dios?>(null)
    val dios = _dios.asStateFlow()

    // MITOS
    private val _mitos = MutableStateFlow<List<Mito>>(emptyList())
    val mitos = _mitos.asStateFlow()

    // ESTADO DE CARGA
    private val _cargando = MutableStateFlow(true)
    val cargando = _cargando.asStateFlow()

    init {
        cargarDatos()
    }

    private fun cargarDatos() {
        viewModelScope.launch {

            _cargando.value = true

            try {
                _dios.value = diosRepository
                    .cargarDioses()
                    .find { it.id == diosId }

                _mitos.value = mitoRepository
                    .obtenerPorDios(diosId)

            } catch (e: CancellationException) {
                throw e

            } catch (e: Exception) {
                Log.e( "TarjetaDiosViewModel", "Error al cargar los datos", e)

            } finally {
                _cargando.value = false
            }
        }
    }
}