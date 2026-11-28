package com.example.elpanteon.ui.misPantallas

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.grid.GridCells
import androidx.compose.foundation.lazy.grid.LazyVerticalGrid
import androidx.compose.foundation.lazy.grid.items
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.example.elpanteon.data.local.entity.Dios
import com.example.elpanteon.ui.components.cards.EstandarVCard

@Composable
fun CatalogoOfGods(
    dioses: List<Dios>,
    onDiosClick: (Dios) -> Unit,
    modifier: Modifier = Modifier
) {
    var seleccionado by rememberSaveable {
        mutableStateOf<Int?>(null)
    }

    LazyVerticalGrid(
        columns = GridCells.Fixed(2),
        modifier = modifier.fillMaxSize(),
        contentPadding = PaddingValues(8.dp),
        horizontalArrangement = Arrangement.spacedBy(8.dp),
        verticalArrangement = Arrangement.spacedBy(8.dp)
    ) {

        items(
            items = dioses,
            key = { it.id }
        ) { dios ->

            EstandarVCard(
                imagen = dios.imagen,
                modifier = Modifier
                    .width(160.dp)
                    .height(220.dp),

                texto = if (seleccionado == dios.id) {
                    dios.reino
                } else {
                    dios.nombre
                },

                onClick = {
                    onDiosClick(dios)
                },

                onLongClick = {
                    seleccionado = if (seleccionado == dios.id) {
                        null
                    } else {
                        dios.id
                    }
                }
            )
        }
    }
}