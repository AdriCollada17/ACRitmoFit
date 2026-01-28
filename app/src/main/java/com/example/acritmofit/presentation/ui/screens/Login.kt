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
import com.example.acritmofit.presentation.viewmodel.LoginScreenViewModel
import androidx.lifecycle.viewmodel.compose.viewModel

@Composable
fun Login(loginScreenViewModel: LoginScreenViewModel = viewModel()) {
    val username by loginScreenViewModel.username.collectAsState()
    val password by loginScreenViewModel.password.collectAsState()

    Scaffold(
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
                text = "Inicia Sesión",
                fontWeight = FontWeight.Bold,
                style = TextStyle(
                    fontSize = 25.sp,
                )
            )

            Spacer(modifier = Modifier.height(20.dp))

            var user by remember { mutableStateOf("") }
            TextField(
                value = user,
                onValueChange = { user = it },
                label = { Text("Usuario") },
                singleLine = true,
                maxLines = 1
            )

            Spacer(modifier = Modifier.height(10.dp))

            var pw by remember { mutableStateOf("") }
            TextField(
                value = pw,
                onValueChange = { newPassword -> pw = newPassword },
                label = { Text("Contraseña") },
                visualTransformation = PasswordVisualTransformation(),
                singleLine = true,
                maxLines = 1
            )

            Spacer(modifier = Modifier.height(50.dp))

            Button(onClick = {},
                colors = ButtonColors(
                    containerColor = Color.Black,
                    contentColor = Color.White,
                    disabledContentColor = Color.Gray,
                    disabledContainerColor = Color.Gray

                )
            ) {
                Text("Inicia Sesión")
            }
        }
    }
}

@Preview(showBackground = true)
@Composable
fun LoginPreview() {
    Login()
}
