# Examen de Recuperación — Los 100 Severitos

Tienes que completar una aplicación Android para mostrar la carta de un restaurante ficticio. La app ya tiene la estructura completa: navegación, pantallas, ViewModel y estado. **Tu trabajo es conectarla con la API.**

Los datos llegan de una API simulada (no hay servidor real). Un `MockInterceptor` intercepta las peticiones y devuelve el contenido de los ficheros JSON de la carpeta `assets/`. El endpoint es `/productos` y la respuesta está paginada en dos páginas.

---

## Orden sugerido de implementación

Sigue este orden para poder validar cada paso antes de continuar:

1. **`CartaApiDtos.kt`** — Define los DTOs mirando el JSON. Sin esto nada más funciona.
2. **`CartaApiService.kt`** — Añade `@GET` y el tipo de retorno a `getProductos()`.
3. **`SeveritosViewModel.kt`** — Implementa `cargarProductos()` con `viewModelScope.launch` llamando a `repository.getProductos()` y actualizando `_uiState` con los productos. De momento sin gestión de errores.
4. **`CartaRepository.kt`** — Sustituye el `emptyList()` por el mapeo real de DTOs a `Producto`.
5. **Valida** — Ejecuta la app. Si ves tarjetas con nombre, imagen y precio reales, los pasos 1-4 son correctos.
6. **`SeveritosUiState.kt`** — Implementa los tres estados en `RequestStatus` y añade `requestStatus` a `SeveritosUiState`.
7. **`SeveritosViewModel.kt`** — Añade la gestión de Loading y Error en `cargarProductos()`.
8. **`ListaScreen.kt`** — Envuelve la lista en `when(uiState.requestStatus)` y descomenta Loading y Error.
9. **`SeveritosViewModel.kt`** — Implementa `setFiltro()` para que las pestañas funcionen.

---

## Ficheros que debes modificar

### 1. `CartaApiDtos.kt` — Modelos de red (DTOs)

Define las data classes necesarias para que Retrofit pueda deserializar la respuesta JSON.

Consulta el JSON en `assets/carta_page1.json` para ver la estructura. Los campos del JSON usan `snake_case`; necesitarás `@SerialName` para mapearlos a propiedades Kotlin en `camelCase`. Todas las data classes deben llevar `@Serializable`.

> **Pista:** Ya tienes `ProductoDto` con el campo `productoId`. Completa sus campos y añade las data classes que hagan falta para llegar hasta la raíz del JSON.

### 2. `CartaApiService.kt` — Definición del endpoint

Completa la interface `CartaApiService` añadiendo la anotación `@GET` y el tipo de retorno correcto a la función `getProductos()`.

> **Pista:** El tipo de retorno debe ser la data class raíz de tus DTOs. Consulta el bloque `REFERENCIA` del mismo fichero para ver cómo usar `@Query` si quieres añadir paginación.

### 3. `SeveritosUiState.kt` — Estados de la petición

Implementa los tres estados dentro del `sealed interface RequestStatus` y añade el campo `requestStatus` a `SeveritosUiState`.

### 4. `SeveritosViewModel.kt` — Lógica de carga

Implementa `cargarProductos()` para que llame a `repository.getProductos()` dentro de una corrutina y actualice el estado según el resultado.

### 5. `CartaRepository.kt` — Mapeo DTO → Modelo

Una vez tengas tus DTOs, sustituye el `emptyList()` por el mapeo real. Sigue las instrucciones del comentario `TODO NOTABLE` del fichero.

### 6. `ListaScreen.kt` — Gestión de estados en la UI

Envuelve la `LazyColumn` en un `when(uiState.requestStatus)` y descomenta los bloques de Loading y Error.

---

## Progresión y señales de avance

### Nivel CORE — La lista aparece con datos reales (≈ 6)

Completa los DTOs, el endpoint, `cargarProductos()` y el mapeo en el repositorio. Los cuatro pasos son necesarios para ver algo en pantalla.

> **¿Ves tarjetas con nombre, imagen y precio?** Los pasos 1-4 son correctos.

Si la pantalla no muestra nada o aparece un error, revisa tus DTOs: probablemente algún campo obligatorio del JSON no está declarado o tiene el `@SerialName` incorrecto.

> **¿Te atascas en el mapeo DTO → Producto?** Si no consigues hacer funcionar el repositorio, tienes una salida de emergencia: acopla las vistas directamente a `ProductoDto` en lugar de a `Producto`. Tendrás que adaptar `SeveritosUiState`, el ViewModel y las pantallas para que trabajen con `ProductoDto`. No es la arquitectura correcta — el mapeo existe precisamente para separar la red de la UI — pero te permitirá ver datos en pantalla y demostrar que la parte de red funciona. El comentario en `CartaRepository` debería ser suficiente para entender el mapeo sin llegar a esto.

### Nivel NOTABLE — Gestión de estados + filtro (7-8)

- Implementa los tres estados en `RequestStatus` y añade `requestStatus` a `SeveritosUiState`.
- Gestiona Loading y Error en `ListaScreen` usando el `when` sobre `uiState.requestStatus`.
- Para el error basta con mostrar un mensaje predefinido ("Error al cargar los productos").
- Implementa `setFiltro()` en el ViewModel para que las pestañas de categoría funcionen.

### Nivel SOBRESALIENTE — Paginación + error detallado (9-10)

- Implementa la paginación para recuperar todas las páginas (el endpoint necesita el parámetro `@Query("page")`).
- En el estado de error, muestra el mensaje real: `RequestStatus.Error` tiene un campo `message` con el texto de la excepción, úsalo en lugar de un texto fijo.

### Extra (+1) — Mapeo como función de extensión

Extrae el mapeo a una función de extensión `fun ProductoDto.toProducto(): Producto` en `CartaApiDtos.kt`, junto a `getImageUrl()`. El repositorio quedará de una sola línea. Este patrón es idiomático en Kotlin y mantiene el mapeo cerca de donde está definido el DTO.

---

## Ficheros que NO debes modificar

| Fichero | Motivo |
|---|---|
| `MockInterceptor.kt` | Simula la red — no tocar |
| `RetrofitClient.kt` | Ya está configurado |
| `AppNavigation.kt` | Navegación ya cableada |
| `ListaScreen.kt` / `DetalleScreen.kt` | UI ya implementada (salvo los TODO indicados) |
| `getImageUrl()` en `CartaApiDtos.kt` | Marcado como "No tocar" |
| `seleccionarProducto()` en el ViewModel | Ya implementado |

---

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

---

## Tabla resumen

| Nivel | Qué se evalúa |
|---|---|
| **CORE (≈ 6)** | DTOs con `@SerialName`, `CartaApiService` con `@GET`, `cargarProductos()` con `viewModelScope.launch`, mapeo DTO → `Producto` en el repositorio |
| **NOTABLE (7-8)** | `RequestStatus` con tres estados, Loading/Error en la UI, filtro por categorías |
| **SOBRESALIENTE (9-10)** | Paginación completa, mensaje de error real desde `RequestStatus.Error` |
| **Extra (+1)** | Mapeo extraído a `fun ProductoDto.toProducto()` en `CartaApiDtos.kt` |
