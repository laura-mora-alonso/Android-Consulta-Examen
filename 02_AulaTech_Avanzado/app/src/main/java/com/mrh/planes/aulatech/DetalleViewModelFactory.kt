package com.mrh.planes.aulatech

import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import kotlinx.coroutines.flow.StateFlow
// FACTORY: se usa cuando el constructor necesita argumentos.
class DetalleViewModelFactory(private val id: Int, private val fuente: StateFlow<InventariosUiState>) : ViewModelProvider.Factory {
    @Suppress("UNCHECKED_CAST")
    override fun <T : ViewModel> create(modelClass: Class<T>): T {
        if (modelClass.isAssignableFrom(DetalleViewModel::class.java)) {
            return DetalleViewModel(id, fuente) as T
        }
        throw IllegalArgumentException("ViewModel desconocido")
    }
}
