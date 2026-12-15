package com.mrh.planes.aulatech

import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.lifecycle.viewmodel.compose.viewModel
// ROUTE: conecta eventos con ViewModel; los de navegación se transmiten al Navigator.
@Composable
fun InventariosRoute(onAyudaClick: () -> Unit,
    viewModel: InventariosViewModel = viewModel()) {
    val uiState by viewModel.uiState.collectAsStateWithLifecycle()
    InventariosScreen(uiState = uiState,
        onFiltroChange = { viewModel.cambiarFiltro(it) },
        onPrestarClick = { viewModel.prestarMaterial(it) },
        onDevolverClick = { viewModel.devolverMaterial(it) },
        onAyudaClick = onAyudaClick)
}
