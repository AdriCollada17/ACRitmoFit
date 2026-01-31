package com.example.acritmofit.presentation.ui.screens

import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.input.PasswordVisualTransformation
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.example.acritmofit.R
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.sp
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.NavController
import com.example.acritmofit.presentation.navigation.Screen
import com.example.acritmofit.presentation.viewmodel.LoginScreenViewModel
import com.example.acritmofit.presentation.viewmodel.RegisterScreenViewModel
import androidx.compose.runtime.getValue
import com.example.acritmofit.presentation.ui.components.ActionsMenu
import kotlinx.coroutines.launch

@Composable
fun Register(navController: NavController, registerScreenViewModel: RegisterScreenViewModel = viewModel()) {
    val email by registerScreenViewModel.email.collectAsState()
    val name by registerScreenViewModel.name.collectAsState()
    val user by registerScreenViewModel.user.collectAsState()
    val pw by registerScreenViewModel.pw.collectAsState()
    val pw2 by registerScreenViewModel.pw2.collectAsState()

    val snackbarHostState = remember { SnackbarHostState() }
    val scope = rememberCoroutineScope()

    val regEnabled by remember {
        derivedStateOf {
            email.isNotBlank() && name.isNotBlank() && user.isNotBlank() && pw.isNotBlank() && pw2.isNotBlank() && pw.isNotBlank() == pw2.isNotBlank()
        }
    }

    Scaffold(
        snackbarHost = { SnackbarHost(snackbarHostState) },
        topBar = {
        ActionsMenu("", navController)
    },
        modifier = Modifier.fillMaxSize()
    ) { innerPadding ->

        Column(
            modifier = Modifier
                .padding(innerPadding)
                .fillMaxSize(),
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.Top
        ) {

            Image(
                painter = painterResource(id = R.drawable.logo),
                contentDescription = "logo",
                modifier = Modifier
                    .padding(top = 5.dp)
            )

            Spacer(modifier = Modifier.height(70.dp))

            Text(
                text = "Regístrate",
                fontWeight = FontWeight.Bold,
                style = TextStyle(
                    fontSize = 25.sp,
                )
            )

            Spacer(modifier = Modifier.height(20.dp))

            TextField(
                value = email,
                onValueChange = { registerScreenViewModel.setEmail(it) },
                label = { Text("Correo electrónico") },
                singleLine = true,
                maxLines = 1
            )

            Spacer(modifier = Modifier.height(10.dp))

            TextField(
                value = name,
                onValueChange = { registerScreenViewModel.setName(it) },
                label = { Text("Nombre y apellidos") },
                singleLine = true,
                maxLines = 1
            )

            Spacer(modifier = Modifier.height(10.dp))

            TextField(
                value = user,
                onValueChange = {registerScreenViewModel.setUser(it) },
                label = { Text("Usuario") },
                singleLine = true,
                maxLines = 1
            )

            Spacer(modifier = Modifier.height(10.dp))

            TextField(
                value = pw,
                onValueChange = { registerScreenViewModel.setPw(it) },
                label = { Text("Contraseña") },
                visualTransformation = PasswordVisualTransformation(),
                singleLine = true,
                maxLines = 1
            )

            Spacer(modifier = Modifier.height(10.dp))


            TextField(
                value = pw2,
                onValueChange = { registerScreenViewModel.setPw2(it) },
                label = { Text("Repite la contraseña") },
                visualTransformation = PasswordVisualTransformation(),
                singleLine = true,
                maxLines = 1
            )
            TextButton(
                onClick = {navController.navigate(Screen.Login.route)}
            ) {
                Text("¿Ya tienes una cuenta? Inicia sesión")
            }

            Spacer(modifier = Modifier.height(50.dp))

            Button(
                enabled = regEnabled,
                onClick = {navController.navigate(Screen.Ejercicios.route)
                    scope.launch {
                    snackbarHostState.showSnackbar("Registro válido, entrando...")
                }},
                colors = ButtonColors(
                    containerColor = Color.Black,
                    contentColor = Color.White,
                    disabledContentColor = Color.Gray,
                    disabledContainerColor = Color.Gray
                )
            ) {
                Text("Regístrate")
            }
        }
    }
}

