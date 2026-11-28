package com.example.elpanteon.ui.theme

import androidx.compose.material3.Typography
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.sp
import androidx.compose.ui.text.font.Font
import com.example.elpanteon.R

// FUENTES

private val roboto = FontFamily(
    Font(R.font.roboto_variable, FontWeight.Normal)
)

private val germaniaOne = FontFamily(
    Font(R.font.germania_one_regular, FontWeight.Normal)
)

private val pirataOne = FontFamily(
    Font(R.font.pirata_one_regular, FontWeight.Normal)
)

private val unifrakturCook = FontFamily(
    Font(R.font.unifraktur_cook_bold, FontWeight.Bold)
)

// TIPOGRAFÍA DEL PROYECTO

// Set of Material typography styles to start with
val TipografiaPanteon = Typography(

    // El Panteón
    headlineMedium = TextStyle(
        fontFamily = pirataOne,
        fontWeight = FontWeight.Normal,
        fontSize = 32.sp,
        lineHeight = 40.sp
    ),

    // Yggdrasil y Glosario
    headlineLarge = TextStyle(
        fontFamily = unifrakturCook,
        fontWeight = FontWeight.Bold,
        fontSize = 32.sp,
        lineHeight = 40.sp
    ),

    // Nombres de los reinos
    titleMedium = TextStyle(
        fontFamily = germaniaOne,
        fontWeight = FontWeight.Normal,
        fontSize = 18.sp,
        lineHeight = 24.sp
    ),

    // Nombres Dioses
    titleLarge = TextStyle(
        fontFamily = germaniaOne,
        fontWeight = FontWeight.Normal,
        fontSize = 20.sp,
        lineHeight = 24.sp
    ),

    // Nombres Dioses
    titleSmall = TextStyle(
        fontFamily = roboto,
        fontWeight = FontWeight.Normal,
        fontSize = 18.sp,
        lineHeight = 20.sp
    ),

    // Texto principal
    bodyLarge = TextStyle(
        fontFamily = roboto,
        fontWeight = FontWeight.Normal,
        fontSize = 16.sp,
        lineHeight = 24.sp
    ),

    // Descripciones
    bodyMedium = TextStyle(
        fontFamily = roboto,
        fontWeight = FontWeight.Normal,
        fontSize = 14.sp,
        lineHeight = 20.sp
    ),

    // Descripciones Bold
    bodySmall = TextStyle(
        fontFamily = roboto,
        fontWeight = FontWeight.Bold,
        fontSize = 14.sp,
        lineHeight = 20.sp
    )
)