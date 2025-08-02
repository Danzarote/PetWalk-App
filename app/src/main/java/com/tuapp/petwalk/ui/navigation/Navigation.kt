package com.tuapp.petwalk.ui.navigation

import androidx.compose.runtime.Composable
import androidx.navigation.NavHostController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import com.tuapp.petwalk.ui.screen.*
import com.tuapp.petwalk.ui.viewmodel.PetWalkViewModelFactory

@Composable
fun PetWalkNavigation(
    navController: NavHostController,
    viewModelFactory: PetWalkViewModelFactory
) {
    NavHost(
        navController = navController,
        startDestination = "clientes"
    ) {
        composable("clientes") {
            ClientesScreen(viewModelFactory = viewModelFactory)
        }
        composable("mascotas") {
            MascotasScreen(viewModelFactory = viewModelFactory)
        }
        composable("paseos") {
            PaseosScreen(viewModelFactory = viewModelFactory)
        }
        composable("estadisticas") {
            EstadisticasScreen(viewModelFactory = viewModelFactory)
        }
    }
}