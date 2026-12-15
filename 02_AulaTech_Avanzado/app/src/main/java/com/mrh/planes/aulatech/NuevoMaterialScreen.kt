package com.mrh.planes.aulatech

import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
// Formulario local; para persistir su estado en ViewModel, mueve sus campos al UiState.
@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun NuevoMaterialScreen(volver: () -> Unit, onGuardar: (String, String, Int) -> Unit) {
    var nombre by rememberSaveable { mutableStateOf("") }
    var categoria by rememberSaveable { mutableStateOf("") }
    var stockTexto by rememberSaveable { mutableStateOf("") }
    val stock = stockTexto.toIntOrNull()
    Scaffold(topBar = { TopAppBar(title = { Text("Nuevo material") }, navigationIcon = {
        TextButton(onClick = volver) { Text("Volver") }
    }) }) { padding ->
        Column(Modifier.padding(padding).padding(16.dp), verticalArrangement = Arrangement.spacedBy(8.dp)) {
            OutlinedTextField(nombre, { nombre = it }, label = { Text("Nombre") })
            OutlinedTextField(categoria, { categoria = it }, label = { Text("Categoría") })
            OutlinedTextField(stockTexto, { stockTexto = it }, label = { Text("Stock inicial") })
            Button(enabled = nombre.isNotBlank() && categoria.isNotBlank() && stock != null && stock >= 0,
                onClick = { stock?.let { onGuardar(nombre, categoria, it) } }) { Text("Guardar") }
        }
    }
}
