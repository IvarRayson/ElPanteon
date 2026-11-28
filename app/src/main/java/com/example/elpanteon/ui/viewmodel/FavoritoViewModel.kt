package com.example.elpanteon.ui.viewmodel

import android.app.Application
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.viewModelScope
import com.example.elpanteon.data.AppDatabase
import com.example.elpanteon.data.local.entity.Dios
import com.example.elpanteon.data.local.entity.Mito
import com.example.elpanteon.data.repository.FavoritoRepository
import kotlinx.coroutines.channels.Channel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.collectLatest
import kotlinx.coroutines.flow.receiveAsFlow
import kotlinx.coroutines.launch
import kotlin.coroutines.cancellation.CancellationException

class FavoritoViewModel(application: Application) : AndroidViewModel(application) {

    private val database = AppDatabase.obtenerBaseDatos(application)

    private val repository = FavoritoRepository(
        favoritoDao = database.favoritoDao(),
        diosDao = database.diosDao(),
        mitoDao = database.mitoDao()
    )

    // RESULTADOS DE LAS OPERACIONES
    enum class ResultadoFavorito {
        ANADIDO,
        ELIMINADO,
        ERROR
    }

    private val _resultadoFavorito = Channel<ResultadoFavorito>(Channel.BUFFERED)
    val resultadoFavorito = _resultadoFavorito.receiveAsFlow()

    private val _diosesFavoritos = MutableStateFlow<List<Dios>>(emptyList())
    val diosesFavoritos: StateFlow<List<Dios>> = _diosesFavoritos

    private val _mitosFavoritos = MutableStateFlow<List<Mito>>(emptyList())
    val mitosFavoritos: StateFlow<List<Mito>> = _mitosFavoritos

    init {
        observarDiosesFavoritos()
        observarMitosFavoritos()
    }

    private fun observarDiosesFavoritos() {
        viewModelScope.launch {
            repository.observarDiosesFavoritos()
                .collectLatest { dioses ->
                    _diosesFavoritos.value = dioses
                }
        }
    }

    private fun observarMitosFavoritos() {
        viewModelScope.launch {
            repository.observarMitosFavoritos()
                .collectLatest { mitos ->
                    _mitosFavoritos.value = mitos
                }
        }
    }


    fun agregarDiosFavorito(dios: Dios) {
        ejecutarOperacion(ResultadoFavorito.ANADIDO) {
            repository.agregarDiosFavorito(dios)
        }
    }

    fun agregarMitoFavorito(mito: Mito) {
        ejecutarOperacion(ResultadoFavorito.ANADIDO) {
            repository.agregarMitoFavorito(mito)
        }
    }


    fun eliminarDiosFavorito(dios: Dios) {
        ejecutarOperacion(ResultadoFavorito.ELIMINADO) {
            repository.eliminarDiosFavorito(dios)
        }
    }

    fun eliminarMitoFavorito(mito: Mito) {
        ejecutarOperacion(ResultadoFavorito.ELIMINADO) {
            repository.eliminarMitoFavorito(mito)
        }
    }


    // GESTIONAR RESULTADO DE LA OPERACIÓN
    private fun ejecutarOperacion(
        resultado: ResultadoFavorito,
        operacion: suspend () -> Boolean
    ) {
        viewModelScope.launch {
            try {
                operacion()
                _resultadoFavorito.send(resultado)
            } catch (e: CancellationException) {
                throw e
            } catch (e: Exception) {
                _resultadoFavorito.send(ResultadoFavorito.ERROR)
            }
        }
    }
}