package net.iessochoa.sergiocontreras.los_100_severitos.data.repository

import android.content.Context
import net.iessochoa.sergiocontreras.los_100_severitos.data.model.Categoria
import net.iessochoa.sergiocontreras.los_100_severitos.data.model.Producto
import net.iessochoa.sergiocontreras.los_100_severitos.data.network.RetrofitClient
import net.iessochoa.sergiocontreras.los_100_severitos.data.network.getImageUrl

class CartaRepository(private val context: Context) {

    private val apiService = RetrofitClient.getApiService(context)

    suspend fun getProductos(): List<Producto> {
        val todos = mutableListOf<Producto>()
        var page = 1
        while (true) {
            val response = apiService.getProductos(page)
            response.mesa.productos.mapTo(todos) { dto ->
                Producto(
                    id = dto.productoId,
                    numero = dto.numero,
                    nombre = dto.nombreProducto,
                    descripcion = dto.descripcionProducto,
                    categoria = Categoria.valueOf(dto.detalles.categoriaProducto),
                    subcategoria = dto.detalles.subcategoriaProducto,
                    precio = dto.detalles.precioProducto,
                    vegetariano = dto.detalles.vegetarianoProducto,
                    alergenos = dto.alergenosProducto.map { it.nombreAlergeno },
                    imageUrl = dto.getImageUrl()
                )
            }
            if (response.mesa.pagination.nextUrl == null) break
            page++
        }
        return todos
    }

    // En producción, con ViewModels separados por pantalla, se llamaría desde DetalleViewModel la siguiente función
    // suspend fun getProducto(id: Int): Producto? = getProductos().find { it.id == id }
}