package ar.reloadergames.mmorg.navigation

import androidx.compose.runtime.Composable
import androidx.navigation.NavHostController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import ar.reloadergames.mmorg.ui.screens.PantallaRuleta
import ar.reloadergames.mmorg.ui.screens.PantallaHome

/**
 * Composable principal de navegación que maneja el flujo de pantallas
 * Implementa el patrón de navegación de Jetpack Compose
 * Mantiene separadas las responsabilidades de navegación y UI
 */
@Composable
fun AppNavigation(
    navController: NavHostController = rememberNavController()
) {
    NavHost(
        navController = navController,
        startDestination = AppDestinations.Home.route
    ) {
        composable(AppDestinations.Home.route) {
            PantallaHome(
                onNavigateToRuleta = {
                    navController.navigate(AppDestinations.Ruleta.route)
                }
            )
        }

        composable(AppDestinations.Ruleta.route) {
            PantallaRuleta(
                onNavigateBack = {
                    navController.popBackStack()
                }
            )
        }
    }
}
