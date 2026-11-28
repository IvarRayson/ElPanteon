package com.example.elpanteon.ui.misPantallas

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.unit.dp
import com.example.elpanteon.R
import com.example.elpanteon.data.local.entity.Dios
import com.example.elpanteon.ui.components.cards.EstandarVCard
import com.example.elpanteon.ui.components.generalesDos.ButtonsActions
import com.example.elpanteon.ui.components.generalesDos.ComponenteMoreVert
import com.example.elpanteon.ui.components.generalesDos.ConfirmationDialog
import com.example.elpanteon.ui.components.generalesUno.ListaHorizontal
import com.example.elpanteon.ui.components.generalesUno.TituloSeccion
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material3.Surface

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun PantallaBiblioteca(
    diosesFavoritos: List<Dios>,
    diosesCreados: List<Dios>,
    onEliminarFavorito: (Dios) -> Unit,
    onEliminarCreacion: (Dios) -> Unit,
    onVerDetalle: (Dios) -> Unit,
    modifier: Modifier = Modifier
) {

    // almacenar dios seleccionado para AlertDialog
    var diosParaEliminarId by rememberSaveable { mutableStateOf<Int?>(null) }

    val diosParaEliminar = diosesCreados.find { it.id == diosParaEliminarId }

    // ALERTDIALOG
    diosParaEliminar?.let { dios ->
        ConfirmationDialog(
            titulo = stringResource(R.string.eliminar_creacion),
            mensaje = stringResource(
                R.string.confirmar_eliminacion_creacion,
                dios.nombre
            ),
            onConfirmar = {
                diosParaEliminarId = null
                onEliminarCreacion(dios)
            },
            textoConfirmar = stringResource(R.string.eliminar),
            onCancelar = {
                diosParaEliminarId = null
            }
        )
    }

    Column(
        modifier = modifier
            .fillMaxSize()
            .padding(horizontal = 16.dp),
        verticalArrangement = Arrangement.spacedBy(24.dp)
    ) {

        Spacer(modifier = Modifier.height(8.dp))

        // DIOSES FAVORITOS

        TituloSeccion(stringResource(R.string.titulo_en_favoritos))

        if (diosesFavoritos.isEmpty()) {
            Text(stringResource(R.string.sin_favoritos))

        } else {

            ListaHorizontal(
                elementos = diosesFavoritos,
                clave = { it.id }
            ) { dios ->

                Column(
                    horizontalAlignment = Alignment.CenterHorizontally
                ) {
                    EstandarVCard(
                        imagen = dios.imagen,
                        modifier = Modifier
                            .width(160.dp)
                            .height(150.dp)
                    )

                    ButtonsActions(
                        onDetalle = {
                            onVerDetalle(dios)
                        },
                        onEliminar = {
                            onEliminarFavorito(dios)
                        }
                    )
                }
            }
        }

        // MIS CREACIONES

        TituloSeccion(stringResource(R.string.titulo_en_creaciones))

        if (diosesCreados.isEmpty()) {
            Text(stringResource(R.string.sin_creaciones))

        } else {

            ListaHorizontal(
                elementos = diosesCreados,
                modifier = Modifier.fillMaxWidth(),
                clave = { it.id }
            ) { dios ->

                Box {

                    EstandarVCard(
                        imagen = dios.imagen,
                        texto = dios.nombre,
                        modifier = Modifier
                            .width(160.dp)
                            .height(150.dp)
                    )

                    Surface(
                        modifier = Modifier
                            .align(Alignment.TopEnd)
                            .padding(6.dp)
                            .size(32.dp),
                        shape = CircleShape,
                        color = MaterialTheme.colorScheme.surface.copy(
                            alpha = 0.85f
                        )
                    ) {
                        ComponenteMoreVert(
                            onVerDetalle = {
                                onVerDetalle(dios)
                            },
                            onEliminar = {
                                diosParaEliminarId = dios.id
                            }
                        )
                    }
                }
            }
        }
    }
}