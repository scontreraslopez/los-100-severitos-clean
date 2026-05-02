package net.iessochoa.sergiocontreras.los_100_severitos.ui.screens

import android.app.Application
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.viewModelScope
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch
import net.iessochoa.sergiocontreras.los_100_severitos.data.model.Categoria
import net.iessochoa.sergiocontreras.los_100_severitos.data.model.Producto
import net.iessochoa.sergiocontreras.los_100_severitos.data.repository.CartaRepository

class SeveritosViewModel(application: Application) : AndroidViewModel(application) {

    private val repository = CartaRepository(application)
    private var todosLosProductos: List<Producto> = emptyList()

    private val _uiState = MutableStateFlow(SeveritosUiState())
    val uiState: StateFlow<SeveritosUiState> = _uiState.asStateFlow()

    init {
        cargarProductos()
    }

    fun cargarProductos() {
        // TODO: Implementa la carga de productos usando viewModelScope.launch { }.
        // El repositorio ya tiene todo el trabajo hecho — solo tienes que llamar a:
        //   repository.getProductos()
        // y actualizar el estado con los productos recibidos.
        // Recuerda gestionar también los estados Loading y Error.
    }



    // Este te lo doy ya preparado, no lo tienes que tocar
    fun seleccionarProducto(producto: Producto) {
        _uiState.update { it.copy(productoSeleccionado = producto) }
    }

    // TODO NOTABLE: Implementa el filtrado. Actualiza el estado con la categoría seleccionada
    // y la lista filtrada (null = todos).
    fun setFiltro(categoria: Categoria?) {

    }

}
