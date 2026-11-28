package com.example.elpanteon.ui.components.secciones

import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import com.example.elpanteon.R

@Composable
fun ReinoDios(
    reino: String,
    modifier: Modifier = Modifier
) {
    Text(
        text = stringResource(R.string.reino, reino),
        modifier = modifier,
        style = MaterialTheme.typography.bodyLarge,
        fontWeight = FontWeight.SemiBold
    )
}