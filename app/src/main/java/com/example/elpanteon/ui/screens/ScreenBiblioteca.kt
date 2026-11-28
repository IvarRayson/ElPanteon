package com.example.elpanteon.ui.screens

import androidx.compose.material3.SnackbarDuration
import androidx.compose.material3.SnackbarHostState
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.ui.res.stringResource
import androidx.lifecycle.viewmodel.compose.viewModel
import com.example.elpanteon.R
import com.example.elpanteon.ui.misPantallas.PantallaBiblioteca
import com.example.elpanteon.ui.viewmodel.BibliotecaViewModel
import com.example.elpanteon.ui.viewmodel.DiosViewModel
import com.example.elpanteon.ui.viewmodel.FavoritoViewModel
import kotlinx.coroutines.launch

@Composable
fun ScreenBiblioteca(
    snackbarHostState: SnackbarHostState,
    diosViewModel: DiosViewModel,
    onVerDetalle: (Int) -> Unit
) {
    // VIEWMODELS
    val favViewModel: FavoritoViewModel = viewModel()
    val bViewModel: BibliotecaViewModel = viewModel()

    // ESTADOS
    val diosesFavoritos by favViewModel.diosesFavoritos.collectAsState()
    val diosesCreados by bViewModel.diosesCreados.collectAsState()
    val errorEliminacion by bViewModel.errorEliminacion.collectAsState()
    val errorActualizacion by bViewModel.errorActualizacion.collectAsState()

    // MENSAJES
    val mensajeErrorEliminacion = stringResource(R.string.error_al_eliminar)
    val mensajeErrorActualizacion = stringResource(R.string.error_al_actualizar)
    val mensajeEliminado = stringResource(R.string.eliminado)

    // SNACKBAR
    val scope = rememberCoroutineScope()

    // ACTUALIZAR CREACIONES
    LaunchedEffect(Unit) {
        bViewModel.cargarCreados()
    }

    LaunchedEffect(errorEliminacion) {
        if (errorEliminacion) {
            snackbarHostState.showSnackbar(
                message = mensajeErrorEliminacion,
                withDismissAction = true,
                duration = SnackbarDuration.Long
            )

            bViewModel.restablecerEstadoErrorEliminacion()
        }
    }

    LaunchedEffect(errorActualizacion) {
        if (errorActualizacion) {
            snackbarHostState.showSnackbar(
                message = mensajeErrorActualizacion,
                withDismissAction = true,
                duration = SnackbarDuration.Long
            )

            bViewModel.restablecerEstadoErrorActualizacion()
        }
    }

    // GESTIONES
    PantallaBiblioteca(
        diosesFavoritos = diosesFavoritos,
        diosesCreados = diosesCreados,

        onVerDetalle = { dios ->
            onVerDetalle(dios.id)
        },

        onEliminarFavorito = { dios ->
            favViewModel.eliminarDiosFavorito(dios)

            scope.launch {
                snackbarHostState.showSnackbar(
                    message = mensajeEliminado,
                    duration = SnackbarDuration.Short
                )
            }
        },

        onEliminarCreacion = { dios ->
            bViewModel.eliminarCreacion(dios)
            diosViewModel.cargarDioses()

            scope.launch {
                snackbarHostState.showSnackbar(
                    message = mensajeEliminado,
                    duration = SnackbarDuration.Short
                )
            }
        }
    )
}