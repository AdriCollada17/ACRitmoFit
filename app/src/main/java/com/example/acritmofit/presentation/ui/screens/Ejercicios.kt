package com.example.acritmofit.presentation.ui.screens

import androidx.compose.foundation.layout.Arrangement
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
import androidx.compose.material.icons.filled.Add
import androidx.compose.material.icons.filled.Delete
import androidx.compose.material.icons.filled.Edit
import androidx.compose.material.icons.filled.ExpandLess
import androidx.compose.material.icons.filled.ExpandMore
import androidx.compose.material.icons.filled.Remove
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonColors
import androidx.compose.material3.Card
import androidx.compose.material3.Checkbox
import androidx.compose.material3.FloatingActionButton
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
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.sp
import androidx.navigation.NavController
import com.example.acritmofit.data.model.Ejercicio
import com.example.acritmofit.presentation.navigation.Screen
import com.example.acritmofit.presentation.ui.components.ActionsMenu
import com.example.acritmofit.presentation.viewmodel.EjerciciosViewModel


@Composable
fun Ejercicios(navController: NavController, EjerciciosViewModel: EjerciciosViewModel = viewModel()) {
    val ejercicios by EjerciciosViewModel.tasks.collectAsState()


    Scaffold (topBar = {
        ActionsMenu("EJERCICIOS", navController)
    },floatingActionButton = {
        FloatingActionButton (onClick = { navController.navigate(Screen.CreateEjercicioScreen.route) }) {
            Icon(Icons.Default.Add, contentDescription = "Agregar")
        }
    },) { innerPadding ->
        Column(Modifier.padding(innerPadding)) {
            Text(
                text = "Listado de tus ejercicios",
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(vertical = 16.dp),
                textAlign = TextAlign.Center,
                style = TextStyle(
                    fontWeight = FontWeight.Bold,
                    fontSize = 20.sp
                )
            )
            Spacer(modifier = Modifier.height(16.dp))
            LazyColumn {
                items(ejercicios) { task ->
                    key(task) {
                        EjerciciosCard(task = task, EjerciciosViewModel = EjerciciosViewModel, navController = navController)
                    }
                }
            }
        }
    }
}

@Composable
fun EjerciciosCard(navController: NavController, task: Ejercicio, EjerciciosViewModel: EjerciciosViewModel) {
    var expanded by remember { mutableStateOf(false) }
    var showDeleteDialog by remember { mutableStateOf(false) }
    // Mostrar AlertDialog
    if (showDeleteDialog) {
        AlertDialog(
            onDismissRequest = { showDeleteDialog = false },
            title = { Text(text = "Eliminar ejercicio ${task.nombre}") },
            text = { Text("¿Estás seguro de que quieres eliminar este ejercicio? Se eliminará permanentemente.") },
            confirmButton = {
                Button(
                    colors = ButtonColors(
                    containerColor = Color.Black,
                    contentColor = Color.White,
                    disabledContentColor = Color.Gray,
                    disabledContainerColor = Color.Gray
                ),onClick = {
                    EjerciciosViewModel.removeEjercicio(task.nombre)
                    showDeleteDialog = false
                }) {
                    Text("Aceptar")
                }
            },
            dismissButton = {
                Button(
                    colors = ButtonColors(
                        containerColor = Color.White,
                        contentColor = Color.Black,
                        disabledContentColor = Color.Gray,
                        disabledContainerColor = Color.Gray
                    ),
                    onClick = { showDeleteDialog = false }) {
                    Text("Cancelar")
                }
            }
        )
    }

    Card(
        modifier = Modifier
            .fillMaxWidth()
            .padding(8.dp),
        onClick = { expanded = !expanded }
    ) {

        Column(modifier = Modifier.padding(16.dp)) {


            Row(
                verticalAlignment = Alignment.CenterVertically,
                modifier = Modifier.fillMaxWidth()
            ) {
                Text(
                    text = task.nombre,
                    fontWeight = FontWeight.Bold,
                    fontSize = 18.sp,
                    modifier = Modifier.weight(1f)
                )
                Icon(
                    imageVector = if (expanded) Icons.Default.ExpandLess else Icons.Default.ExpandMore,
                    contentDescription = null
                )
            }

            if (expanded) {
                Spacer(modifier = Modifier.height(12.dp))


                Row {
                    Text(text = "Descripción: ", fontWeight = FontWeight.Bold)
                    Text(text = task.descripcion)
                }

                Spacer(modifier = Modifier.height(8.dp))

                Row {
                    Text(text = "Músculo: ", fontWeight = FontWeight.Bold)
                    Text(text = task.musculo)
                }

                Spacer(modifier = Modifier.height(8.dp))

                Row {
                    Text(text = "Series: ", fontWeight = FontWeight.Bold)
                    Text(text = task.repeticiones)
                }

                Spacer(modifier = Modifier.height(12.dp))

                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.End
                ) {
                     IconButton(onClick = { navController.navigate(Screen.UpdateEjercicioScreen.route) }) {
                         Icon(
                         imageVector = Icons.Default.Edit,
                         contentDescription = "Editar",)
                     }

                    IconButton(onClick = { showDeleteDialog = true }) {
                        Icon(
                            imageVector = Icons.Default.Delete,
                            contentDescription = "Eliminar",
                            tint = Color.Red
                        )
                    }
                }
            }
        }
    }
}
