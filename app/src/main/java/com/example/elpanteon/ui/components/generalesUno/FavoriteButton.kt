package com.example.elpanteon.ui.components.generalesUno

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Favorite
import androidx.compose.material.icons.outlined.FavoriteBorder
import androidx.compose.material3.Icon
import androidx.compose.material3.IconToggleButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.example.elpanteon.ui.theme.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.ui.res.stringResource
import com.example.elpanteon.R

@Composable
fun FavoriteButton(
    esFavorito: Boolean,
    onToggleFavorito: () -> Unit,
    modifier: Modifier = Modifier,
    texto: String? = null
) {
    Row(
        modifier = modifier,
        verticalAlignment = Alignment.CenterVertically,
    ) {
        //texto opcional
        if (texto != null) {
            Text(
                text = texto,
                style = MaterialTheme.typography.bodySmall,
                color = BlancoPanteon,
                modifier = Modifier
                    .background(
                        color = GrisOscuroPanteon.copy(alpha = 0.50f),
                        RoundedCornerShape(20.dp)
                    )
                    .padding(horizontal = 8.dp)
            )
        }

        IconToggleButton(
            checked = esFavorito,
            onCheckedChange = { onToggleFavorito() },
            modifier = Modifier
                .background(
                    color = GrisOscuroPanteon.copy(alpha = 0.50f),
                    shape = CircleShape
                )
        ) {
            Icon(
                imageVector = if (esFavorito)
                    Icons.Filled.Favorite
                else
                    Icons.Outlined.FavoriteBorder,
                contentDescription = if (esFavorito)
                    stringResource(R.string.quitar_de_favorito)
                else
                    stringResource(R.string.anadir_a_favorito),
                tint = if (esFavorito) RojoFavorito else BlancoPanteon
            )
        }
    }
}