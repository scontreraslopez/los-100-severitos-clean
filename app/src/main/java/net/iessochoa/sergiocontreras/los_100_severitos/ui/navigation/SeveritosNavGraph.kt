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

// TODO: Implementa una función Composable que contenga el NavHost con las dos pantallas.
// Necesita recibir: navController, viewModel, uiState y modifier.
//
// Estructura:
//   NavHost(navController, startDestination = TuDestinoLista.route) {
//       composable(TuDestinoLista.route) {
//           ListaScreen(
//               uiState = uiState,
//               onProductoClick = { producto ->
//                   // viewmodel guarda el producto seleccionado
//                   // navController.navigate a la ruta de detalle
//               },
//               onFiltroChange = { categoria -> viewModel.setFiltro(categoria) },
//               onReintentar = { viewModel.cargarProductos() }
//           )
//       }
//       composable(TuDestinoDetalle.route) {
//           DetalleScreen(producto = uiState.productoSeleccionado)
//       }
//   }