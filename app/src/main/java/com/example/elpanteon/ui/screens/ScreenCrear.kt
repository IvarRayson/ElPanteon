package com.example.elpanteon.ui.screens

import androidx.compose.material3.SnackbarDuration
import androidx.compose.material3.SnackbarHostState
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.res.stringResource
import androidx.lifecycle.viewmodel.compose.viewModel
import com.example.elpanteon.R
import com.example.elpanteon.ui.misPantallas.PantallaCrearDios
import com.example.elpanteon.ui.viewmodel.CrearDiosViewModel
import com.example.elpanteon.ui.viewmodel.DiosViewModel

@Composable
fun ScreenCrearDios(
    snackbarHostState: SnackbarHostState,
    diosViewModel: DiosViewModel,
    onGuardadoVolver: () -> Unit,
    onVolverClick: () -> Unit
) {
    // VIEWMODEL
    val crearViewModel: CrearDiosViewModel = viewModel()

    // ESTADOS
    val guardando by crearViewModel.guardando.collectAsState()
    val diosGuardado by crearViewModel.diosGuardado.collectAsState()
    val errorGuardado by crearViewModel.errorGuardado.collectAsState()

    // MENSAJES
    val mensajeGuardado = stringResource(R.string.creado)
    val mensajeError = stringResource(R.string.error_al_crear)

    // GUARDADO CORRECTO
    LaunchedEffect(diosGuardado) {
        if (diosGuardado) {

            diosViewModel.cargarDioses()

            snackbarHostState.showSnackbar(
                message = mensajeGuardado,
                duration = SnackbarDuration.Short
            )

            crearViewModel.restablecerEstadoGuardado()

            onGuardadoVolver()
        }
    }

    // ERROR DE GUARDADO
    LaunchedEffect(errorGuardado) {
        if (errorGuardado) {
            snackbarHostState.showSnackbar(
                message = mensajeError,
                withDismissAction = true,
                duration = SnackbarDuration.Long
            )

            crearViewModel.restablecerEstadoErrorGuardado()
        }
    }

    // GESTIONES
    PantallaCrearDios(
        onGuardarDios = { nuevoDios ->
            crearViewModel.guardarDios(nuevoDios)
        },
        onVolverClick = onVolverClick,
        guardando = guardando || diosGuardado
    )
}