package com.example.elpanteon.ui.components.generalesUno

import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.heightIn
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material.icons.filled.Search
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.ElevatedCard
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.unit.dp
import com.example.elpanteon.R

@Composable
fun ExpandSearchBar(
    busqueda: String,
    alCambiarBusqueda: (String) -> Unit,
    sugerencias: List<String>,
    cargando: Boolean,
    alBuscar: (String) -> Unit,
    alSeleccionarSugerencia: (String) -> Unit,
    alVolver: () -> Unit,
    modifier: Modifier = Modifier,
    textoIndicativo: String = stringResource(R.string.buscar_indicativo),
    //permitirExpansion: Boolean = true
    searchActive: Boolean = true
) {
    var expandida by remember { mutableStateOf(false) }

    Column(
        modifier = modifier.fillMaxWidth()
    ) {

        OutlinedTextField(
            // ESCRITURA y EXPANSION
            value = busqueda,
            onValueChange = {
                alCambiarBusqueda(it)
                expandida = searchActive
            },

            modifier = Modifier.fillMaxWidth(),
            singleLine = true,
            placeholder = {
                Text(textoIndicativo)
            },
            //Forma redondeada
            shape = RoundedCornerShape(50),

            // FLECHA IZQUIERDA
            leadingIcon = {
                IconButton(
                    onClick = {
                        expandida = false
                        alVolver()
                    }
                ) {
                    Icon(
                        imageVector = Icons.AutoMirrored.Filled.ArrowBack,
                        contentDescription = stringResource(R.string.volver)
                    )
                }
            },

            // LUPA O INDICADOR DE CARGA
            trailingIcon = {
                if (cargando) {
                    CircularProgressIndicator(
                        modifier = Modifier.size(22.dp),
                        strokeWidth = 2.dp
                    )
                } else {
                    IconButton(
                        onClick = {
                            expandida = false
                            alBuscar(busqueda)
                        }
                    ) {
                        Icon(
                            imageVector = Icons.Default.Search,
                            contentDescription = stringResource(R.string.buscar)
                        )
                    }
                }
            }

        )

        // LISTA DE SUGERENCIAS

        if (expandida && sugerencias.isNotEmpty()) {

            ElevatedCard(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(top = 8.dp),
                shape = RoundedCornerShape(20.dp)
            ) {

                LazyColumn(
                    modifier = Modifier.heightIn(max = 280.dp)
                ) {

                    items(sugerencias) { sugerencia ->

                        Row(
                            modifier = Modifier
                                .fillMaxWidth()
                                .clickable {
                                    expandida = false
                                    alSeleccionarSugerencia( sugerencia )
                                }
                                .padding(16.dp),
                            verticalAlignment = Alignment.CenterVertically
                        ) {

                            Icon(
                                imageVector = Icons.Default.Search,
                                contentDescription = null
                            )

                            Spacer(
                                modifier = Modifier.width(12.dp)
                            )

                            Text(
                                text = sugerencia,
                                style = MaterialTheme.typography.bodyLarge
                            )
                        }
                    }
                }
            }
        }
    }
}