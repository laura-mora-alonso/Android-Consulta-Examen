package com.mrh.planes.aulatech

import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.delay
import kotlinx.coroutines.withContext
// Simulación de API. Para probar catch, descomenta la línea error(...).
class InventariosRepository {
    suspend fun getInventarios(): List<Inventario> = withContext(Dispatchers.IO) {
        delay(1000)
        // error("Fallo de prueba")
        inventarios
    }
}
