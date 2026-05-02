package net.iessochoa.sergiocontreras.los_100_severitos.data.model

enum class Categoria { MONTADITO, APERITIVO, BEBIDA }

/*
    Producto viene listo con todo lo que necesitas, así no tienes que tocar tantas pantallas.
    Fíjate como por defecto muestra campos vacíos.
*/
data class Producto(
    val id: Int,
    val numero: Int? = null,
    val nombre: String = "",
    val descripcion: String = "",
    val categoria: Categoria = Categoria.MONTADITO,
    val subcategoria: String? = null,
    val precio: Double = 0.0,
    val alergenos: List<String> = emptyList(),
    val vegetariano: Boolean = false,
    val imageUrl: String? = null
)