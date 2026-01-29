package com.example.acritmofit.presentation.navigation

sealed class Screen(val route: String) {
    data object Login : Screen("home")
    data object Register : Screen("login")

    data object Ejercicios : Screen("ej")

    data object CreateEjercicioScreen : Screen("add")

    data object Details : Screen("details/{id}") {
        fun createRoute(id: String) = "details/$id"
    }
}