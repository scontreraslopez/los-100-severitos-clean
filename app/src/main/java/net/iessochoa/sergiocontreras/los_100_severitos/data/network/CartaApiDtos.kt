package net.iessochoa.sergiocontreras.los_100_severitos.data.network

import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable

@Serializable
data class CartaResponse(
    val mesa: MesaResponse
)

@Serializable
data class MesaResponse(
    val pagination: PaginationDto,
    val productos: List<ProductoDto>
)

@Serializable
data class PaginationDto(
    val current: Int,
    val last: Int,
    @SerialName("next_url") val nextUrl: String? = null,
    @SerialName("prev_url") val prevUrl: String? = null,
    @SerialName("record_count") val recordCount: Int
)

@Serializable
data class ProductoDto(
    @SerialName("producto_id") val productoId: Int,
    val numero: Int? = null,
    @SerialName("nombre_producto") val nombreProducto: String,
    @SerialName("descripcion_producto") val descripcionProducto: String,
    val detalles: DetallesDto,
    @SerialName("alergenos_producto") val alergenosProducto: List<AlergenoDto> = emptyList()
)

@Serializable
data class DetallesDto(
    @SerialName("categoria_producto") val categoriaProducto: String,
    @SerialName("subcategoria_producto") val subcategoriaProducto: String? = null,
    @SerialName("precio_producto") val precioProducto: Double,
    @SerialName("vegetariano_producto") val vegetarianoProducto: Boolean = false
)

@Serializable
data class AlergenoDto(
    @SerialName("nombre_alergeno") val nombreAlergeno: String,
    @SerialName("nivel_riesgo") val nivelRiesgo: String
)

/** No tocar, como en codex-of-rivia esta función del DTO obtiene la imagen **/
fun ProductoDto.getImageUrl(): String = "file:///android_asset/producto_${productoId}.png"
