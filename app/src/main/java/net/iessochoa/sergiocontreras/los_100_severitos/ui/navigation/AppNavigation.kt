package net.iessochoa.sergiocontreras.los_100_severitos.ui.navigation

import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.navigation.NavHostController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import net.iessochoa.sergiocontreras.los_100_severitos.ui.screens.SeveritosUiState
import net.iessochoa.sergiocontreras.los_100_severitos.ui.screens.SeveritosViewModel
import net.iessochoa.sergiocontreras.los_100_severitos.ui.screens.detalle.DetalleScreen
import net.iessochoa.sergiocontreras.los_100_severitos.ui.screens.lista.ListaScreen

object ListaDestination {
    const val route = "lista"
}

object DetalleDestination {
    const val route = "detalle"
}

@Composable
fun CartaNavHost(
    navController: NavHostController,
    viewModel: SeveritosViewModel,
    uiState: SeveritosUiState,
    modifier: Modifier = Modifier
) {
    NavHost(
        navController = navController,
        startDestination = ListaDestination.route,
        modifier = modifier
    ) {
        composable(ListaDestination.route) {
            ListaScreen(
                uiState = uiState,
                onProductoClick = { producto ->
                    viewModel.seleccionarProducto(producto)
                    navController.navigate(DetalleDestination.route)
                },
                onFiltroChange = { categoria -> viewModel.setFiltro(categoria) },
                onReintentar = { viewModel.cargarProductos() }
            )
        }
        composable(DetalleDestination.route) {
            DetalleScreen(producto = uiState.productoSeleccionado)
        }
    }
}
