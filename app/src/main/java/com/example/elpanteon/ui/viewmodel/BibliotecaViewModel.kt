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

class BibliotecaViewModel(application: Application) : AndroidViewModel(application) {

    private val database = AppDatabase.obtenerBaseDatos(application)

    private val repository = DiosRepository(
        diosDao = database.diosDao(),
        database = database
    )

    private val _diosesCreados = MutableStateFlow<List<Dios>>(emptyList())
    val diosesCreados: StateFlow<List<Dios>> = _diosesCreados

    private val _errorActualizacion = MutableStateFlow(false)
    val errorActualizacion: StateFlow<Boolean> = _errorActualizacion

    private val _errorEliminacion = MutableStateFlow(false)
    val errorEliminacion: StateFlow<Boolean> = _errorEliminacion

    init {
        cargarCreados()
    }


    fun cargarCreados() {
        viewModelScope.launch {
            actualizarCreaciones()
        }
    }


    fun eliminarCreacion(dios: Dios) {
        _errorEliminacion.value = false

        viewModelScope.launch {
            try {
                repository.eliminar(dios)

            } catch (e: CancellationException) {
                throw e

            } catch (e: Exception) {
                Log.e("BibliotecaViewModel", "Error al eliminar el dios", e)

                _errorEliminacion.value = true
                return@launch
            }
            actualizarCreaciones()
        }
    }


    private suspend fun actualizarCreaciones() {
        _errorActualizacion.value = false
        try {
            _diosesCreados.value = repository.obtenerDiosesCreados()

        } catch (e: CancellationException) {
            throw e

        } catch (e: Exception) {
            Log.e("BibliotecaViewModel", "Error al actualizar las creaciones", e)

            _errorActualizacion.value = true
        }
    }

    fun restablecerEstadoErrorEliminacion() {
        _errorEliminacion.value = false
    }
    fun restablecerEstadoErrorActualizacion() {
        _errorActualizacion.value = false
    }
}