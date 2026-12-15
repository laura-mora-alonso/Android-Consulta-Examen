package com.mrh.planes.aulatech

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.flow.collect
import kotlinx.coroutines.launch
data class DetalleUiState(val material: Inventario? = null)
// El ID identifica el elemento. La fuente compartida mantiene el stock real.
class DetalleViewModel(private val id: Int, fuente: StateFlow<InventariosUiState>) : ViewModel() {
    private val _uiState = MutableStateFlow(DetalleUiState())
    val uiState = _uiState.asStateFlow()
    init {
        viewModelScope.launch {
            fuente.collect { estado ->
                val material = estado.inventarios.find { it.id == id }
                _uiState.update { it.copy(material = material) }
            }
        }
    }
}
