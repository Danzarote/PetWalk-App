package com.tuapp.petwalk

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.layout.*
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.compose.currentBackStackEntryAsState
import androidx.navigation.compose.rememberNavController
import com.tuapp.petwalk.data.database.PetWalkDatabase
import com.tuapp.petwalk.data.repository.PetWalkRepository
import com.tuapp.petwalk.ui.navigation.PetWalkNavigation
import com.tuapp.petwalk.ui.theme.PetWalkTheme
import com.tuapp.petwalk.ui.viewmodel.*

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            PetWalkTheme {
                PetWalkApp()
            }
        }
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun PetWalkApp() {
    val navController = rememberNavController()
    val context = LocalContext.current

    // Configurar la base de datos y repositorio
    val database = remember { PetWalkDatabase.getDatabase(context) }
    val repository = remember {
        PetWalkRepository(
            clienteDao = database.clienteDao(),
            mascotaDao = database.mascotaDao(),
            paseoDao = database.paseoDao()
        )
    }

    val viewModelFactory = remember { PetWalkViewModelFactory(repository) }
    val currentRoute = navController.currentBackStackEntryAsState().value?.destination?.route

    Scaffold(
        topBar = {
            TopAppBar(
                title = {
                    Text(
                        text = when (currentRoute) {
                            "clientes" -> "Clientes"
                            "mascotas" -> "Mascotas"
                            "paseos" -> "Paseos"
                            "estadisticas" -> "Estadísticas"
                            else -> "PetWalk"
                        }
                    )
                }
            )
        },
        bottomBar = {
            NavigationBar {
                NavigationBarItem(
                    icon = { Icon(Icons.Default.Person, contentDescription = "Clientes") },
                    label = { Text("Clientes") },
                    selected = currentRoute == "clientes",
                    onClick = { navController.navigate("clientes") }
                )
                NavigationBarItem(
                    icon = { Icon(Icons.Default.Favorite, contentDescription = "Mascotas") }, // Corazón para mascotas
                    label = { Text("Mascotas") },
                    selected = currentRoute == "mascotas",
                    onClick = { navController.navigate("mascotas") }
                )
                NavigationBarItem(
                    icon = { Icon(Icons.Default.Place, contentDescription = "Paseos") }, // Ubicación para paseos
                    label = { Text("Paseos") },
                    selected = currentRoute == "paseos",
                    onClick = { navController.navigate("paseos") }
                )
                NavigationBarItem(
                    icon = { Icon(Icons.Default.DateRange, contentDescription = "Estadísticas") }, // Calendario para stats
                    label = { Text("Stats") },
                    selected = currentRoute == "estadisticas",
                    onClick = { navController.navigate("estadisticas") }
                )
            }
        }
    ) { innerPadding ->
        Box(modifier = Modifier.padding(innerPadding)) {
            PetWalkNavigation(
                navController = navController,
                viewModelFactory = viewModelFactory
            )
        }
    }
}