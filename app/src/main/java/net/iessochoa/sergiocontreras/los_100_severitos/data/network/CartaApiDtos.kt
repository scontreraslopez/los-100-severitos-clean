package net.iessochoa.sergiocontreras.los_100_severitos.data.network

import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable


/**
 * TODO: Implementar los DTOs que permitan deserializar la respuesta de la API.
 *
 * Se conserva ProductoDto con productoId para que el método getImageUrl() funcione.
 * El alumno debe completar sus campos y añadir las demás data classes necesarias.
 */

@Serializable
data class ProductoDto(
    @SerialName("producto_id") val productoId: Int,
)

/** No tocar, como en codex-of-rivia esta función del DTO obtiene la imagen **/
fun ProductoDto.getImageUrl(): String = "file:///android_asset/producto_${productoId}.png"
