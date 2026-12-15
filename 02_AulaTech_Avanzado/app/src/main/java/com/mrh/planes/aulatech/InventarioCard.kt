package com.mrh.planes.aulatech

import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
// CARD: un elemento; callbacks sin ID porque Screen ya sabe qué elemento dibuja.
@Composable
fun InventarioCard(inventario: Inventario, onPrestarClick: () -> Unit,
    onDevolverClick: () -> Unit, onDetalleClick: () -> Unit, onEliminarClick: () -> Unit) {
    Card(modifier = Modifier.fillMaxWidth()) {
        Column(Modifier.padding(16.dp), verticalArrangement = Arrangement.spacedBy(6.dp)) {
            Text(inventario.nombre, style = MaterialTheme.typography.titleMedium)
            Text(inventario.categoria, style = MaterialTheme.typography.bodyMedium)
            Text(if (inventario.stock == 0) "Agotado" else "${inventario.stock} unidades disponibles",
                color = if (inventario.stock == 0) MaterialTheme.colorScheme.error else MaterialTheme.colorScheme.onSurface)
            Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                Button(onClick = onPrestarClick, enabled = inventario.stock > 0) { Text("Prestar") }
                OutlinedButton(onClick = onDevolverClick, enabled = inventario.stock < inventario.stockInicial) { Text("Devolver") }
            }
            Row {
                TextButton(onClick = onDetalleClick) { Text("Ver detalle") }
                TextButton(onClick = onEliminarClick) { Text("Eliminar") }
            }
        }
    }
}
