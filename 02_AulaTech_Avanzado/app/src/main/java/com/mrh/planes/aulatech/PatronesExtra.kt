package com.mrh.planes.aulatech

import androidx.compose.foundation.layout.*
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Home
import androidx.compose.material.icons.filled.Info
import androidx.compose.material3.*
import androidx.compose.runtime.*
import kotlinx.coroutines.async
import kotlinx.coroutines.coroutineScope
// Ejemplos independientes, NO conectados al Navigator. Adaptar si se solicitan.
@Composable
fun BarraInferior(elegida: Int, onInventario: () -> Unit, onAyuda: () -> Unit) {
    NavigationBar {
        NavigationBarItem(selected = elegida == 0, onClick = onInventario,
            icon = { Icon(Icons.Default.Home, "Inventario") }, label = { Text("Inventario") })
        NavigationBarItem(selected = elegida == 1, onClick = onAyuda,
            icon = { Icon(Icons.Default.Info, "Ayuda") }, label = { Text("Ayuda") })
    }
}
@Composable
fun EjemploEfectos(id: Int) {
    LaunchedEffect(id) { /* Cargar cuando cambia id, si se solicita; no duplicar init */ }
    DisposableEffect(Unit) { onDispose { /* liberar recurso */ } }
}
suspend fun ejemploAsync(repository: InventariosRepository) = coroutineScope {
    val primera = async { repository.getInventarios() }
    val segunda = async { repository.getInventarios() }
    primera.await() to segunda.await()
}
