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
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.compose.runtime.getValue
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.tooling.preview.Preview
import androidx.navigation.NavController
import com.example.acritmofit.presentation.navigation.Screen
import com.example.acritmofit.presentation.ui.components.ActionsMenu
import com.example.acritmofit.presentation.viewmodel.UpdateEjercicioViewModel


@Composable
fun UpdateEjercicioScreen(navController: NavController, UpdateEjercicioViewModel: UpdateEjercicioViewModel = viewModel()) {
    val task by UpdateEjercicioViewModel.task.collectAsState()

    Scaffold(topBar = {
        ActionsMenu("EDITA TUS EJERCICIOS", navController)
    }
    ) { innerPadding ->
        Column(Modifier.padding(innerPadding).padding(16.dp)) {
            TextField(
                modifier = Modifier.fillMaxWidth(),
                value = task.nombre,
                onValueChange = {
                    UpdateEjercicioViewModel.setNombre(it)
                },
                label = { Text("Nombre") }
            )
            Spacer(modifier = Modifier.height(16.dp))

            TextField(
                modifier = Modifier.fillMaxWidth(),
                value = task.descripcion,
                onValueChange = {
                    UpdateEjercicioViewModel.setDescripcion(it)
                },
                label = { Text("Descripción") }
            )
            Spacer(modifier = Modifier.height(16.dp))

            TextField(
                modifier = Modifier.fillMaxWidth(),
                value = task.musculo,
                onValueChange = {
                    UpdateEjercicioViewModel.setMusculo(it)
                },
                label = { Text("Músculo") }
            )
            Spacer(modifier = Modifier.height(16.dp))

            TextField(
                modifier = Modifier.fillMaxWidth(),
                value = task.repeticiones,
                onValueChange = {
                    UpdateEjercicioViewModel.setRepeticiones(it)
                },
                label = { Text("Repeticiones") }
            )

            Spacer(modifier = Modifier.height(24.dp))

            Button(modifier = Modifier.align(Alignment.CenterHorizontally),
                onClick = {navController.navigate(Screen.Ejercicios.route)},
                colors = ButtonColors(
                    containerColor = Color.Black,
                    contentColor = Color.White,
                    disabledContentColor = Color.Gray,
                    disabledContainerColor = Color.Gray
                )
            ) {
                Text("Actualizar")
            }
        }
    }
}

