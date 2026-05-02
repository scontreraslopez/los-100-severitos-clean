package net.iessochoa.sergiocontreras.los_100_severitos.data.network

import retrofit2.http.GET
import retrofit2.http.Query

/**
 * TODO: Definir la interface CartaApiService con los endpoints necesarios para consumir la API.
 * El endpoint es /productos
 *
 * Nota: la respuesta está paginada. Si no se implementa la paginación, la app funcionará
 * igualmente pero solo mostrará los productos de la primera página.
 */

interface CartaApiService{
    //Lama al método getProductos si quieres reescribir lo menos posible
    suspend fun getProductos()
}

/**
 * REFERENCIA: Uso de @Query en Retrofit
 *
 * La anotación @Query añade parámetros a la URL como query strings.
 * Es útil para filtrado, búsqueda, paginación, etc.
 *
 * Ejemplo genérico de una API de recetas:
 *
 * interface RecipesApiService {
 *     @GET("recipes")
 *     suspend fun searchRecipes(
 *         @Query("type") recipeType: String,      // Añade ?type=...
 *         @Query("maxTime") minutes: Int,         // Añade &maxTime=...
 *         @Query("page") page: Int = 1            // Parámetro opcional con valor por defecto
 *     ): RecipeResponse
 * }
 *
 * Uso:
 * apiService.searchRecipes(recipeType = "dessert", minutes = 30)
 *
 * Genera la URL:
 * https://api.example.com/recipes?type=dessert&maxTime=30&page=1
 *
 * Si en este ejemplo omites el tercer parámetro, usaría el valor por defecto (page = 1).
 */
