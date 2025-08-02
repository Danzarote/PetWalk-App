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
import com.tuapp.petwalk.ui.viewmodel.ClienteViewModel
import com.tuapp.petwalk.ui.viewmodel.PetWalkViewModelFactory

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun ClientesScreen(
    viewModelFactory: PetWalkViewModelFactory
) {
    val viewModel: ClienteViewModel = viewModel(factory = viewModelFactory)
    val clientes by viewModel.clientes.collectAsState(initial = emptyList())
    val uiState by viewModel.uiState.collectAsState()

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp)
    ) {
        Text(
            text = "Gestión de Clientes",
            style = MaterialTheme.typography.headlineMedium,
            fontWeight = FontWeight.Bold,
            modifier = Modifier.padding(bottom = 16.dp)
        )

        // Formulario para agregar cliente
        Card(
            modifier = Modifier
                .fillMaxWidth()
                .padding(bottom = 16.dp)
        ) {
            Column(
                modifier = Modifier.padding(16.dp)
            ) {
                Text(
                    text = "Agregar Nuevo Cliente",
                    style = MaterialTheme.typography.titleMedium,
                    modifier = Modifier.padding(bottom = 8.dp)
                )

                OutlinedTextField(
                    value = uiState.nombre,
                    onValueChange = viewModel::updateNombre,
                    label = { Text("Nombre") },
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(bottom = 8.dp)
                )

                OutlinedTextField(
                    value = uiState.telefono,
                    onValueChange = viewModel::updateTelefono,
                    label = { Text("Teléfono") },
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(bottom = 8.dp)
                )

                OutlinedTextField(
                    value = uiState.direccion,
                    onValueChange = viewModel::updateDireccion,
                    label = { Text("Dirección") },
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(bottom = 8.dp)
                )

                OutlinedTextField(
                    value = uiState.tarifa,
                    onValueChange = viewModel::updateTarifa,
                    label = { Text("Tarifa por hora ($)") },
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(bottom = 16.dp)
                )

                Button(
                    onClick = viewModel::guardarCliente,
                    modifier = Modifier.align(Alignment.End)
                ) {
                    Text("Guardar Cliente")
                }
            }
        }

        // Lista de clientes
        LazyColumn {
            items(clientes) { cliente ->
                ClienteItem(cliente = cliente)
            }
        }
    }
}

@Composable
fun ClienteItem(cliente: com.tuapp.petwalk.data.model.Cliente) {
    Card(
        modifier = Modifier
            .fillMaxWidth()
            .padding(vertical = 4.dp)
    ) {
        Column(
            modifier = Modifier.padding(16.dp)
        ) {
            Text(
                text = cliente.nombre,
                style = MaterialTheme.typography.titleMedium,
                fontWeight = FontWeight.Bold
            )
            Text(
                text = "📞 ${cliente.telefono}",
                style = MaterialTheme.typography.bodyMedium
            )
            Text(
                text = "📍 ${cliente.direccion}",
                style = MaterialTheme.typography.bodyMedium
            )
            Text(
                text = "💰 $${cliente.tarifaPorHora}/hora",
                style = MaterialTheme.typography.bodyMedium,
                color = MaterialTheme.colorScheme.primary
            )
        }
    }
}