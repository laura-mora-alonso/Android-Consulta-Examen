package com.mrh.planes.aulatech

import androidx.compose.foundation.layout.*
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun HelpScreen(volver: () -> Unit) {
    Scaffold(topBar = { TopAppBar(title = { Text("Ayuda") }, navigationIcon = {
        IconButton(onClick = volver) { Icon(Icons.AutoMirrored.Filled.ArrowBack, "Volver") }
    }) }) { padding ->
        Column(Modifier.padding(padding).padding(16.dp), verticalArrangement = Arrangement.spacedBy(12.dp)) {
            Text("Préstamos y devoluciones", style = MaterialTheme.typography.headlineSmall)
            Text("Prestar resta una unidad. Devolver recupera una unidad prestada.")
            Text("Agotado significa que quedan cero unidades disponibles.")
            Text("Solo disponibles oculta los materiales sin stock.")
        }
    }
}
