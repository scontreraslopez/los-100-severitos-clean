package net.iessochoa.sergiocontreras.los_100_severitos.ui

import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.runtime.Composable
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.NavHostController
import androidx.navigation.compose.rememberNavController
import net.iessochoa.sergiocontreras.los_100_severitos.ui.screens.SeveritosViewModel

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun Los100SeveritosApp(
    viewModel: SeveritosViewModel = viewModel(),
    navController: NavHostController = rememberNavController()
) {

    // Recoge el estado del ViewModel:
    //   val uiState by viewModel.uiState.collectAsState()
    //
    // Para saber la ruta actual y si se puede volver atrás:
    //   val backStackEntry by navController.currentBackStackEntryAsState()
    //   val currentRoute = backStackEntry?.destination?.route
    //   val canNavigateBack = navController.previousBackStackEntry != null
    //
    // Implementa un Scaffold con CenterAlignedTopAppBar:
    //   - title: texto dinámico según currentRoute (nombre del producto en detalle, nombre de la app en lista)
    //   - navigationIcon: si canNavigateBack, muestra un IconButton con ArrowBack que llame a navController.navigateUp()
    //      el icono lo tienes en imageVector = Icons.AutoMirrored.Filled.ArrowBack
    //
    // En el content del Scaffold llama a tu NavHost pasando navController, viewModel, uiState y el padding.
}
