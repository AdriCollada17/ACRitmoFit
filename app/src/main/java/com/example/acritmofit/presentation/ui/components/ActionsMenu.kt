package com.example.acritmofit.presentation.ui.components


import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material.icons.filled.Menu
import androidx.compose.material3.DropdownMenu
import androidx.compose.material3.DropdownMenuItem
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.navigation.NavController
import com.example.acritmofit.presentation.navigation.Screen

@Composable
@OptIn(ExperimentalMaterial3Api::class)
fun ActionsMenu(
    title: String,
    navController: NavController
) {
    // Estado para controlar la visibilidad del menú
    var expanded by remember { mutableStateOf(false) }

    // Barra de herramientas (TopAppBar)
    TopAppBar(
        title = { Text(title) },
        actions = {
            // Botón de menú
            IconButton(onClick = { expanded = true }) {
                Icon(
                    imageVector = Icons.Default.Menu,
                    contentDescription = "Menú"
                )
            }

            // Menú desplegable
            DropdownMenu(
                expanded = expanded,
                onDismissRequest = { expanded = false }
            ) {
                DropdownMenuItem(
                    text = { Text("Atrás") },
                    leadingIcon = {
                        Icon(
                            imageVector = Icons.AutoMirrored.Filled.ArrowBack,
                            contentDescription = "Atrás"
                        )
                    },
                    onClick = {
                        // Acción 1
                        expanded = false
                        navController.popBackStack()
                    }
                )
                DropdownMenuItem(
                    text = {
                        Text("Ejercicios")
                    },
                    onClick = {
                        // Acción 2
                        expanded = false
                        navController.navigate(Screen.Ejercicios.route)
                    }
                )
                DropdownMenuItem(
                    text = {
                        Text("Añadir ejercicio")
                    },
                    onClick = {
                        // Acción 2
                        expanded = false
                        navController.navigate(Screen.CreateEjercicioScreen.route)
                    }
                )

                // Línea divisoria entre elementos
                HorizontalDivider()
                DropdownMenuItem(
                    text = {
                        Text("Logout")
                    },
                    onClick = {
                        // Simplemente cierra el menú desplegable
                        expanded = false
                        navController.navigate(Screen.Login.route)
                    }
                )
            }
        }
    )
}