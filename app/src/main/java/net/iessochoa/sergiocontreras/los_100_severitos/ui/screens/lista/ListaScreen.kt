package net.iessochoa.sergiocontreras.los_100_severitos.ui.screens.lista

import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.Button
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.SecondaryTabRow
import androidx.compose.material3.Tab
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import net.iessochoa.sergiocontreras.los_100_severitos.data.model.Categoria
import net.iessochoa.sergiocontreras.los_100_severitos.data.model.Producto
import net.iessochoa.sergiocontreras.los_100_severitos.ui.components.ProductoItem
import net.iessochoa.sergiocontreras.los_100_severitos.ui.screens.SeveritosUiState

@Composable
fun ListaScreen(
    uiState: SeveritosUiState,
    onProductoClick: (Producto) -> Unit,
    onFiltroChange: (Categoria?) -> Unit,
    onReintentar: () -> Unit,
    modifier: Modifier = Modifier
) {
    val categorias: List<Categoria?> = listOf(null) + Categoria.entries

    Column(modifier = modifier) {
        SecondaryTabRow(selectedTabIndex = categorias.indexOf(uiState.filtro).coerceAtLeast(0)) {
            categorias.forEach { cat ->
                Tab(
                    selected = uiState.filtro == cat,
                    onClick = { onFiltroChange(cat) }
                ) {
                    Text(
                        cat?.name?.lowercase()?.replaceFirstChar { it.uppercaseChar() } ?: "Todos"
                    )
                }
            }
        }

        // TODO NOTABLE: Cuando el estado sea Loading, muestra un indicador de carga centrado en pantalla
        // Cuando la aplicación este cargando muestre este bloque
        //     Box(
        //         modifier = Modifier.fillMaxSize(),
        //         contentAlignment = Alignment.Center
        //     ) {
        //         CircularProgressIndicator()
        //     }
        // }

        // TODO NOTABLE: Cuando el estado sea Error, muestra el mensaje de error y un botón de reintento
        // Cuando haya pasado un error cargando los productos muestre este bloque.
        // Si no estas capturando el mensaje de error cambia la línea text = status.message por un mensaje predefinido
        //     Box(
        //         modifier = Modifier.fillMaxSize(),
        //         contentAlignment = Alignment.Center
        //     ) {
        //         Column(horizontalAlignment = Alignment.CenterHorizontally) {
        //             Text(
        //                 text = status.message,
        //                 color = MaterialTheme.colorScheme.error,
        //                 style = MaterialTheme.typography.bodyLarge
        //             )
        //             Button(
        //                 onClick = onReintentar,
        //                 modifier = Modifier.padding(top = 16.dp)
        //             ) {
        //                 Text("Reintentar")
        //             }
        //         }
        //     }
        // }

        // TODO: Una vez hayas implementado los estados, condiciona este bloque excluivamente al Success
        LazyColumn {
            items(uiState.productos, key = { it.id }) { producto ->
                ProductoItem(
                    producto = producto,
                    onClick = { onProductoClick(producto) }
                )
            }
        }

    }

}

