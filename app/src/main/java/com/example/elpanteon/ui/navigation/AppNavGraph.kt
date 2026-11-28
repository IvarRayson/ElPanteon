package com.example.elpanteon.ui.navigation

import androidx.compose.material3.SnackbarHostState
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.navigation.NavHostController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import com.example.elpanteon.ui.screens.*
import com.example.elpanteon.ui.viewmodel.DiosViewModel

@Composable
fun AppNavGraph(
    navController: NavHostController,
    diosViewModel: DiosViewModel,
    snackbarHostState: SnackbarHostState,
    modifier: Modifier = Modifier
) {
    NavHost(
        navController,
        startDestination = Inicio,
        modifier = modifier
    ) {
        composable<Inicio> {
            ScreenInicio(
                diosViewModel = diosViewModel,
                onGlosarioClick = { navController.navegarPrincipal(Glosario) },
                onCrearClick = {
                    navController.navigate(Crear) {
                        launchSingleTop = true
                    }
                },
                onTarjetaClick = { navController.navigate(TarjetaDios(it)) }
            )
        }

        composable<Glosario> {
            ScreenGlosario(
                diosViewModel = diosViewModel,
                onDiosClick = { navController.navigate(TarjetaDios(it)) }
            )
        }

        composable<Biblioteca> {
            ScreenBiblioteca(
                diosViewModel = diosViewModel,
                snackbarHostState = snackbarHostState,
                onVerDetalle = { navController.navigate(TarjetaDios(it)) }
            )
        }

        composable<Crear> {
            ScreenCrearDios(
                diosViewModel = diosViewModel,
                snackbarHostState = snackbarHostState,
                onGuardadoVolver = { navController.popBackStack() },
                onVolverClick = { navController.navigateUp() }
            )
        }

        composable<TarjetaDios> {
            ScreenTarjetaDios(
                snackbarHostState = snackbarHostState,
                onVolverClick = { navController.popBackStack() }
            )
        }
    }
}