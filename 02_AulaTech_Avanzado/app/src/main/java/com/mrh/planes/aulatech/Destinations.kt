package com.mrh.planes.aulatech

import androidx.navigation3.runtime.NavKey
import kotlinx.serialization.Serializable
@Serializable data object InventarioNav : NavKey
@Serializable data object HelpNav : NavKey
@Serializable data class DetalleNav(val id: Int) : NavKey
@Serializable data object NuevoNav : NavKey
