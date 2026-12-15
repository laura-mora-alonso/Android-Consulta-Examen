package com.mrh.planes.aulatech

import androidx.lifecycle.ViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import androidx.lifecycle.viewModelScope
import kotlinx.coroutines.launch
import kotlinx.coroutines.CancellationException

// VIEWMODEL: recibe acciones y emite una copia del UiState. No dibuja nada.
class InventariosViewModel : ViewModel() {
    private val repository = InventariosRepository()
    private val _uiState = MutableStateFlow(InventariosUiState(isLoading = true))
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

    init { cargarMateriales() }
    fun cambiarBusqueda(texto: String) {
        _uiState.update { it.copy(busqueda = texto) }
    }
    fun eliminarMaterial(id: Int) {
        _uiState.update { estado -> estado.copy(inventarios = estado.inventarios.filter { it.id != id }) }
    }
    fun anadirMaterial(nombre: String, categoria: String, stock: Int) {
        if (nombre.isBlank() || categoria.isBlank() || stock < 0) return
        _uiState.update { estado ->
            val id = (estado.inventarios.maxOfOrNull { it.id } ?: 0) + 1
            estado.copy(inventarios = estado.inventarios + Inventario(id, nombre, categoria, stock))
        }
    }
    // Carga al inicio/reintento. Recargar restaura los datos originales de la demo.
    fun cargarMateriales() {
        viewModelScope.launch {
            _uiState.update { it.copy(isLoading = true, errorMessage = null) }
            try {
                val datos = repository.getInventarios()
                _uiState.update { it.copy(inventarios = datos) }
            } catch (e: CancellationException) {
                throw e // no convertir cancelación en error
            } catch (e: Exception) {
                _uiState.update { it.copy(errorMessage = "No se pudo cargar el inventario") }
            } finally {
                _uiState.update { it.copy(isLoading = false) }
            }
        }
    }
}
