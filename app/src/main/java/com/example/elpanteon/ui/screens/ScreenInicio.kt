package com.example.elpanteon.ui.screens

import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import com.example.elpanteon.ui.misPantallas.PantallaInicio
import com.example.elpanteon.ui.viewmodel.DiosViewModel

@Composable
fun ScreenInicio(
    diosViewModel: DiosViewModel,
    onGlosarioClick: () -> Unit,
    onCrearClick: () -> Unit,
    onTarjetaClick: (Int) -> Unit
) {
    // ESTADOS
    val dioses by diosViewModel.dioses.collectAsState()
    val cargando by diosViewModel.cargando.collectAsState()

    // GESTIONES
    PantallaInicio(
        dioses = dioses,
        cargando = cargando,
        onGlosarioClick = onGlosarioClick,
        onCrearClick = onCrearClick,
        onTarjetaClick = { dios ->
            onTarjetaClick(dios.id)
        }
    )
}