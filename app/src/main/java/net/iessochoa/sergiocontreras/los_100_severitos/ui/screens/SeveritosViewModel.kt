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

    // TODO: Implementa el estado con StateFlow. Necesitas dos propiedades:
    //   private val _uiState = MutableStateFlow(SeveritosUiState())
    //   val uiState: StateFlow<SeveritosUiState> = _uiState.asStateFlow()
    //
    // Para actualizar el estado usa: _uiState.update { it.copy(...) }

    init {
        cargarProductos()
    }

    fun cargarProductos() {
        // TODO PARTE 1: Carga un producto dummy para validar que el ViewModel y la navegación funcionan.
        // TODO PARTE 2: Implementa la carga real usando viewModelScope.launch { }.
        //               El repositorio ya tiene todo el trabajo hecho — solo tienes que llamar a
        //               repository.getProductos() y actualizar el estado con los productos recibidos.
        //               Recuerda gestionar también los estados Loading y Error.
    }



    // TODO Implementa la selección del producto.
    fun seleccionarProducto(producto: Producto) {
    }

    // TODO NOTABLE: Implementa el filtrado. Actualiza el estado con la categoría seleccionada
    // y la lista filtrada (null = todos).
    fun setFiltro(categoria: Categoria?) {

    }

}
