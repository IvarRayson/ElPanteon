package com.example.elpanteon.ui.components.generalesUno

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.pager.PagerState
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.KeyboardArrowLeft
import androidx.compose.material.icons.filled.KeyboardArrowRight
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.alpha
import androidx.compose.ui.res.stringResource
import com.example.elpanteon.R
import kotlinx.coroutines.launch

@Composable
fun PagerNavigation(pagerState: PagerState) {
    val scope = rememberCoroutineScope()

    if (pagerState.pageCount <= 1) return

    Row(
        modifier = Modifier
            .fillMaxWidth()
            .alpha(0.5f),
        horizontalArrangement = Arrangement.SpaceBetween
    ) {
        IconButton(
            enabled = pagerState.currentPage > 0,
            onClick = {
                scope.launch {
                    pagerState.animateScrollToPage(pagerState.currentPage - 1)
                }
            }
        ) {
            Icon(Icons.Default.KeyboardArrowLeft, stringResource(R.string.anterior))
        }

        IconButton(
            enabled = pagerState.currentPage < pagerState.pageCount - 1,
            onClick = {
                scope.launch {
                    pagerState.animateScrollToPage(pagerState.currentPage + 1)
                }
            }
        ) {
            Icon(Icons.Default.KeyboardArrowRight, stringResource(R.string.siguiente))
        }
    }
}