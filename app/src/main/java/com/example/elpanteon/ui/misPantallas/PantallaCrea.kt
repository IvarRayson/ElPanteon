package com.example.elpanteon.ui.misPantallas

import androidx.activity.compose.BackHandler
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.TextButton
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.Button
import androidx.compose.material3.ElevatedCard
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.unit.dp
import com.example.elpanteon.R
import com.example.elpanteon.data.local.entity.Dios
import com.example.elpanteon.ui.components.generalesDos.SelectReino

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun PantallaCrearDios(
    onGuardarDios: (Dios) -> Unit,
    onVolverClick: () -> Unit,
    guardando: Boolean,
    modifier: Modifier = Modifier
) {
    var nombre by rememberSaveable { mutableStateOf("") }
    var reino by rememberSaveable { mutableStateOf("") }
    var atributo by rememberSaveable { mutableStateOf("") }
    var nota by rememberSaveable { mutableStateOf("") }
    var imagen by rememberSaveable { mutableStateOf("") }

    // CAMBIOS SIN GUARDAR
    var mostrarAviso by rememberSaveable { mutableStateOf(false) }

    val hayCambios = listOf( nombre, reino, atributo, nota, imagen ).any { it.isNotEmpty() }

    // CAMBIOS Y CONTROL DE ELLOS
    BackHandler {
        if (!guardando) {
            if (hayCambios) {
                mostrarAviso = true
            } else {
                onVolverClick()
            }
        }
    }

    if (mostrarAviso && !guardando) {
        AlertDialog(
            onDismissRequest = {
                mostrarAviso = false
            },
            title = {
                Text(stringResource(R.string.cambios_sin_guardar))
            },
            text = {
                Text(stringResource(R.string.confirmar_descartar_cambios))
            },
            confirmButton = {
                TextButton(
                    onClick = {
                        mostrarAviso = false
                        onVolverClick()
                    }
                ) {
                    Text(stringResource(R.string.descartar_cambios))
                }
            },
            dismissButton = {
                TextButton(
                    onClick = {
                        mostrarAviso = false
                    }
                ) {
                    Text(stringResource(R.string.seguir_editando))
                }
            }
        )
    }

    val formularioValido = nombre.isNotBlank() &&
            atributo.isNotBlank() &&
            reino.isNotBlank() &&
            imagen.isNotBlank()

    Column(
        modifier = modifier
            .fillMaxSize()
            .padding(16.dp)
            .verticalScroll(rememberScrollState()),
        verticalArrangement = Arrangement.spacedBy(16.dp)
    ) {

        ElevatedCard(
            modifier = Modifier.fillMaxWidth()
        ) {
            Column(
                modifier = Modifier.padding(20.dp),
                verticalArrangement = Arrangement.spacedBy(16.dp)
            ) {
                Text(
                    text = stringResource(R.string.nueva_tarjeta_dios),
                    style = MaterialTheme.typography.headlineMedium
                )

                // IMAGEN
                OutlinedTextField(
                    value = imagen,
                    onValueChange = { imagen = it },
                    label = {
                        Text(stringResource(R.string.imagen_url))
                    },
                    placeholder = {
                        Text(stringResource(R.string.ejemplo_url_imagen))
                    },
                    modifier = Modifier.fillMaxWidth(),
                    singleLine = true
                )

                // NOMBRE
                OutlinedTextField(
                    value = nombre,
                    onValueChange = { nombre = it },
                    label = {
                        Text(stringResource(R.string.nombre_dios))
                    },
                    modifier = Modifier.fillMaxWidth(),
                    singleLine = true
                )

                Text(text = stringResource(R.string.escoge_un_reino))

                // REINO
                SelectReino(
                    reinoSeleccionado = reino,
                    onReinoSeleccionado = { reino = it }
                )

                // ATRIBUTOS
                OutlinedTextField(
                    value = atributo,
                    onValueChange = { atributo = it },
                    label = {
                        Text(stringResource(R.string.atributos))
                    },
                    modifier = Modifier.fillMaxWidth(),
                    minLines = 2
                )

                // NOTAS
                OutlinedTextField(
                    value = nota,
                    onValueChange = { nota = it },
                    label = {
                        Text(stringResource(R.string.nota_curiosidad))
                    },
                    modifier = Modifier.fillMaxWidth(),
                    minLines = 3
                )
            }
        }

        // BOTÓN GUARDAR
        Button(
            onClick = {
                val nuevoDios = Dios(
                    nombre = nombre.trim(),
                    atributo = atributo.trim(),
                    reino = reino.trim(),
                    nota = nota.trim().ifBlank { null },
                    imagen = imagen.trim()
                )

                onGuardarDios(nuevoDios)
            },
            enabled = formularioValido && !guardando,
            modifier = Modifier.fillMaxWidth()
        ) {
            Text(
                text = stringResource(
                    if (guardando) R.string.guardando
                    else R.string.guardar
                )
            )
        }

        Text(
            text = stringResource(R.string.completar_creacion),
            style = MaterialTheme.typography.bodySmall,
            modifier = Modifier.align(Alignment.CenterHorizontally)
        )
    }
}