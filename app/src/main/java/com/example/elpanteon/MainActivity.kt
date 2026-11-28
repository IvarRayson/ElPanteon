package com.example.elpanteon

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.viewModels
import com.example.elpanteon.ui.theme.ElPanteonTheme
import com.example.elpanteon.ui.viewmodel.DiosViewModel
import com.example.elpanteon.ui.navigation.AppRoot

class MainActivity : ComponentActivity() {

    private val diosViewModel: DiosViewModel by viewModels()

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        setContent {
            ElPanteonTheme {

                AppRoot(diosViewModel)

            }
        }
    }
}