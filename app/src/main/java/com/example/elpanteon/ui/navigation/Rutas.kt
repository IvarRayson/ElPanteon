package com.example.elpanteon.ui.navigation

import kotlinx.serialization.Serializable

// Pantallas -> data object

@Serializable
data object Inicio

@Serializable
data object Glosario

@Serializable
data object Biblioteca

@Serializable
data object Crear

// Pantallas con parametros -> data class

@Serializable
data class TarjetaDios(val diosId: Int)