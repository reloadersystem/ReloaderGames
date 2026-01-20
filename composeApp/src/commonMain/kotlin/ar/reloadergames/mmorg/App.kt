package ar.reloadergames.mmorg

import androidx.compose.material3.MaterialTheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.tooling.preview.Preview
import ar.reloadergames.mmorg.navigation.AppNavigation

/**
 * Aplicación principal que configura el tema y la navegación
 * Sigue el principio de responsabilidad única delegando la navegación
 * a un componente especializado
 */
@Composable
@Preview
fun App() {
    MaterialTheme {
        AppNavigation()
    }
}