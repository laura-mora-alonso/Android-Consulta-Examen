package com.mrh.planes.aulatech

// MODELO: un elemento. stockInicial conserva el máximo aunque copy cambie stock.
data class Inventario(
    val id: Int, val nombre: String, val categoria: String,
    val stock: Int, val stockInicial: Int = stock
)
// Fuente inicial: solo el ViewModel/Repository debe usarla para inicializar.
val inventarios = listOf(
    Inventario(1, "Cable USB-C", "Cables", 4),
    Inventario(2, "Cable HDMI", "Cables", 1),
    Inventario(3, "Teclado USB", "Periféricos", 2),
    Inventario(4, "Ratón inalámbrico", "Periféricos", 0),
    Inventario(5, "Adaptador USB-C a HDMI", "Adaptadores", 3)
)
