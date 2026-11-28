package com.example.elpanteon.ui.misPantallas

import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.lazy.rememberLazyListState
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.em
import androidx.compose.ui.unit.sp
import com.example.elpanteon.R
import com.example.elpanteon.data.local.entity.Dios
import com.example.elpanteon.ui.components.cards.EstandarVCard
import com.example.elpanteon.ui.components.cards.HCard
import com.example.elpanteon.ui.components.generalesUno.ExpandSearchBar
import com.example.elpanteon.ui.components.generalesUno.ListaHorizontal

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun PantallaInicio(
    dioses: List<Dios>,
    cargando: Boolean,
    onGlosarioClick: () -> Unit,
    onTarjetaClick: (Dios) -> Unit,
    onCrearClick: () -> Unit,
    modifier: Modifier = Modifier
) {
    val reinos = remember(dioses) { dioses.distinctBy { it.reino } }

    val listaEstado = rememberLazyListState()

    var busqueda by rememberSaveable { mutableStateOf("") }
    var searchActive by remember { mutableStateOf(false) }

    val diosesFiltrados = remember(dioses, busqueda) {
        dioses.filter { it.nombre.contains(busqueda, ignoreCase = true) }
    }

    Column(
        modifier = modifier
            .fillMaxSize()
    ) {

        // YGGDRASIL
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 16.dp),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.SpaceBetween
        ) {

            TextButton(
                onClick = onCrearClick
            ) {
                Text(
                    text = stringResource(R.string.yggdrasil),
                    style = MaterialTheme.typography.headlineLarge
                )
            }

            Text(
                text = stringResource(R.string.los_nueve_mundos),
                fontSize = 11.sp,
                letterSpacing = 0.18.em,
                color = MaterialTheme.colorScheme.secondary
            )
        }

        // REINOS

        ListaHorizontal(
            elementos = reinos,
            clave = { it.id }
        ) { dios ->

            Column(
                horizontalAlignment = Alignment.CenterHorizontally
            ) {
                EstandarVCard(
                    imagen = dios.imagen,
                    modifier = Modifier
                        .width(160.dp)
                        .height(150.dp),
                    texto = dios.reino
                )
            }
        }

        // BUSCADOR

        ExpandSearchBar(
            busqueda = busqueda,
            alCambiarBusqueda = { texto ->
                busqueda = texto
            },
            sugerencias = diosesFiltrados
                .take(2)
                .map { it.nombre },
            cargando = cargando,
            alBuscar = { texto ->
                busqueda = texto
                searchActive = false
            },
            alSeleccionarSugerencia = { nombre ->
                busqueda = nombre
                searchActive = false

                dioses.firstOrNull {
                    it.nombre == nombre
                }?.let { dios ->
                    onTarjetaClick(dios)
                }
            },
            alVolver = {
                busqueda = ""
                searchActive = false
            },
            textoIndicativo = stringResource(R.string.buscar_leyenda),
            modifier = Modifier
                .fillMaxWidth()
                .padding(
                    horizontal = 12.dp,
                    vertical = 8.dp
                )
            //permitirExpansion = true
        )

        // GLOSARIO Y CARDS

        LazyColumn(
            state = listaEstado,
            modifier = Modifier
                .fillMaxWidth()
                .height(98.dp + 110.dp * 3),
            contentPadding = PaddingValues(12.dp),
            verticalArrangement = Arrangement.spacedBy(10.dp)
        ) {

            item {
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(horizontal = 8.dp),
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.SpaceBetween
                ) {
                    Text(
                        text = stringResource(R.string.glosario),
                        style = MaterialTheme.typography.headlineLarge,
                        modifier = Modifier
                            .padding(vertical = 8.dp)
                            .clickable(onClick = onGlosarioClick),
                        color = MaterialTheme.colorScheme.onSurface
                    )

                    Text(
                        text = stringResource(R.string.leyendas_principales),
                        fontSize = 11.sp,
                        letterSpacing = 0.18.em,
                        color = MaterialTheme.colorScheme.secondary
                    )
                }
            }

            when {
                cargando -> item {
                    CircularProgressIndicator()
                }

                diosesFiltrados.isEmpty() -> item {
                    Text(stringResource(R.string.dioses_no_encontrados))
                }

                else -> items(
                    items = diosesFiltrados,
                    key = { it.id }
                ) { dios ->

                    HCard(
                        dios = dios,
                        onClick = { onTarjetaClick(dios) }
                    )
                }
            }
        }
    }
}