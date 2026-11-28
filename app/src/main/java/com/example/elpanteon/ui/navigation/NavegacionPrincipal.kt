package com.example.elpanteon.ui.navigation

import androidx.navigation.NavHostController

fun <T : Any> NavHostController.navegarPrincipal(destino: T) {
    navigate(destino) {
        popUpTo<Inicio> { saveState = true }
        launchSingleTop = true
        restoreState = true
    }
}