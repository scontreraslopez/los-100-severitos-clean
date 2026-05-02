# Examen de Recuperación — Los 100 Severitos

Aplicación Android para mostrar la carta del restaurante ficticio "Los 100 Severitos". El examen se divide en **dos partes evaluadas por separado**.

> **Nota:** El proyecto no compila desde el principio — es parte del trabajo que tienes que hacer. Los errores del compilador son tu guía.

---

# PARTE 1 — MVVM + Navegación

La capa de red (Retrofit) está preparada pero aún sin implementar — la completarás en la Parte 2. Tu trabajo aquí es implementar el ViewModel, el estado y la navegación.

La estructura de navegación sigue el patrón de **codex-of-rivia**: una interface, objetos destino y un NavHost separados en ficheros distintos. Puedes inspirarte en ese proyecto.

## Orden sugerido

1. **`SeveritosViewModel.kt`** — Implementa `_uiState`/`uiState` con `StateFlow` y en `cargarProductos()` carga un producto dummy para validar la navegación sin necesitar la red.
2. **`Destinations.kt`** — Crea los dos objetos destino implementando `NavigationDestination`.
3. **`SeveritosNavGraph.kt`** — Implementa el NavHost con las dos pantallas y sus callbacks.
4. **`Los100SeveritosApp.kt`** — Implementa el `Scaffold` con `CenterAlignedTopAppBar` y llama al NavHost.
5. **Valida** — La app arranca, muestra el producto dummy y puedes navegar al detalle y volver.
6. **`SeveritosViewModel.kt`** — Implementa `setFiltro()` para que las pestañas funcionen.

## Instrucciones de navegación (estilo codex-of-rivia)

### `NavigationDestination.kt` — Ya te la doy

Interface con dos campos: `route: String` (identificador único de la ruta) y `title: String` (texto de la TopBar).

### `Destinations.kt` — La implementas tú

Crea un objeto por pantalla implementando `NavigationDestination`:

```kotlin
object MiDestino : NavigationDestination {
    override val route = "mi_ruta"
    override val title = "Mi Pantalla"
}
```

Necesitas uno para la lista y otro para el detalle.

### `SeveritosNavGraph.kt` — Lo implementas tú

Una función `@Composable` que recibe `navController`, `viewModel`, `uiState` y `modifier`, y contiene el `NavHost`:

- `startDestination` apunta a tu destino de lista
- Un `composable()` por pantalla
- En la lista: al hacer click, llama a `viewModel.seleccionarProducto(producto)` y luego `navController.navigate(tuDestinoDetalle.route)`
- En el detalle: pasa `uiState.productoSeleccionado` a `DetalleScreen`

### `Los100SeveritosApp.kt` — Lo implementas tú

Composable raíz que:
1. Recoge el estado: `val uiState by viewModel.uiState.collectAsState()`
2. Observa la ruta actual para el título: `navController.currentBackStackEntryAsState()`
3. Implementa un `Scaffold` con `CenterAlignedTopAppBar`:
   - Título dinámico: nombre del producto en detalle, nombre de la app en lista
   - Botón back si `navController.previousBackStackEntry != null`
4. En el `content` del Scaffold llama a tu NavHost

## Señales de avance

### CORE — La lista aparece y se puede navegar al detalle (≈ 6)

> **¿Puedes navegar al detalle y volver?** El CORE está completo. Los datos son dummy hasta que completes la Parte 2 — es normal.

### NOTABLE — TopBar (7-8)

- `CenterAlignedTopAppBar` con botón back funcional y título dinámico según la pantalla

### SOBRESALIENTE — Filtro por categorías (9-10)

- `setFiltro()` implementado para que las pestañas filtren la lista

## Ficheros que NO debes modificar (Parte 1)

| Fichero | Motivo |
|---|---|
| `MockInterceptor.kt` / `RetrofitClient.kt` | Capa de red — no tocar |
| `CartaRepository.kt` | Lo completarás en la Parte 2 |
| `SeveritosUiState.kt` | Ya te lo doy — no es necesario tocarlo en esta parte |
| `ListaScreen.kt` / `DetalleScreen.kt` | UI ya implementada |
| `NavigationDestination.kt` | Ya te la doy |

## Tabla resumen Parte 1

| Nivel | Qué se evalúa |
|---|---|
| **CORE (≈ 6)** | `StateFlow` en ViewModel, producto dummy en `cargarProductos()`, navegación lista → detalle → back |
| **NOTABLE (7-8)** | `CenterAlignedTopAppBar` con botón back funcional y título dinámico según la pantalla |
| **SOBRESALIENTE (9-10)** | `setFiltro()` funcional para que las pestañas de categoría filtren la lista |

---

