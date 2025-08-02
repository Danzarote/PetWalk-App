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
import com.tuapp.petwalk.ui.viewmodel.PaseoViewModel
import com.tuapp.petwalk.ui.viewmodel.MascotaViewModel
import com.tuapp.petwalk.ui.viewmodel.PetWalkViewModelFactory

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun PaseosScreen(
    viewModelFactory: PetWalkViewModelFactory
) {
    val paseoViewModel: PaseoViewModel = viewModel(factory = viewModelFactory)
    val mascotaViewModel: MascotaViewModel = viewModel(factory = viewModelFactory)
    val paseosCompletos by paseoViewModel.paseosCompletos.collectAsState(initial = emptyList())
    val mascotas by mascotaViewModel.mascotas.collectAsState(initial = emptyList())
    val uiState by paseoViewModel.uiState.collectAsState()

    var expandedMascota by remember { mutableStateOf(false) }
    var selectedMascota by remember { mutableStateOf("Seleccionar mascota") }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp)
    ) {
        Text(
            text = "Registro de Paseos",
            style = MaterialTheme.typography.headlineMedium,
            fontWeight = FontWeight.Bold,
            modifier = Modifier.padding(bottom = 16.dp)
        )

        // Formulario para registrar paseo
        Card(
            modifier = Modifier
                .fillMaxWidth()
                .padding(bottom = 16.dp)
        ) {
            Column(
                modifier = Modifier.padding(16.dp)
            ) {
                Text(
                    text = "Registrar Nuevo Paseo",
                    style = MaterialTheme.typography.titleMedium,
                    modifier = Modifier.padding(bottom = 8.dp)
                )

                // Dropdown para seleccionar mascota
                ExposedDropdownMenuBox(
                    expanded = expandedMascota,
                    onExpandedChange = { expandedMascota = !expandedMascota },
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(bottom = 8.dp)
                ) {
                    OutlinedTextField(
                        readOnly = true,
                        value = selectedMascota,
                        onValueChange = { },
                        label = { Text("Mascota") },
                        trailingIcon = {
                            ExposedDropdownMenuDefaults.TrailingIcon(
                                expanded = expandedMascota
                            )
                        },
                        modifier = Modifier
                            .menuAnchor()
                            .fillMaxWidth()
                    )

                    ExposedDropdownMenu(
                        expanded = expandedMascota,
                        onDismissRequest = { expandedMascota = false }
                    ) {
                        mascotas.forEach { mascota ->
                            DropdownMenuItem(
                                text = { Text("${mascota.nombre} (${mascota.tipo})") },
                                onClick = {
                                    selectedMascota = "${mascota.nombre} (${mascota.tipo})"
                                    paseoViewModel.updateMascotaId(mascota.id)
                                    expandedMascota = false
                                }
                            )
                        }
                    }
                }

                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.spacedBy(8.dp)
                ) {
                    OutlinedTextField(
                        value = uiState.duracion,
                        onValueChange = paseoViewModel::updateDuracion,
                        label = { Text("Duración (horas)") },
                        modifier = Modifier.weight(1f)
                    )

                    OutlinedTextField(
                        value = uiState.tarifa,
                        onValueChange = paseoViewModel::updateTarifa,
                        label = { Text("Tarifa/hora ($)") },
                        modifier = Modifier.weight(1f)
                    )
                }

                // Mostrar costo calculado
                if (uiState.costo > 0) {
                    Text(
                        text = "Costo total: ${String.format("%.2f", uiState.costo)}",
                        style = MaterialTheme.typography.titleMedium,
                        color = MaterialTheme.colorScheme.primary,
                        modifier = Modifier.padding(vertical = 8.dp)
                    )
                }

                OutlinedTextField(
                    value = uiState.notas,
                    onValueChange = paseoViewModel::updateNotas,
                    label = { Text("Notas (opcional)") },
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(bottom = 16.dp),
                    minLines = 2
                )

                Button(
                    onClick = paseoViewModel::guardarPaseo,
                    modifier = Modifier.align(Alignment.End)
                ) {
                    Text("Registrar Paseo")
                }
            }
        }

        // Lista de paseos
        LazyColumn {
            items(paseosCompletos) { paseoCompleto ->
                PaseoItem(
                    paseoCompleto = paseoCompleto,
                    onMarcarPagado = { paseoViewModel.marcarComoPagado(it) }
                )
            }
        }
    }
}

@Composable
fun PaseoItem(
    paseoCompleto: com.tuapp.petwalk.data.model.PaseoCompleto,
    onMarcarPagado: (com.tuapp.petwalk.data.model.Paseo) -> Unit
) {
    Card(
        modifier = Modifier
            .fillMaxWidth()
            .padding(vertical = 4.dp)
    ) {
        Column(
            modifier = Modifier.padding(16.dp)
        ) {
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.Top
            ) {
                Column(modifier = Modifier.weight(1f)) {
                    Text(
                        text = "🐕 ${paseoCompleto.mascota.nombre}",
                        style = MaterialTheme.typography.titleMedium,
                        fontWeight = FontWeight.Bold
                    )
                    Text(
                        text = "📅 ${paseoCompleto.paseo.fechaInicio.take(16)}",
                        style = MaterialTheme.typography.bodyMedium
                    )
                    Text(
                        text = "⏰ ${paseoCompleto.paseo.duracionHoras} horas",
                        style = MaterialTheme.typography.bodyMedium
                    )
                    Text(
                        text = "💰 ${String.format("%.2f", paseoCompleto.paseo.costo)}",
                        style = MaterialTheme.typography.bodyMedium,
                        color = MaterialTheme.colorScheme.primary
                    )
                    if (paseoCompleto.paseo.notas.isNotEmpty()) {
                        Text(
                            text = "📝 ${paseoCompleto.paseo.notas}",
                            style = MaterialTheme.typography.bodySmall
                        )
                    }
                }

                Column(horizontalAlignment = Alignment.End) {
                    if (paseoCompleto.paseo.pagado) {
                        AssistChip(
                            onClick = { },
                            label = { Text("✅ Pagado") },
                            colors = AssistChipDefaults.assistChipColors(
                                containerColor = MaterialTheme.colorScheme.primaryContainer
                            )
                        )
                    } else {
                        Button(
                            onClick = { onMarcarPagado(paseoCompleto.paseo) },
                            colors = ButtonDefaults.buttonColors(
                                containerColor = MaterialTheme.colorScheme.secondary
                            )
                        ) {
                            Text("Marcar Pagado")
                        }
                    }
                }
            }
        }
    }
}