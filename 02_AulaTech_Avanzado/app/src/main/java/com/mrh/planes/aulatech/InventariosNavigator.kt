package com.mrh.planes.aulatech

import androidx.compose.runtime.Composable
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.lifecycle.viewmodel.navigation3.rememberViewModelStoreNavEntryDecorator
import androidx.navigation3.runtime.entryProvider
import androidx.navigation3.runtime.rememberNavBackStack
import androidx.navigation3.runtime.rememberSaveableStateHolderNavEntryDecorator
import androidx.navigation3.ui.NavDisplay
// NAVIGATOR: el ViewModel de inventario se comparte; las pantallas no modifican la pila.
@Composable
fun InventariosNavigator() {
    val backStack = rememberNavBackStack(InventarioNav)
    val inventarioVM: InventariosViewModel = viewModel()
    val volver: () -> Unit = { if (backStack.size > 1) backStack.removeLastOrNull(); Unit }
    NavDisplay(backStack = backStack, onBack = volver,
        entryDecorators = listOf(rememberSaveableStateHolderNavEntryDecorator(), rememberViewModelStoreNavEntryDecorator()),
        entryProvider = entryProvider {
            entry<InventarioNav> {
                InventariosRoute(viewModel = inventarioVM, onAyudaClick = { backStack.add(HelpNav) },
                    onDetalleClick = { id -> backStack.add(DetalleNav(id)) },
                    onNuevoClick = { backStack.add(NuevoNav) })
            }
            entry<HelpNav> { HelpScreen(volver) }
            entry<DetalleNav> { destino ->
                // Factory recibe ID + fuente de datos actual. ViewModel vive en este entry.
                val detalleVM: DetalleViewModel = viewModel(factory = DetalleViewModelFactory(destino.id, inventarioVM.uiState))
                DetalleRoute(detalleVM, volver)
            }
            entry<NuevoNav> {
                NuevoMaterialScreen(volver = volver, onGuardar = { nombre, categoria, stock ->
                    inventarioVM.anadirMaterial(nombre, categoria, stock)
                    volver()
                })
            }
        })
}
