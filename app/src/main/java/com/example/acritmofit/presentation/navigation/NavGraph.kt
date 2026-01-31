package com.example.acritmofit.presentation.navigation

import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.tooling.preview.Preview
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.example.acritmofit.presentation.ui.screens.CreateEjercicioScreen
import com.example.acritmofit.presentation.ui.screens.Ejercicios
import com.example.acritmofit.presentation.ui.screens.Login
import com.example.acritmofit.presentation.ui.screens.Register
import com.example.acritmofit.presentation.ui.screens.UpdateEjercicioScreen

@Composable
fun NavGraph(startDestination: String = Screen.Login.route) {
    val navController = rememberNavController()

    NavHost(navController = navController, startDestination = startDestination) {

        composable(Screen.Login.route) {
            Login(navController)
        }
        composable(Screen.Register.route) {
            Register(navController)
        }

        composable(Screen.Ejercicios.route) {
            Ejercicios(navController)
        }

        composable(Screen.CreateEjercicioScreen.route) {
            CreateEjercicioScreen(navController)
        }

        composable(Screen.UpdateEjercicioScreen.route) {
            UpdateEjercicioScreen(navController)
        }


    }
}

@Preview(showBackground = true)
@Composable
fun NavGraphPreview() {
    NavGraph()
}