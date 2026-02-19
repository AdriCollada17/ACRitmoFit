package com.example.acritmofit.presentation.ui.screens

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonColors
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TextField
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp

import androidx.compose.runtime.getValue
import androidx.compose.ui.graphics.Color
import androidx.navigation.NavController
import com.example.acritmofit.presentation.navigation.Screen
import com.example.acritmofit.presentation.ui.components.ActionsMenu
import com.example.acritmofit.presentation.viewmodel.CreateEjercicioViewModel
import org.koin.androidx.compose.koinViewModel

@Composable
fun CreateEjercicioScreen(navController: NavController, CreateEjercicioViewModel: CreateEjercicioViewModel = koinViewModel()) {
    val task by CreateEjercicioViewModel.task.collectAsState()

    Scaffold(topBar = {
        ActionsMenu("AÑADE EJERCICIOS", navController)
    },
    ) { innerPadding ->
        Column(Modifier.padding(innerPadding)) {
            TextField(
                modifier = Modifier.fillMaxWidth(),
                value = task.nombre,
                onValueChange = {
                    CreateEjercicioViewModel.setNombre(it)
                },
                        label = { Text("Nombre") }
            )
            Spacer(modifier = Modifier.height(16.dp))

            TextField(
                modifier = Modifier.fillMaxWidth(),
                value = task.descripcion,
                onValueChange = {
                    CreateEjercicioViewModel.setDescripcion(it)
                },
                label = { Text("Descripcion") }
            )
            Spacer(modifier = Modifier.height(16.dp))

            TextField(
                modifier = Modifier.fillMaxWidth(),
                value = task.musculo,
                onValueChange = {
                    CreateEjercicioViewModel.setMusculo(it)
                },
                label = { Text("Músculo") }
            )
            Spacer(modifier = Modifier.height(16.dp))

            TextField(
                modifier = Modifier.fillMaxWidth(),
                value = task.repeticiones,
                onValueChange = {
                    CreateEjercicioViewModel.setRepeticiones(it)
                },
                label = { Text("Repeticiones") }
            )
            Spacer(modifier = Modifier.height(16.dp))

            Button(modifier = Modifier.align(Alignment.CenterHorizontally),
                onClick = {CreateEjercicioViewModel.save()
                           navController.navigate(Screen.Ejercicios.route)
                          },
                colors = ButtonColors(
                    containerColor = Color.Black,
                    contentColor = Color.White,
                    disabledContentColor = Color.Gray,
                    disabledContainerColor = Color.Gray
                )
            ) {
                Text("Añadir")
            }
        }
    }
}
