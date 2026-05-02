# Los 100 Severitos

Aplicación Android de ejemplo para examen de DAM/DAW. Muestra la carta de un restaurante ficticio llamado "Los 100 Severitos", con listado de productos filtrable por categoría y pantalla de detalle.

## Ramas

Tenemos 3 ramas, cada una en un estado:

- **Rama main**: Solución de referencia propuesta para el ejercicio.
- **Rama starting-retrofit-only**: Punto de arranque del examen sólo para la parte de retrofit.
- **Rama starting-retrofit-and-nav**: Punto de arranque del examen para la parte de retrofit + MVVM y navegación.

---

## Descripción funcional

- **Pantalla de lista**: muestra todos los productos de la carta (montaditos, aperitivos, bebidas) con imagen, número, nombre y precio. Incluye filtro por categoría mediante pestañas y gestión de estados de carga/error con botón de reintento.
- **Pantalla de detalle**: muestra la información completa del producto seleccionado (imagen, descripción, precio, alérgenos, indicador vegetariano).
- **Datos simulados**: la app no conecta a ninguna API real. Un `MockInterceptor` intercepta todas las peticiones y devuelve los JSON de la carpeta `assets/`, simulando una API paginada de dos páginas.

---

## Arquitectura

```
data/
  network/          → DTOs, CartaApiService (Retrofit), MockInterceptor, RetrofitClient (singleton)
  model/            → Modelos de dominio: Producto, Categoria
  repository/       → CartaRepository: mapeo DTO → Producto, paginación
ui/
  components/       → ProductoItem (tarjeta reutilizable), PrecioText (formateador de precio)
  navigation/       → AppNavigation: NavHost, instancia el ViewModel, pasa estado a las screens
  screens/
    SeveritosUiState.kt   → Estado único de la app (data class + sealed RequestStatus)
    SeveritosViewModel.kt → ViewModel único que gestiona toda la lógica
    lista/          → ListaScreen (stateless: recibe uiState + callbacks)
    detalle/        → DetalleScreen (stateless: recibe Producto?)
  Los100SeveritosApp.kt   → Scaffold + TopAppBar + NavHost raíz
```

**Flujo de datos:**
`MockInterceptor (assets/)` → `CartaApiService (Retrofit)` → `CartaRepository (mapeo DTO→Producto)` → `SeveritosViewModel (StateFlow<SeveritosUiState>)` → `AppNavigation (collectAsState)` → `Composables (parámetros)`

**Stack tecnológico:**
- Jetpack Compose + Material 3
- Navigation Compose 2
- Retrofit 2 + OkHttp + kotlinx.serialization
- Coil 3 (carga de imágenes desde assets)
- ViewModel + StateFlow (MVVM)

---

## Estructura del JSON (snake_case + objetos anidados)

Los campos usan `snake_case` en el JSON y requieren `@SerialName` en los DTOs. La estructura anidada (`detalles`, `alergenos_producto`) es parte del ejercicio:

