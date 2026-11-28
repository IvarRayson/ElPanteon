package com.example.elpanteon.ui.viewmodel

import android.app.Application
import android.util.Log
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.viewModelScope
import com.example.elpanteon.data.AppDatabase
import com.example.elpanteon.data.local.entity.Mito
import com.example.elpanteon.data.repository.MitoRepository
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.launch
import kotlin.coroutines.cancellation.CancellationException

class MitoViewModel(application: Application) : AndroidViewModel(application) {

    private val repository = MitoRepository(
        AppDatabase.obtenerBaseDatos(application).mitoDao()
    )

    // ESTADO LISTA DE MITOS
    private val _mitos = MutableStateFlow<List<Mito>>(emptyList())
    val mitos: StateFlow<List<Mito>> = _mitos

    // ESTADO DE CARGA
    private val _cargando = MutableStateFlow(false)
    val cargando: StateFlow<Boolean> = _cargando

    // OBTENER MITOS DE UN DIOS
    fun cargarMitosPorDios(diosId: Int) {
        viewModelScope.launch {
            _cargando.value = true

            try {
                _mitos.value = repository.obtenerPorDios(diosId)
            } catch (e: CancellationException) {
                throw e
            } catch (e: Exception) {
                Log.e("MitoViewModel", "Error al cargar los mitos", e)
            } finally {
                _cargando.value = false
            }
        }
    }
}