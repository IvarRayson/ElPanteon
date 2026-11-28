package com.example.elpanteon.ui.components.secciones

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.elpanteon.R
import com.example.elpanteon.ui.components.generalesUno.TituloSeccion

@Composable
fun NotasDios(
    nota: String,
    modifier: Modifier = Modifier
) {
    Column(
        modifier = modifier,
        verticalArrangement = Arrangement.spacedBy(26.dp)
    ) {
        TituloSeccion(stringResource(R.string.curiosidad))

        Text(
            text = nota,
            style = MaterialTheme.typography.bodyLarge.copy(
                lineHeight = 28.sp
            )
        )
    }
}