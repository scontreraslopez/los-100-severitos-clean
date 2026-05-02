package net.iessochoa.sergiocontreras.los_100_severitos.ui.screens

import net.iessochoa.sergiocontreras.los_100_severitos.data.model.Categoria
import net.iessochoa.sergiocontreras.los_100_severitos.data.model.Producto

/**
 * El UiState te lo doy parcialmente para que no tengas que pensar esto que puede condicionar todo el examen.
 */
data class SeveritosUiState(
    val productos: List<Producto> = emptyList(),
    val productoSeleccionado: Producto? = null,
    val filtro: Categoria? = null,
    // TODO NOTABLE: Añade aquí el campo requestStatus de tipo RequestStatus con valor inicial Loading.
    // Una vez lo tengas, ve a ListaScreen y envuelve la lista en un when(uiState.requestStatus)
    // para mostrar los bloques de Loading y Error según el estado.
)


sealed interface RequestStatus {
    // TODO NOTABLE: Implementa los tres estados posibles de una petición de red:
    //  - Uno para indicar que se están cargando los datos
    //  - Uno para indicar que los datos se han cargado correctamente
    //  - Uno para indicar que ha habido un error
    //  Pista: el estado de error debe guardar información adicional (¿cuál?)
}
