package ar.reloadergames.mmorg.navigation

/**
 * Definición de las rutas de navegación de la aplicación
 * Sigue el principio de responsabilidad única mantienendo las rutas centralizadas
 */
sealed class AppDestinations(val route: String) {
    data object Home : AppDestinations("home")
    data object Ruleta : AppDestinations("ruleta")
}
