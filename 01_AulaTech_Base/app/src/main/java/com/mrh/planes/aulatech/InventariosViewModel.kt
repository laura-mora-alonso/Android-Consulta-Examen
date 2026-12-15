package com.mrh.planes.aulatech

import androidx.lifecycle.ViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update

// VIEWMODEL: recibe acciones y emite una copia del UiState. No dibuja nada.
class InventariosViewModel : ViewModel() {
    private val _uiState = MutableStateFlow(InventariosUiState(inventarios = inventarios))
    val uiState = _uiState.asStateFlow()

    fun cambiarFiltro(valor: Boolean) {
        _uiState.update { it.copy(estaDisponible = valor) }
    }
    fun prestarMaterial(id: Int) {
        _uiState.update { estado ->
            // copy externo: estado; map: nueva lista; copy interno: material.
            estado.copy(inventarios = estado.inventarios.map { material ->
                if (material.id == id && material.stock > 0)
                    material.copy(stock = material.stock - 1)
                else material
            })
        }
    }
    fun devolverMaterial(id: Int) {
        _uiState.update { estado ->
            estado.copy(inventarios = estado.inventarios.map { material ->
                if (material.id == id && material.stock < material.stockInicial)
                    material.copy(stock = material.stock + 1)
                else material
            })
        }
    }
}
