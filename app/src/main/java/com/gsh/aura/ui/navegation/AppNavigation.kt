package com.gsh.aura.ui.navigation

import androidx.compose.runtime.Composable
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.gsh.aura.ui.screens.BienvenidaScreen
import com.gsh.aura.ui.screens.HomeScreen
import com.gsh.aura.ui.screens.LoginScreen

@Composable
fun AppNavigation() {
    val navController = rememberNavController()

    NavHost(navController = navController, startDestination = "bienvenida") {

        // 1. Pantalla de Bienvenida
        composable("bienvenida") {
            BienvenidaScreen(
                onComenzar = { navController.navigate("login") }
            )
        }

        // 2. Pantalla de Login
        composable("login") {
            LoginScreen(
                onLoginExitoso = { usuarioId, nombre ->
                    navController.navigate("home/$usuarioId/$nombre")
                }
            )
        }

        // 3. Pantalla Principal (Citas)
        composable("home/{usuarioId}/{nombre}") { backStackEntry ->
            val usuarioId = backStackEntry.arguments?.getString("usuarioId")?.toIntOrNull() ?: 0
            val nombre = backStackEntry.arguments?.getString("nombre") ?: "Usuario"
            HomeScreen(
                usuarioId = usuarioId,
                nombreUsuario = nombre
            )
        }
    }
}