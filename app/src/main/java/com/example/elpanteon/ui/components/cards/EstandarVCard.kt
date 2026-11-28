package com.example.elpanteon.ui.components.cards

import androidx.compose.foundation.combinedClickable
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Card
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.unit.dp
import coil3.compose.AsyncImage
import com.example.elpanteon.R
import com.example.elpanteon.ui.theme.BlancoPanteon

@Composable
fun EstandarVCard(
    imagen: String?,
    modifier: Modifier = Modifier,
    texto: String? = null,
    onClick: (() -> Unit)? = null,
    onLongClick: (() -> Unit)? = null,

) {
    Card(
        modifier = modifier
            .size(width = 160.dp, height = 110.dp)
            .then(
                if (onClick != null ||  onLongClick != null) {
                    Modifier.combinedClickable( onClick = onClick?:{}, onLongClick = onLongClick )
                }
                else Modifier
            ),
        shape = RoundedCornerShape(12.dp)
    ) {
        Box(
            modifier = Modifier.fillMaxSize()
        ) {
            AsyncImage(
                model = imagen,
                contentDescription = null,
                contentScale = ContentScale.Crop,
                placeholder = painterResource(R.drawable.alternativa),
                error = painterResource(R.drawable.alternativa_b_n),
                fallback = painterResource(R.drawable.biograma),
                modifier = Modifier.fillMaxSize()
            )

            if (!texto.isNullOrBlank()) {
                Text(
                    text = texto,
                    style = MaterialTheme.typography.titleLarge,
                    modifier = Modifier
                        .align(Alignment.BottomCenter)
                        .padding(6.dp),
                    color = BlancoPanteon
                )
            }
        }
    }
}