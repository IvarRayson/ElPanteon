package com.example.elpanteon.ui.screens

import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import com.example.elpanteon.ui.misPantallas.CatalogoOfGods
import com.example.elpanteon.ui.viewmodel.DiosViewModel

// ViewModels, estados y eventos.

@Composable
fun ScreenGlosario(
    diosViewModel: DiosViewModel,
    onDiosClick: (Int) -> Unit
) {

    val dioses by diosViewModel.dioses.collectAsState()
    val originales = dioses.filter { !it.creadoPorUsuario }

    // GESTIONES
    CatalogoOfGods(
        dioses = originales,
        onDiosClick = { dios ->
            onDiosClick(dios.id)
        }
    )
}