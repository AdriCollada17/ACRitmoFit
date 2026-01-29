package com.example.acritmofit.presentation.navigation

import androidx.compose.runtime.Composable
import androidx.compose.ui.tooling.preview.Preview
import androidx.navigation.NavHost
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.example.acritmofit.presentation.ui.screens.Ejercicios
import com.example.acritmofit.presentation.ui.screens.Login
import com.example.acritmofit.presentation.ui.screens.Register

@Composable
fun NavGraph(startDestination: String = Screen.Login.route) {
    val navController = rememberNavController()

    // Creamos un NavHost que arranque con la pantalla de inicio
    NavHost(navController = navController, startDestination = startDestination) {

        composable(Screen.Login.route) {
            Login(navController)
        }
        composable(Screen.Register.route) {
            Register(navController)
        }

        composable(Screen.Ejercicios.route) { backStackEntry ->
            val id = backStackEntry.arguments?.getString("id")
            Ejercicios(navController, id)
        }

        composable(Screen.CreateEjercicioScreen.route) { backStackEntry ->
            val id = backStackEntry.arguments?.getString("id")
            Ejercicios(navController, id)
        }
    }
}

@Preview(showBackground = true)
@Composable
fun NavGraphPreview() {
    NavGraph()
}