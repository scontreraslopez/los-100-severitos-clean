package net.iessochoa.sergiocontreras.los_100_severitos.ui

import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.CenterAlignedTopAppBar
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.NavHostController
import androidx.navigation.compose.currentBackStackEntryAsState
import androidx.navigation.compose.rememberNavController
import net.iessochoa.sergiocontreras.los_100_severitos.ui.navigation.CartaNavHost
import net.iessochoa.sergiocontreras.los_100_severitos.ui.navigation.DetalleDestination
import androidx.compose.foundation.layout.padding
import net.iessochoa.sergiocontreras.los_100_severitos.ui.screens.SeveritosViewModel

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun Los100SeveritosApp(
    viewModel: SeveritosViewModel = viewModel(),
    navController: NavHostController = rememberNavController()
) {
    val uiState by viewModel.uiState.collectAsState()
    val backStackEntry by navController.currentBackStackEntryAsState()
    val currentRoute = backStackEntry?.destination?.route
    val canNavigateBack = navController.previousBackStackEntry != null

    val title = when (currentRoute) {
        DetalleDestination.route -> uiState.productoSeleccionado?.nombre ?: "Detalle"
        else -> "Los 100 Severitos"
    }

    Scaffold(
        topBar = {
            CenterAlignedTopAppBar(
                title = { Text(title) },
                navigationIcon = {
                    if (canNavigateBack) {
                        IconButton(onClick = { navController.navigateUp() }) {
                            Icon(
                                imageVector = Icons.AutoMirrored.Filled.ArrowBack,
                                contentDescription = "Volver"
                            )
                        }
                    }
                }
            )
        }
    ) { innerPadding ->
        CartaNavHost(
            navController = navController,
            viewModel = viewModel,
            uiState = uiState,
            modifier = Modifier.padding(innerPadding)
        )
    }
}
