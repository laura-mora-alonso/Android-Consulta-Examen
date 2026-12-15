package com.mrh.planes.aulatech

// ESTADO: agrupa lo que necesita la pantalla. No guardamos los cálculos derivados.
data class InventariosUiState(
    val inventarios: List<Inventario> = emptyList(),
    val estaDisponible: Boolean = false,
    val busqueda: String = "",
    val isLoading: Boolean = false,
    val errorMessage: String? = null
)
