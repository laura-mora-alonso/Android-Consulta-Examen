package com.mrh.planes.aulatech

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
// SCREEN: observa los datos recibidos. Nunca usa la lista global para pintar.
@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun InventariosScreen(uiState: InventariosUiState, onFiltroChange: (Boolean) -> Unit,
    onPrestarClick: (Int) -> Unit, onDevolverClick: (Int) -> Unit, onAyudaClick: () -> Unit,
    onBusquedaChange: (String) -> Unit, onDetalleClick: (Int) -> Unit,
    onEliminarClick: (Int) -> Unit, onNuevoClick: () -> Unit, onRetryClick: () -> Unit) {
    val filtrados = uiState.inventarios.filter { material ->
        val disponible = if (uiState.estaDisponible) material.stock > 0 else true
        disponible && material.nombre.contains(uiState.busqueda, ignoreCase = true)
    }
    // Resumen sobre el inventario COMPLETO, no el filtrado.
    val unidades = uiState.inventarios.sumOf { it.stock }
    val agotados = uiState.inventarios.count { it.stock == 0 }
    Scaffold(topBar = { TopAppBar(title = { Text("AulaTech") }, actions = {
        TextButton(onClick = onAyudaClick) { Text("Ayuda") }
    }) }, floatingActionButton = { FloatingActionButton(onClick = onNuevoClick) { Text("+") } }) { padding ->
        LazyColumn(Modifier.fillMaxSize().padding(padding), contentPadding = PaddingValues(16.dp),
            verticalArrangement = Arrangement.spacedBy(10.dp)) {
            item {
                Card(Modifier.fillMaxWidth()) {
                    Column(Modifier.padding(16.dp)) {
                        Text("Resumen del aula", style = MaterialTheme.typography.titleMedium)
                        Text("Unidades disponibles: $unidades")
                        Text("Materiales agotados: $agotados")
                    }
                }
            }
            item { OutlinedTextField(value = uiState.busqueda, onValueChange = onBusquedaChange,
                label = { Text("Buscar material") }, modifier = Modifier.fillMaxWidth()) }
            item {
                Row(Modifier.fillMaxWidth(), verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.SpaceBetween) {
                    Text("Solo disponibles")
                    Switch(checked = uiState.estaDisponible, onCheckedChange = onFiltroChange)
                }
            }
            when {
                uiState.isLoading -> item { CircularProgressIndicator() }
                uiState.errorMessage != null -> item {
                    Column {
                        Text(uiState.errorMessage)
                        Button(onClick = onRetryClick) { Text("Reintentar") }
                    }
                }
                filtrados.isEmpty() -> item { Text("No hay materiales disponibles") }
                else -> items(filtrados, key = { it.id }) { material ->
                    InventarioCard(material,
                        onPrestarClick = { onPrestarClick(material.id) },
                        onDevolverClick = { onDevolverClick(material.id) },
                        onDetalleClick = { onDetalleClick(material.id) },
                        onEliminarClick = { onEliminarClick(material.id) })
                }
            }
        }
    }
}
