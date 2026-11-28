package com.example.elpanteon.ui.components.generalesDos

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.selection.selectable
import androidx.compose.foundation.selection.selectableGroup
import androidx.compose.material3.RadioButton
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.semantics.Role

@Composable
fun SelectReino(
    reinoSeleccionado: String,
    onReinoSeleccionado: (String) -> Unit,
    modifier: Modifier = Modifier
) {
    val reinos = listOf(
        "Asgard", "Vanaheim", "Alfheim",
        "Midgard", "Jötunheimr", "Svartalfheim",
        "Niflheim", "Muspelheim", "Helheim"
    )

    Row(
        modifier = modifier.fillMaxWidth().selectableGroup()
    ) {
        reinos.chunked(5).forEach { columna ->
            Column(modifier = Modifier.weight(1f)) {
                columna.forEach { reino ->
                    Row(
                        modifier = Modifier
                            .fillMaxWidth()
                            .selectable(
                                selected = reinoSeleccionado == reino,
                                onClick = { onReinoSeleccionado(reino) },
                                role = Role.RadioButton
                            ),
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        RadioButton(
                            selected = reinoSeleccionado == reino,
                            onClick = null
                        )

                        Text(text = reino)
                    }
                }
            }
        }
    }
}