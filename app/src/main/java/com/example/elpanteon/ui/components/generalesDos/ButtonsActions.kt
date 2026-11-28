package com.example.elpanteon.ui.components.generalesDos

import androidx.compose.foundation.layout.Row
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import com.example.elpanteon.R

@Composable
fun ButtonsActions(
    onDetalle: () -> Unit,
    onEliminar: () -> Unit,
    modifier: Modifier = Modifier
) {
    Row(modifier = modifier) {
        TextButton(
            onClick = onDetalle
        ) {
            Text(stringResource(R.string.detalles))
        }

        TextButton(
            onClick = onEliminar
        ) {
            Text(
                text = stringResource(R.string.eliminar),
                color = MaterialTheme.colorScheme.error
            )
        }
    }
}