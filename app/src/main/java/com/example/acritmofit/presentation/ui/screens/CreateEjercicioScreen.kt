package com.example.acritmofit.presentation.ui.screens

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Button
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
import com.example.acritmofit.presentation.viewmodel.CreateEjercicioViewModel


@Composable
fun CreateEjercicioViewModel(CreateEjercicioViewModel: CreateEjercicioViewModel = viewModel()) {
    val task by CreateEjercicioViewModel.task.collectAsState()

    Scaffold(
        topBar = {
            Text("Crear ejercicio")
        }
    ) { innerPadding ->
        Column(Modifier.padding(innerPadding)) {
            TextField(
                modifier = Modifier.fillMaxWidth(),
                value = task.nombre,
                onValueChange = {
                    CreateEjercicioViewModel.setNombre(it)
                }
            )
            Spacer(modifier = Modifier.height(16.dp))

            TextField(
                modifier = Modifier.fillMaxWidth(),
                value = task.descripcion,
                onValueChange = {
                    CreateEjercicioViewModel.setDescripcion(it)
                }
            )
            Spacer(modifier = Modifier.height(16.dp))

            TextField(
                modifier = Modifier.fillMaxWidth(),
                value = task.musculo,
                onValueChange = {
                    CreateEjercicioViewModel.setMusculo(it)
                }
            )
            Spacer(modifier = Modifier.height(16.dp))

            TextField(
                modifier = Modifier.fillMaxWidth(),
                value = task.repeticiones,
                onValueChange = {
                    CreateEjercicioViewModel.setRepeticiones(it)
                }
            )

            Button(
                modifier = Modifier.align(Alignment.CenterHorizontally),
                onClick = { CreateEjercicioViewModel.save() }
            ) {
                Text("Guardar")
            }
        }
    }
}