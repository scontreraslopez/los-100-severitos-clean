# CLAUDE.md

This file provides guidance to Claude Code (claude.ai/code) when working with code in this repository.

## Contexto del repo

Proyecto de examen de recuperación de Android (DAM/DAW). Aplicación Compose + MVVM + Retrofit que muestra la carta de un restaurante ficticio. La red está **simulada** mediante un `MockInterceptor` que devuelve los JSON de `app/src/main/assets/` — no hay backend real.

El repo se distribuye en **tres ramas** que representan tres estados del proyecto:

| Rama | Estado | Uso |
|---|---|---|
| `main` | Solución propuesta completa | Referencia del profesor |
| `starting-retrofit-only` | Parte 2 del examen (Retrofit) en TODOs | Alumnos que solo recuperan Retrofit |
| `starting-retrofit-and-nav` | Parte 1 (MVVM+Nav) y Parte 2 (Retrofit) en TODOs | Alumnos que recuperan ambas partes |

El enunciado completo para los alumnos está en `ENUNCIADO.md`. La arquitectura, simplificaciones didácticas y criterios de evaluación están en `README.md` — leerlos antes de proponer cambios grandes.

## Comandos

```bash
./gradlew assembleDebug          # Compila APK debug
./gradlew installDebug           # Instala en dispositivo/emulador conectado
./gradlew lint                   # Android Lint
./gradlew test                   # Unit tests
./gradlew connectedAndroidTest   # Instrumented tests
```

En Windows usar `gradlew.bat`. Para ejecutar un único test: `./gradlew test --tests "net.iessochoa.sergiocontreras.los_100_severitos.ClaseTest.nombreTest"`.

## Arquitectura (big picture)

Flujo de datos unidireccional:

```
MockInterceptor (assets/*.json)
  → CartaApiService (Retrofit, @GET "/productos")
  → CartaRepository (mapea DTO → Producto de dominio, gestiona paginación)
  → SeveritosViewModel (expone StateFlow<SeveritosUiState>)
  → Los100SeveritosApp / SeveritosNavGraph (collectAsState)
  → ListaScreen / DetalleScreen (stateless)
```

**Decisiones estructurales que no son evidentes desde los ficheros:**

- **Un único ViewModel compartido** (`SeveritosViewModel`) para lista y detalle. El producto seleccionado vive en `SeveritosUiState.productoSeleccionado`; `DetalleScreen` lo lee del estado — no hace petición propia ni existe `getProducto(id)`. Esto es una simplificación didáctica consciente (ver `README.md` sección "Simplificaciones").
- **`AndroidViewModel` en vez de `ViewModel`**: solo porque `MockInterceptor` necesita `Context` para leer assets. No hay DI (Hilt/Koin) intencionadamente.
- **Navegación estilo `codex-of-rivia`**: `NavigationDestination` (interface con `route` + `title`) + un `object` por destino en `Destinations.kt` + `SeveritosNavGraph` separado del `Scaffold`/`TopAppBar` que viven en `Los100SeveritosApp.kt`. El título de la `CenterAlignedTopAppBar` es dinámico según `currentBackStackEntry`.
- **DTOs anidados con `snake_case`**: el JSON tiene estructura `mesa.productos[].detalles.*` y `alergenos_producto[]`. Todos los campos requieren `@SerialName` porque los nombres Kotlin usan camelCase. El mapeo DTO→dominio vive en `CartaRepository` (y/o como extensión `ProductoDto.toProducto()` en `CartaApiDtos.kt` — esto último es el "+1 extra" del examen).
- **Imágenes desde assets**: `ProductoDto.getImageUrl()` devuelve `file:///android_asset/producto_${id}.png`; Coil 3 las carga directamente.
- **Paginación**: la API simulada tiene 2 páginas (`/productos?page=1`, `/productos?page=2`). Implementar la paginación completa con `@Query("page")` es criterio de Sobresaliente.

## Al trabajar en este repo

- **No tocar** `MockInterceptor.kt` ni `RetrofitClient.kt`: son la red simulada y los alumnos no deben modificarlos.
- Al cambiar `main` (solución), revisa si hace falta propagar el cambio a las ramas `starting-*` (los TODOs de los alumnos). Los puntos de partida divergen de `main` en los ficheros stubbed, no en arquitectura.
- Los niveles de evaluación (CORE ≈6, NOTABLE 7-8, SOBRESALIENTE 9-10, Extra +1) están definidos en `ENUNCIADO.md`. Si mueves trabajo entre niveles, actualiza la tabla resumen correspondiente.
- El proyecto **no compila de entrada** en las ramas `starting-*` — es parte del ejercicio. No intentes "arreglarlo" en esas ramas.
