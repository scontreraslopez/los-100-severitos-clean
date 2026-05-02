package net.iessochoa.sergiocontreras.los_100_severitos.data.repository

import android.content.Context
import net.iessochoa.sergiocontreras.los_100_severitos.data.model.Producto
import net.iessochoa.sergiocontreras.los_100_severitos.data.network.RetrofitClient

class CartaRepository(private val context: Context) {

    private val apiService = RetrofitClient.getApiService(context)

    suspend fun getProductos(): List<Producto> {
        // TODO SOBRESALIENTE: Implementa la paginación para recuperar todas las páginas

        // TODO CORE: Cuando tengas implementado getProductos descomenta esta linea
        // val response = apiService.getProductos()

        // TODO NOTABLE: Una vez tengas tus DTOs implementados, sustituye el emptyList() por el
        // mapeo real. Llama a la API, recorre la lista de productos del response y traduce
        // cada dto al modelo Producto que espera la UI.
        // El nombre exacto de los campos depende de cómo hayas llamado tú a tus DTOs.
        //
        // El patrón es tan sencillo como:
        //
        // val response = apiService.getProductos()
        // return response.TUNOMBRE.TULISTA.map { dto ->
        //     Producto(
        //         id = dto.TUCAMPO,
        //         nombre = dto.TUCAMPO,
        //         ...
        //     )
        // }
        // Esto mapea tu coleccion de DTOs a tu colección de modelos.
        return emptyList()
    }

    // En producción, con ViewModels separados por pantalla, se llamaría desde DetalleViewModel la siguiente función
    // suspend fun getProducto(id: Int): Producto? = getProductos().find { it.id == id }
}