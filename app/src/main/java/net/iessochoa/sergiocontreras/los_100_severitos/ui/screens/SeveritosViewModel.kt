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
        viewModelScope.launch {
            _uiState.update { it.copy(requestStatus = RequestStatus.Loading) }
            try {
                todosLosProductos = repository.getProductos()
                _uiState.update { state ->
                    state.copy(
                        productos = filtrar(todosLosProductos, state.filtro),
                        requestStatus = RequestStatus.Success
                    )
                }
            } catch (e: Exception) {
                _uiState.update { it.copy(
                    requestStatus = RequestStatus.Error(e.message ?: "Error al cargar los productos")
                )}
            }
        }
    }

    fun setFiltro(categoria: Categoria?) {
        _uiState.update { it.copy(
            filtro = categoria,
            productos = filtrar(todosLosProductos, categoria)
        )}
    }

    fun seleccionarProducto(producto: Producto) {
        _uiState.update { it.copy(productoSeleccionado = producto) }
    }

    private fun filtrar(todos: List<Producto>, cat: Categoria?) =
        if (cat == null) todos else todos.filter { it.categoria == cat }
}
