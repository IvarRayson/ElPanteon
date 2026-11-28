package com.example.elpanteon.ui.navigation

import android.util.Log
import androidx.activity.compose.LocalOnBackPressedDispatcherOwner
import androidx.compose.foundation.layout.*
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material.icons.filled.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import androidx.navigation.NavController
import androidx.navigation.NavDestination.Companion.hasRoute
import androidx.navigation.compose.currentBackStackEntryAsState
import androidx.navigation.compose.rememberNavController
import com.example.elpanteon.R
import com.example.elpanteon.ui.viewmodel.DiosViewModel
import androidx.compose.ui.unit.dp
import kotlinx.coroutines.launch

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun AppRoot(diosViewModel: DiosViewModel) {
    val navController = rememberNavController()
    val entrada by navController.currentBackStackEntryAsState()
    val destino = entrada?.destination
    val inicio = destino?.hasRoute<Inicio>() == true
    val glosario = destino?.hasRoute<Glosario>() == true
    val biblioteca = destino?.hasRoute<Biblioteca>() == true
    val crear = destino?.hasRoute<Crear>() == true
    val dispatcher = LocalOnBackPressedDispatcherOwner.current?.onBackPressedDispatcher
    val snackbarHostState = remember { SnackbarHostState() }
    // DRAWER
    val drawerState = rememberDrawerState( initialValue = DrawerValue.Closed )
    val scope = rememberCoroutineScope()

    // OBSERVADOR DE NAVEGACIÓN
    DisposableEffect(navController) {
        val listener = NavController.OnDestinationChangedListener { _, actual, _ ->
            Log.d("NAV", "Ahora en: ${actual.route}")
        }
        navController.addOnDestinationChangedListener(listener)
        onDispose { navController.removeOnDestinationChangedListener(listener) }
    }

    //MENU LATERAL
    ModalNavigationDrawer(
        drawerState = drawerState,
        gesturesEnabled = inicio || glosario || biblioteca,
        drawerContent = {

            ModalDrawerSheet {

                Text(
                    text = stringResource(R.string.app_name),
                    style = MaterialTheme.typography.headlineMedium,
                    modifier = Modifier.padding(24.dp)
                )

                HorizontalDivider()

                Spacer(modifier = Modifier.height(12.dp))

                // INICIO
                NavigationDrawerItem(
                    label = { Text(stringResource(R.string.inicio)) },
                    icon = { Icon(Icons.Default.Home, null) },
                    selected = inicio,
                    onClick = {
                        scope.launch {
                            drawerState.close()
                            if (!inicio) { navController.navegarPrincipal(Inicio) }
                        }
                    },
                    modifier = Modifier.padding(NavigationDrawerItemDefaults.ItemPadding)
                )

                // GLOSARIO
                NavigationDrawerItem(
                    label = { Text(stringResource(R.string.glosario)) },
                    icon = { Icon(Icons.Default.Style, null) },
                    selected = glosario,
                    onClick = {
                        scope.launch {
                            drawerState.close()
                            if (!glosario) { navController.navegarPrincipal(Glosario) }
                        }
                    },
                    modifier = Modifier.padding(NavigationDrawerItemDefaults.ItemPadding)
                )

                // BIBLIOTECA
                NavigationDrawerItem(
                    label = { Text(stringResource(R.string.biblioteca)) },
                    icon = { Icon(Icons.Default.Favorite, null) },
                    selected = biblioteca,
                    onClick = {
                        scope.launch {
                            drawerState.close()
                            if (!biblioteca) { navController.navegarPrincipal(Biblioteca) }
                        }
                    },
                    modifier = Modifier.padding(NavigationDrawerItemDefaults.ItemPadding)
                )

                HorizontalDivider(modifier = Modifier.padding(vertical = 12.dp))

                // CREA UN DIOS
                NavigationDrawerItem(
                    label = { Text(stringResource(R.string.crear_un_dios)) },
                    icon = { Icon(Icons.Default.Add, null) },
                    selected = crear,
                    onClick = {
                        scope.launch {
                            drawerState.close()
                            navController.navigate(Crear) { launchSingleTop = true }
                        }
                    },
                    modifier = Modifier.padding(NavigationDrawerItemDefaults.ItemPadding)
                )
            }
        }
    ) {

        Scaffold(
            topBar = {
                when {
                    inicio -> TopAppBar(
                        title = {
                            Text(
                                stringResource(R.string.titulo_inicio),
                                style = MaterialTheme.typography.headlineMedium
                            )
                        },
                        navigationIcon = {
                            IconButton(
                                onClick = { scope.launch { drawerState.open() } }
                            ) {
                                Icon(
                                    Icons.Default.Menu,
                                    contentDescription = stringResource(R.string.menu)
                                )
                            }
                        }
                    )


                    glosario || biblioteca || crear -> CenterAlignedTopAppBar(
                        title = {
                            Text(
                                stringResource(
                                    when {
                                        glosario -> R.string.glosario_de_dioses
                                        biblioteca -> R.string.biblioteca_panteon
                                        else -> R.string.crear_un_dios
                                    }
                                ),
                                style = MaterialTheme.typography.headlineMedium
                            )
                        },
                        navigationIcon = {
                            when {
                                crear -> IconButton(
                                    onClick = { dispatcher?.onBackPressed() }
                                ) {
                                    Icon(
                                        Icons.AutoMirrored.Filled.ArrowBack,
                                        stringResource(R.string.volver)
                                    )
                                }

                                glosario || biblioteca -> IconButton(
                                    onClick = { scope.launch { drawerState.open() } }
                                ) {
                                    Icon(
                                        Icons.Default.Menu,
                                        contentDescription = stringResource(R.string.menu)
                                    )
                                }
                            }
                        }
                    )
                }
            },

            bottomBar = {
                if (inicio || biblioteca) NavigationBar {
                    NavigationBarItem(selected = glosario, enabled = !glosario,
                        onClick = { navController.navegarPrincipal(Glosario) },
                        icon = { Icon(Icons.Default.Style, stringResource(R.string.glosario)) }, label = { Text(stringResource(R.string.glosario)) })
                    NavigationBarItem(selected = inicio, enabled = !inicio,
                        onClick = { navController.navegarPrincipal(Inicio) },
                        icon = { Icon(Icons.Default.Home, stringResource(R.string.home)) }, label = { Text(stringResource(R.string.home)) })
                    NavigationBarItem(selected = biblioteca, enabled = !biblioteca,
                        onClick = { navController.navegarPrincipal(Biblioteca) },
                        icon = { Icon(Icons.Default.Favorite, stringResource(R.string.biblioteca)) }, label = { Text(stringResource(R.string.biblioteca)) })
                }
            },

            floatingActionButton = {
                if (biblioteca) FloatingActionButton(
                    onClick = { navController.navigate(Crear) { launchSingleTop = true } }
                ) {
                    Icon(Icons.Default.Add, stringResource(R.string.crear_un_dios))
                }
            },

            snackbarHost = { SnackbarHost(snackbarHostState) }


        ) { padding ->

            AppNavGraph(navController, diosViewModel, snackbarHostState,
                modifier = Modifier
                    .fillMaxSize()
                    .padding(padding)
                    .consumeWindowInsets(padding))
        }
    }
}