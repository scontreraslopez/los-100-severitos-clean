package net.iessochoa.sergiocontreras.los_100_severitos.data.model

enum class Categoria { MONTADITO, APERITIVO, BEBIDA }

data class Producto(
    val id: Int,
    val numero: Int? = null,
    val nombre: String,
    val descripcion: String,
    val categoria: Categoria,
    val subcategoria: String? = null,
    val precio: Double,
    val alergenos: List<String> = emptyList(),
    val vegetariano: Boolean = false,
    val imageUrl: String? = null
)