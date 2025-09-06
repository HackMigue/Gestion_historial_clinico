package com.tuequipo.historialclinico.login

import android.widget.Toast
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.text.input.PasswordVisualTransformation
import androidx.compose.ui.unit.dp

@Composable
fun LoginScreen(
    viewModel: LoginViewModel,
    onLoginSuccess: () -> Unit // Callback para notificar a MainActivity que el login fue exitoso
) {
    // Observamos el estado del ViewModel. Cada vez que cambie, esta parte de la UI se recompondrá.
    val uiState by viewModel.loginState
    val context = LocalContext.current

    // LaunchedEffect se usa para ejecutar código suspendido (como mostrar un Toast o navegar)
    // en respuesta a un cambio de estado, sin bloquear la UI.
    LaunchedEffect(key1 = uiState) {
        when (val state = uiState) {
            is LoginUiState.Success -> {
                // Mostramos un mensaje de bienvenida y llamamos al callback para navegar.
                Toast.makeText(context, "¡Bienvenido!", Toast.LENGTH_SHORT).show()
                onLoginSuccess()
            }
            is LoginUiState.Error -> {
                // Mostramos el mensaje de error en un Toast.
                Toast.makeText(context, state.message, Toast.LENGTH_LONG).show()
            }
            else -> Unit // No hacemos nada en los estados Idle o Loading
        }
    }

    // Estructura principal de la pantalla
    Box(
        modifier = Modifier.fillMaxSize(),
        contentAlignment = Alignment.Center
    ) {
        // Usamos una Surface para agrupar los elementos con un fondo del tema.
        Surface(
            modifier = Modifier
                .fillMaxSize()
                .padding(16.dp)
        ) {
            Column(
                verticalArrangement = Arrangement.Center,
                horizontalAlignment = Alignment.CenterHorizontally
            ) {
                Text("Bienvenido", style = MaterialTheme.typography.headlineLarge)
                Spacer(modifier = Modifier.height(8.dp))
                Text("Inicia sesión para continuar", style = MaterialTheme.typography.bodyMedium)
                Spacer(modifier = Modifier.height(48.dp))

                // Campo de Email
                OutlinedTextField(
                    value = viewModel.email.value,
                    onValueChange = { viewModel.email.value = it },
                    label = { Text("Correo Electrónico") },
                    modifier = Modifier.fillMaxWidth(),
                    keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Email),
                    singleLine = true
                )
                Spacer(modifier = Modifier.height(16.dp))

                // Campo de Contraseña
                OutlinedTextField(
                    value = viewModel.password.value,
                    onValueChange = { viewModel.password.value = it },
                    label = { Text("Contraseña") },
                    modifier = Modifier.fillMaxWidth(),
                    visualTransformation = PasswordVisualTransformation(),
                    keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Password),
                    singleLine = true
                )
                Spacer(modifier = Modifier.height(32.dp))

                // Si el estado es "Cargando", mostramos un indicador de progreso.
                // Si no, mostramos el botón.
                if (uiState is LoginUiState.Loading) {
                    CircularProgressIndicator()
                } else {
                    Button(
                        onClick = { viewModel.loginUser() },
                        modifier = Modifier
                            .fillMaxWidth()
                            .height(50.dp)
                    ) {
                        Text("Iniciar Sesión")
                    }
                }
            }
        }
    }
}
