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

class CrearDiosViewModel (application: Application) : AndroidViewModel(application) {

    private val database = AppDatabase.obtenerBaseDatos(application)

    private val repository = DiosRepository(
        diosDao = database.diosDao(),
        database = database
    )

    private val _guardando = MutableStateFlow(false)
    val guardando: StateFlow<Boolean> = _guardando

    private val _diosGuardado = MutableStateFlow(false)
    val diosGuardado: StateFlow<Boolean> = _diosGuardado

    private val _errorGuardado = MutableStateFlow(false)
    val errorGuardado: StateFlow<Boolean> = _errorGuardado


    fun guardarDios(dios: Dios) {
        if (_guardando.value || _diosGuardado.value) return

        _guardando.value = true
        _diosGuardado.value = false
        _errorGuardado.value = false

        viewModelScope.launch {
            try {
                repository.insertar(dios.copy(creadoPorUsuario = true))
                _diosGuardado.value = true

            }  catch (e: CancellationException) {
                throw e

            } catch (e: Exception) {
                Log.e("CrearDiosViewModel", "Error al guardar el dios", e)

                _errorGuardado.value = true

            } finally {
                _guardando.value = false
            }
        }
    }

    fun restablecerEstadoGuardado() {
        _diosGuardado.value = false
    }

    fun restablecerEstadoErrorGuardado() {
        _errorGuardado.value = false
    }
}