# PARTE 2 — Retrofit (conexión con la API)

La navegación y el ViewModel de la Parte 1 ya están implementados. Tu trabajo ahora es conectar la app con la API para que los datos reales aparezcan en pantalla.

Los datos llegan de una API simulada. Un `MockInterceptor` intercepta las peticiones y devuelve los JSON de `assets/`. El endpoint es `/productos`, paginado en dos páginas.

## Orden sugerido

1. **`CartaApiDtos.kt`** — Define los DTOs mirando `assets/carta_page1.json`. Sin esto nada más funciona.
2. **`CartaApiService.kt`** — Añade `@GET("/productos")` y el tipo de retorno a `getProductos()`.
3. **`CartaRepository.kt`** — Sustituye el `emptyList()` por el mapeo real de DTOs a `Producto`.
4. **`SeveritosViewModel.kt`** — Sustituye el dummy en `cargarProductos()` por la llamada real a `repository.getProductos()` dentro de `viewModelScope.launch`.
5. **Valida** — Si ves tarjetas con nombre, imagen y precio reales, los pasos 1-4 son correctos.
6. **`SeveritosUiState.kt`** — Implementa los tres estados en `RequestStatus` y añade `requestStatus` a `SeveritosUiState`.
7. **`SeveritosViewModel.kt`** — Añade gestión de Loading y Error en `cargarProductos()`.
8. **`ListaScreen.kt`** — Envuelve la lista en `when(uiState.requestStatus)` y descomenta Loading y Error.

## Señales de avance

### CORE — La lista aparece con datos reales (≈ 6)

Los pasos 1-4 son necesarios para ver datos reales. Sin el mapeo del repositorio, la lista siempre estará vacía aunque los DTOs sean correctos.

> **¿Ves tarjetas con nombre, imagen y precio?** Los pasos 1-4 son correctos.

Si no aparece nada o hay error, revisa los DTOs: algún campo obligatorio del JSON falta o tiene `@SerialName` incorrecto.

> **¿Te atascas en el mapeo DTO → Producto?** Salida de emergencia: adapta `SeveritosUiState`, ViewModel y pantallas para trabajar con `ProductoDto` directamente en lugar de `Producto`. No es la arquitectura correcta pero demuestra que la red funciona.

### NOTABLE — Estados Loading/Error + filtro (7-8)

- `RequestStatus` con tres estados + campo `requestStatus` en `SeveritosUiState`
- Loading y Error en `ListaScreen` (basta con mensaje predefinido para el error)
- `setFiltro()` implementado para que las pestañas funcionen

### SOBRESALIENTE — Paginación + error detallado (9-10)

- Paginación completa (`@Query("page")` en el servicio + bucle en el repositorio)
- Mensaje de error real usando `RequestStatus.Error.message`

### Extra (+1)

Extrae el mapeo a `fun ProductoDto.toProducto(): Producto` en `CartaApiDtos.kt` junto a `getImageUrl()`.

## Ficheros que NO debes modificar (Parte 2)

| Fichero | Motivo |
|---|---|
| `MockInterceptor.kt` / `RetrofitClient.kt` | Simula la red — no tocar |
| `getImageUrl()` en `CartaApiDtos.kt` | Marcado como "No tocar" |
| `ListaScreen.kt` / `DetalleScreen.kt` | UI ya implementada (salvo los TODO indicados) |
| `NavigationDestination.kt` / `Destinations.kt` / `SeveritosNavGraph.kt` | Ya implementados en Parte 1 |

## Estructura del JSON

```json
{
  "mesa": {
    "pagination": {
      "current": 1,
      "last": 2,
      "next_url": "/productos?page=2",
      "record_count": 20
    },
    "productos": [
      {
        "producto_id": 1,
        "numero": 1,
        "nombre_producto": "El clásico",
        "descripcion_producto": "...",
        "detalles": {
          "categoria_producto": "MONTADITO",
          "subcategoria_producto": "De la casa",
          "precio_producto": 1.5,
          "vegetariano_producto": false
        },
        "alergenos_producto": [
          { "nombre_alergeno": "Gluten", "nivel_riesgo": "alto" }
        ]
      }
    ]
  }
}
```

## Tabla resumen Parte 2

| Nivel | Qué se evalúa |
|---|---|
| **CORE (≈ 6)** | DTOs con `@SerialName`, `@GET` en el servicio, mapeo DTO → `Producto`, llamada real en `cargarProductos()` |
| **NOTABLE (7-8)** | `RequestStatus` con tres estados, Loading/Error en UI, filtro por categorías |
| **SOBRESALIENTE (9-10)** | Paginación completa, mensaje de error real |
| **Extra (+1)** | Mapeo extraído a `fun ProductoDto.toProducto()` |
