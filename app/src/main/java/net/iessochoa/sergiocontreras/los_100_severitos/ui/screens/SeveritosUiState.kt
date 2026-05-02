package net.iessochoa.sergiocontreras.los_100_severitos.ui.screens

import net.iessochoa.sergiocontreras.los_100_severitos.data.model.Categoria
import net.iessochoa.sergiocontreras.los_100_severitos.data.model.Producto

sealed interface RequestStatus {
    data object Loading : RequestStatus
    data object Success : RequestStatus
    data class Error(val message: String) : RequestStatus
}

data class SeveritosUiState(
    val productos: List<Producto> = emptyList(),
    val productoSeleccionado: Producto? = null,
    val filtro: Categoria? = null,
    val requestStatus: RequestStatus = RequestStatus.Loading
)
