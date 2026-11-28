package com.example.elpanteon.ui.components.secciones

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.pager.HorizontalPager
import androidx.compose.foundation.pager.rememberPagerState
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import com.example.elpanteon.data.local.entity.Mito
import com.example.elpanteon.ui.components.generalesUno.FavoriteButton
import com.example.elpanteon.ui.components.generalesUno.PagerNavigation

@Composable
fun HistoriasDios(
    mitos: List<Mito>,
    mitosFavoritos: Set<Int>,
    onToggleFavorito: (Mito) -> Unit,
    modifier: Modifier = Modifier
) {
    val pagerState = rememberPagerState(
        pageCount = { mitos.size }
    )

    Column(modifier = modifier.fillMaxWidth()) {

        HorizontalPager(
            state = pagerState,
            modifier = modifier.fillMaxWidth(),
            verticalAlignment = Alignment.Top,
            pageSpacing = 16.dp
        ) { pagina ->

            val mito = mitos[pagina]

            Column(
                modifier = Modifier.fillMaxWidth(),
                verticalArrangement = Arrangement.spacedBy(26.dp)
            ) {
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Text(
                        text = mito.titulo,
                        style = MaterialTheme.typography.titleMedium,
                        fontWeight = FontWeight.SemiBold,
                        modifier = Modifier.weight(1f)
                    )

                    FavoriteButton(
                        esFavorito = mitosFavoritos.contains(mito.id),
                        onToggleFavorito = {
                            onToggleFavorito(mito)
                        }
                    )
                }

                Text(
                    text = mito.historia,
                    style = MaterialTheme.typography.bodyLarge
                )
            }
        }

        PagerNavigation(pagerState)
    }
}