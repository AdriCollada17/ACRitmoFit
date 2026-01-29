package com.example.acritmofit.presentation.ui.screens

import androidx.compose.runtime.Composable

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ExpandLess
import androidx.compose.material.icons.filled.ExpandMore
import androidx.compose.material.icons.filled.Remove
import androidx.compose.material3.Button
import androidx.compose.material3.Card
import androidx.compose.material3.Checkbox
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TextField
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.key
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.compose.runtime.getValue
import androidx.compose.ui.tooling.preview.Preview
import androidx.navigation.NavController
import com.example.acritmofit.data.model.Ejercicio
import com.example.acritmofit.presentation.ui.components.ActionsMenu
import com.example.acritmofit.presentation.viewmodel.EjerciciosViewModel


@Composable
fun Ejercicios(navController: NavController, id: String?, EjerciciosViewModel: EjerciciosViewModel = viewModel()) {
    val ejercicios by EjerciciosViewModel.tasks.collectAsState()

    Scaffold (topBar = {
        ActionsMenu("Ejercicos", navController)
    }) { innerPadding ->
        Column(Modifier.padding(innerPadding)) {
            Text("Listado de tareas")
            Spacer(modifier = Modifier.height(16.dp))
            LazyColumn {
                items(ejercicios) { task ->
                    key(task) {
                        EjerciciosCard(task = task, EjerciciosViewModel = EjerciciosViewModel)
                    }
                }
            }
        }
    }
}

@Composable
fun EjerciciosCard(task: Ejercicio, EjerciciosViewModel: EjerciciosViewModel) {
    var expanded by remember { mutableStateOf(false) }
    Card(
        modifier = Modifier
            .fillMaxWidth(),
        onClick = {
            expanded = !expanded
        }
    ) {
        Column {
            if (!expanded) {
                Row(
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Icon(
                        imageVector = Icons.Default.ExpandMore,
                        contentDescription = "Expandir"
                    )
                    Text(task.nombre)
                }
            } else {
                Row(
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Icon(
                        imageVector = Icons.Default.ExpandLess,
                        contentDescription = "Contraer"
                    )
                    Text(task.nombre)
                }

                Spacer(modifier = Modifier.height(16.dp))

                Text(task.descripcion)

                Spacer(modifier = Modifier.height(16.dp))

                Text(task.musculo)

                Spacer(modifier = Modifier.height(16.dp))

                Text(task.repeticiones)

                Spacer(modifier = Modifier.height(16.dp))

                IconButton(onClick = { EjerciciosViewModel.removeEjercicio(task.nombre) }) {
                    Icon(
                        imageVector = Icons.Default.Remove,
                        contentDescription = "Icono de eliminar"
                    )
                }
            }
        }
    }
}
