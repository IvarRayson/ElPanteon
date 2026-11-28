package com.example.elpanteon.ui.components.secciones

import androidx.compose.foundation.layout.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.unit.dp
import coil3.compose.AsyncImage
import com.example.elpanteon.R
import com.example.elpanteon.data.local.entity.Dios
import com.example.elpanteon.ui.components.generalesUno.FavoriteButton

// COMPONENTE: IMAGEN con FAVORITO

@Composable
fun ImagenDios(
    dios: Dios,
    diosFavorito: Boolean,
    onToggleFavorito: () -> Unit,
    modifier: Modifier = Modifier
) {
    Box(
        modifier = modifier
            .fillMaxWidth()
            .height(600.dp)
    ) {
        AsyncImage(
            model = dios.imagen,
            contentDescription = stringResource(R.string.imagen_de_leyenda, dios.nombre),
            contentScale = ContentScale.Fit,
            placeholder = painterResource(R.drawable.alternativa),
            error = painterResource(R.drawable.alternativa_b_n),
            fallback = painterResource(R.drawable.biograma),
            modifier = Modifier.fillMaxSize()
        )

        FavoriteButton(
            esFavorito = diosFavorito,
            onToggleFavorito = onToggleFavorito,
            texto = stringResource(R.string.favorito),
            modifier = Modifier
                .align(Alignment.TopEnd)
                .padding(16.dp)
        )
    }
}