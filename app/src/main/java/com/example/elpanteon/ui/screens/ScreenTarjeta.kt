package com.example.elpanteon.ui.screens

import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.unit.dp
import androidx.lifecycle.viewmodel.compose.viewModel
import com.example.elpanteon.R
import com.example.elpanteon.ui.components.generalesUno.BackButton
import com.example.elpanteon.ui.misPantallas.PantallaTarjetaDios
import com.example.elpanteon.ui.viewmodel.FavoritoViewModel
import com.example.elpanteon.ui.viewmodel.TarjetaDiosViewModel

@Composable
fun ScreenTarjetaDios(
    snackbarHostState: SnackbarHostState,
    onVolverClick: () -> Unit
) {
    // VIEWMODELS
    val tarjetaViewModel: TarjetaDiosViewModel = viewModel()
    val favoritoViewModel: FavoritoViewModel = viewModel()

    // ESTADOS
    val dios = tarjetaViewModel.dios.collectAsState().value
    val mitos by tarjetaViewModel.mitos.collectAsState()
    val cargando by tarjetaViewModel.cargando.collectAsState()

    val diosId = tarjetaViewModel.diosId

    val diosesFavoritos by favoritoViewModel.diosesFavoritos.collectAsState()
    val mitosFavoritosLista by favoritoViewModel.mitosFavoritos.collectAsState()

    // MENSAJES
    val anadidoAFavoritos = stringResource(R.string.anadido_a_favoritos)
    val eliminadoDeFavoritos = stringResource(R.string.eliminado_de_favoritos)
    val errorFavoritos = stringResource(R.string.error_favoritos)

    // OBSERVAR RESULTADOS DE FAVORITOS
    LaunchedEffect(
        anadidoAFavoritos,
        eliminadoDeFavoritos,
        errorFavoritos
    ) {
        favoritoViewModel.resultadoFavorito.collect { resultado ->

            val mensaje = when (resultado) {
                FavoritoViewModel.ResultadoFavorito.ANADIDO ->
                    anadidoAFavoritos

                FavoritoViewModel.ResultadoFavorito.ELIMINADO ->
                    eliminadoDeFavoritos

                FavoritoViewModel.ResultadoFavorito.ERROR ->
                    errorFavoritos
            }

            snackbarHostState.showSnackbar(
                message = mensaje,
                duration = SnackbarDuration.Short
            )
        }
    }

    // FAVORITOS
    val diosFavorito = diosesFavoritos.any { it.id == diosId }

    val mitosFavoritos = mitosFavoritosLista
        .map { it.id }
        .toSet()

    // PRESENTACIÓN
    when {
        cargando -> {

            Box(
                modifier = Modifier.fillMaxSize(),
                contentAlignment = Alignment.Center
            ) {
                CircularProgressIndicator()
            }
        }

        dios != null -> {

            // GESTIONES
            PantallaTarjetaDios(
                dios = dios,
                mitos = mitos,
                diosFavorito = diosFavorito,
                mitosFavoritos = mitosFavoritos,

                onToggleDiosFavorito = {
                    if (diosFavorito) {
                        favoritoViewModel.eliminarDiosFavorito(dios)
                    } else {
                        favoritoViewModel.agregarDiosFavorito(dios)
                    }
                },

                onToggleMitoFavorito = { mito ->
                    if (mitosFavoritos.contains(mito.id)) {
                        favoritoViewModel.eliminarMitoFavorito(mito)
                    } else {
                        favoritoViewModel.agregarMitoFavorito(mito)
                    }
                },

                volver = onVolverClick
            )
        }

        else -> {

            Column(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(24.dp),
                horizontalAlignment = Alignment.CenterHorizontally,
                verticalArrangement = Arrangement.Center
            ) {

                Text(stringResource(R.string.dios_no_encontrado))

                BackButton(
                    volver = onVolverClick,
                    textoBoton = stringResource(R.string.volver_atras),
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(vertical = 16.dp)
                )
            }
        }
    }
}