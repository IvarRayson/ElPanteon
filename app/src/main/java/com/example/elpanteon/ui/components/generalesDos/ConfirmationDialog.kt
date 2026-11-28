package com.example.elpanteon.ui.components.generalesDos

import androidx.compose.material3.AlertDialog
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.stringResource
import com.example.elpanteon.R

@Composable
fun ConfirmationDialog(
    modifier: Modifier = Modifier,
    titulo: String,
    mensaje: String,
    onConfirmar: () -> Unit,
    textoConfirmar: String,
    onCancelar: () -> Unit,
    textoCancelar: String = stringResource(R.string.cancelar),
    colorConfirmar: Color = MaterialTheme.colorScheme.error
) {
    AlertDialog(
        modifier = modifier,
        onDismissRequest = onCancelar,
        title = { Text(titulo) },
        text = { Text(mensaje) },
        confirmButton = {
            TextButton(
                onClick = onConfirmar
            ) {
                Text(text = textoConfirmar, color = colorConfirmar)
            }
        },
        dismissButton = {
            TextButton(
                onClick = onCancelar
            ) {
                Text(textoCancelar)
            }
        },
    )
}