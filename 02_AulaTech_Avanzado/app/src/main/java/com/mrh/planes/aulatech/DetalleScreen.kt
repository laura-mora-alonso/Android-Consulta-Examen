package com.mrh.planes.aulatech

import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
@Composable
fun DetalleRoute(viewModel: DetalleViewModel, volver: () -> Unit) {
    val uiState by viewModel.uiState.collectAsStateWithLifecycle()
    DetalleScreen(uiState.material, volver)
}
@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun DetalleScreen(material: Inventario?, volver: () -> Unit) {
    Scaffold(topBar = { TopAppBar(title = { Text("Detalle") }, navigationIcon = {
        TextButton(onClick = volver) { Text("Volver") }
    }) }) { padding ->
        Column(Modifier.padding(padding).padding(16.dp), verticalArrangement = Arrangement.spacedBy(8.dp)) {
            if (material == null) Text("Material no encontrado") else {
                Text(material.nombre, style = MaterialTheme.typography.headlineSmall)
                Text(material.categoria)
                Text("Disponibles: ${material.stock}")
                Text("Stock inicial: ${material.stockInicial}")
                Text("Prestadas: ${material.stockInicial - material.stock}")
            }
        }
    }
}