```json
{
  "mesa": {
    "pagination": { "current": 1, "last": 2, "next_url": "/productos?page=2", "record_count": 20 },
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

## Simplificaciones del examen

Estas decisiones se tomaron conscientemente para reducir la complejidad durante el examen. En un proyecto real de producción **no deben aplicarse**. Se listan para que el alumno sea consciente de la deuda técnica y para que el docente evalúe si levantarlas en ediciones futuras.

---

### 1. Sin inyección de dependencias (Hilt / Koin)

`RetrofitClient` es un `object` de Kotlin (singleton estático) y el repositorio se instancia directamente dentro del ViewModel:

```kotlin
// Examen — instanciación manual
private val repository = CartaRepository(application)
```

En producción se usaría **Hilt** o **Koin** para inyectar el repositorio como dependencia, lo que facilita los tests unitarios y elimina el acoplamiento entre capas. Un paso intermedio sin librerías externas es el patrón **AppContainer**: un contenedor de dependencias instanciado en `Application.onCreate()` que se pasa al ViewModel mediante un `ViewModelProvider.Factory`. Es más verboso que Hilt pero 100% transparente — útil para entender lo que Hilt hace por debajo.

---

### 2. Navigation Compose v2 con rutas como String

Las rutas de navegación son literales de texto sin ningún tipo de seguridad:

```kotlin
navController.navigate("detalle")  // string hardcoded, sin argumentos tipados
```

Con **Navigation 3** (o Navigation 2 con rutas serializables) los destinos son clases de datos, eliminando los errores tipográficos y los casteos manuales de argumentos.

---

### 3. `AndroidViewModel` forzado por el MockInterceptor

Los ViewModels extienden `AndroidViewModel` únicamente porque el `MockInterceptor` necesita un `Context` para leer los assets. En producción, con inyección de dependencias real, el repositorio llegaría ya construido al ViewModel y bastaría con `ViewModel` simple.

---

### 4. Un único ViewModel para toda la app

Existe un solo `SeveritosViewModel` compartido entre la pantalla de lista y la de detalle. El producto seleccionado se almacena en `SeveritosUiState.productoSeleccionado` y la pantalla de detalle lo lee directamente sin hacer ninguna petición adicional:

```kotlin
// DetalleScreen recibe el producto ya cargado — no hay loading ni retry
fun DetalleScreen(producto: Producto?, modifier: Modifier = Modifier)
```

En producción cada feature tendría su propio ViewModel con su propio ciclo de vida, y la pantalla de detalle haría su propia petición a `GET /productos/{id}`.

---

### 5. `Thread.sleep()` para simular latencia de red

```kotlin
Thread.sleep(1500 + (Math.random() * 800).toLong()) // Bloquea el hilo de OkHttp
```

Bloquear un hilo es una práctica prohibida en producción. La latencia real de red es asíncrona por naturaleza. Aquí se hace solo para que el indicador de carga sea visible durante el desarrollo.

---

### 6. `getProducto(id)` reemplazado por estado compartido

En lugar de tener un endpoint `GET /productos/{id}`, la pantalla de detalle reutiliza la lista ya cargada en el estado compartido. Si hubiese ViewModels separados, el detalle tendría que relanzar la descarga completa para encontrar un producto por ID:

```kotlin
// Esto se evita gracias al ViewModel único y el estado compartido
suspend fun getProducto(id: Int): Producto? = getProductos().find { it.id == id }
```

En producción existiría un endpoint dedicado y/o una caché local con **Room**.

---

### 7. Sin caché local (Room / DataStore)

Cada arranque de la app lanza las peticiones de red (lectura de assets). En producción habría una base de datos Room como fuente de verdad única (*single source of truth*), con la red actuando solo para refrescar datos.

---

## Notas de implementación

### Lambdas vs. referencias a función en callbacks

Los callbacks del NavHost se escriben como lambdas explícitas en lugar de referencias a función (`viewModel::setFiltro`):

```kotlin
// Forma usada en este proyecto — más legible para el alumno
onFiltroChange = { categoria -> viewModel.setFiltro(categoria) },
onReintentar = { viewModel.cargarProductos() }

// Equivalente con referencia a función — mismo bytecode, sintaxis menos obvia
onFiltroChange = viewModel::setFiltro,
onReintentar = viewModel::cargarProductos
```

Ambas formas son idénticas en comportamiento. Se ha elegido la lambda porque hace explícito el parámetro que se pasa y la función que se llama.

---

## Nivel de dificultad del examen

| Nivel | Qué se evalúa |
|---|---|
| **CORE (aprobar)** | DTOs con `@SerialName`, `CartaApiService`, `SeveritosViewModel` con `viewModelScope.launch`, UI con Coil |
| **NOTABLE (7-8)** | DTOs anidados (`detalles`, `alergenos`), `SeveritosUiState` con `RequestStatus` (Loading/Error/Success), navegación al detalle |
| **SOBRESALIENTE (9-10)** | Filtro por categorías con tabs, paginación completa |
