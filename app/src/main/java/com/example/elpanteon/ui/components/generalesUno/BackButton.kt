package com.example.elpanteon.ui.components.generalesUno

import androidx.compose.material3.Button
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier

// COMPONENTE: BOTON RETORNO
@Composable
fun BackButton(
    volver: () -> Unit,
    textoBoton: String,
    modifier: Modifier = Modifier
){
    Button(
        onClick = volver,
        modifier = modifier
    ) {
        Text(textoBoton)
    }
}