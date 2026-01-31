package com.example.acritmofit.presentation.navigation

sealed class Screen(val route: String) {
    data object Ejercicios : Screen("ejercicios")
    data object Register : Screen("register")

    data object Login : Screen("login")

    data object UpdateEjercicioScreen : Screen("edit")

    data object CreateEjercicioScreen : Screen("add")

    data object Details : Screen("details/{id}") {
        fun createRoute(id: String) = "details/$id"
    }
}