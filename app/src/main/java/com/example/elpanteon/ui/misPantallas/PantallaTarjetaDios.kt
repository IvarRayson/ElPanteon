package com.example.elpanteon.ui.misPantallas

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.unit.dp
import com.example.elpanteon.R
import com.example.elpanteon.data.local.entity.Dios
import com.example.elpanteon.data.local.entity.Mito
import com.example.elpanteon.ui.components.generalesUno.BackButton
import com.example.elpanteon.ui.components.generalesUno.TituloSeccion
import com.example.elpanteon.ui.components.secciones.AtributosDios
import com.example.elpanteon.ui.components.secciones.HistoriasDios
import com.example.elpanteon.ui.components.secciones.ImagenDios
import com.example.elpanteon.ui.components.secciones.NombreDios
import com.example.elpanteon.ui.components.secciones.NotasDios
import com.example.elpanteon.ui.components.secciones.ReinoDios

@Composable
fun PantallaTarjetaDios(
    dios: Dios,
    mitos: List<Mito>,
    diosFavorito: Boolean,
    mitosFavoritos: Set<Int>,
    onToggleDiosFavorito: () -> Unit,
    onToggleMitoFavorito: (Mito) -> Unit,
    volver: () -> Unit,
    modifier: Modifier = Modifier
) {

    Column(
        modifier = modifier
            .fillMaxSize()
            .padding(horizontal = 16.dp)
            .verticalScroll(rememberScrollState()),
        verticalArrangement = Arrangement.spacedBy(26.dp)
    ) {

        ImagenDios(
            dios = dios,
            diosFavorito = diosFavorito,
            onToggleFavorito = onToggleDiosFavorito
        )

        NombreDios(dios.nombre)

        // MITO
        TituloSeccion(stringResource(R.string.mitologia))

        if (mitos.isEmpty()) {
            Text(
                text = stringResource(R.string.sin_historias),
                style = MaterialTheme.typography.bodyLarge
            )
        } else {
            HistoriasDios(
                mitos = mitos,
                mitosFavoritos = mitosFavoritos,
                onToggleFavorito = onToggleMitoFavorito
            )
        }

        ReinoDios(dios.reino)

        AtributosDios(dios.atributo)

        if (!dios.nota.isNullOrBlank()) {
            NotasDios(dios.nota)
        }

        BackButton(
            volver = volver,
            textoBoton = stringResource(R.string.volver_atras),
            modifier = Modifier
                .fillMaxWidth()
                .padding(vertical = 16.dp)
        )
    }
}