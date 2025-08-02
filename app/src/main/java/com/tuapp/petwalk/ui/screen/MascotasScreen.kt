package com.tuapp.petwalk.ui.screen

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.lifecycle.viewmodel.compose.viewModel
import com.tuapp.petwalk.ui.viewmodel.MascotaViewModel
import com.tuapp.petwalk.ui.viewmodel.ClienteViewModel
import com.tuapp.petwalk.ui.viewmodel.PetWalkViewModelFactory

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun MascotasScreen(
    viewModelFactory: PetWalkViewModelFactory
) {
    val mascotaViewModel: MascotaViewModel = viewModel(factory = viewModelFactory)
    val clienteViewModel: ClienteViewModel = viewModel(factory = viewModelFactory)
    val mascotas by mascotaViewModel.mascotas.collectAsState(initial = emptyList())
    val clientes by clienteViewModel.clientes.collectAsState(initial = emptyList())
    val uiState by mascotaViewModel.uiState.collectAsState()

    var expandedCliente by remember { mutableStateOf(false) }
    var selectedCliente by remember { mutableStateOf("Seleccionar cliente") }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp)
    ) {
        Text(
            text = "Gestión de Mascotas",
            style = MaterialTheme.typography.headlineMedium,
            fontWeight = FontWeight.Bold,
            modifier = Modifier.padding(bottom = 16.dp)
        )

        // Formulario para agregar mascota
        Card(
            modifier = Modifier
                .fillMaxWidth()
                .padding(bottom = 16.dp)
        ) {
            Column(
                modifier = Modifier.padding(16.dp)
            ) {
                Text(
                    text = "Agregar Nueva Mascota",
                    style = MaterialTheme.typography.titleMedium,
                    modifier = Modifier.padding(bottom = 8.dp)
                )

                // Dropdown para seleccionar cliente
                ExposedDropdownMenuBox(
                    expanded = expandedCliente,
                    onExpandedChange = { expandedCliente = !expandedCliente },
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(bottom = 8.dp)
                ) {
                    OutlinedTextField(
                        readOnly = true,
                        value = selectedCliente,
                        onValueChange = { },
                        label = { Text("Cliente") },
                        trailingIcon = {
                            ExposedDropdownMenuDefaults.TrailingIcon(
                                expanded = expandedCliente
                            )
                        },
                        modifier = Modifier
                            .menuAnchor()
                            .fillMaxWidth()
                    )

                    ExposedDropdownMenu(
                        expanded = expandedCliente,
                        onDismissRequest = { expandedCliente = false }
                    ) {
                        clientes.forEach { cliente ->
                            DropdownMenuItem(
                                text = { Text(cliente.nombre) },
                                onClick = {
                                    selectedCliente = cliente.nombre
                                    mascotaViewModel.updateClienteId(cliente.id)
                                    expandedCliente = false
                                }
                            )
                        }
                    }
                }

                OutlinedTextField(
                    value = uiState.nombre,
                    onValueChange = mascotaViewModel::updateNombre,
                    label = { Text("Nombre de la mascota") },
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(bottom = 8.dp)
                )

                OutlinedTextField(
                    value = uiState.tipo,
                    onValueChange = mascotaViewModel::updateTipo,
                    label = { Text("Tipo (Perro, Gato, etc.)") },
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(bottom = 8.dp)
                )

                OutlinedTextField(
                    value = uiState.raza,
                    onValueChange = mascotaViewModel::updateRaza,
                    label = { Text("Raza") },
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(bottom = 16.dp)
                )

                Button(
                    onClick = mascotaViewModel::guardarMascota,
                    modifier = Modifier.align(Alignment.End)
                ) {
                    Text("Guardar Mascota")
                }
            }
        }

        // Lista de mascotas
        LazyColumn {
            items(mascotas) { mascota ->
                MascotaItem(mascota = mascota)
            }
        }
    }
}

@Composable
fun MascotaItem(mascota: com.tuapp.petwalk.data.model.Mascota) {
    Card(
        modifier = Modifier
            .fillMaxWidth()
            .padding(vertical = 4.dp)
    ) {
        Column(
            modifier = Modifier.padding(16.dp)
        ) {
            Text(
                text = "🐕 ${mascota.nombre}",
                style = MaterialTheme.typography.titleMedium,
                fontWeight = FontWeight.Bold
            )
            Text(
                text = "Tipo: ${mascota.tipo}",
                style = MaterialTheme.typography.bodyMedium
            )
            Text(
                text = "Raza: ${mascota.raza}",
                style = MaterialTheme.typography.bodyMedium
            )
        }
    }
}