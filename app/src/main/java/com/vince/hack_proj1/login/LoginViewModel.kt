package com.tuequipo.historialclinico.login

import androidx.compose.runtime.mutableStateOf
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.google.firebase.auth.FirebaseAuth
import com.google.firebase.auth.FirebaseUser
import com.google.firebase.firestore.FirebaseFirestore
import kotlinx.coroutines.launch
import kotlinx.coroutines.tasks.await

// Define los posibles estados de la UI para comunicar el resultado a la pantalla
sealed class LoginUiState {
    object Idle : LoginUiState() // Estado inicial, no ha pasado nada
    object Loading : LoginUiState() // El proceso de login está en curso
    data class Success(val user: FirebaseUser) : LoginUiState() // El login fue exitoso
    data class Error(val message: String) : LoginUiState() // Ocurrió un error
}

class LoginViewModel : ViewModel() {

    // Instancia de Firebase Auth para manejar la autenticación
    private val auth: FirebaseAuth = FirebaseAuth.getInstance()

    // Campos de texto que la UI puede leer y modificar. Usamos mutableStateOf para que Compose reaccione a los cambios.
    val email = mutableStateOf("")
    val password = mutableStateOf("")

    // El estado actual de la UI, que la pantalla observará
    val loginState = mutableStateOf<LoginUiState>(LoginUiState.Idle)

    /**
     * Inicia el proceso de autenticación del usuario con email y contraseña.
     */
    fun loginUser() {
        // Validaciones básicas de los campos de entrada
        if (email.value.isBlank() || password.value.isBlank()) {
            loginState.value = LoginUiState.Error("Email y contraseña no pueden estar vacíos.")
            return
        }

        // Cambiamos el estado a "Cargando" para que la UI muestre un indicador de progreso
        loginState.value = LoginUiState.Loading

        // Usamos viewModelScope para lanzar una coroutine. Si el ViewModel se destruye, la coroutine se cancela automáticamente.
        viewModelScope.launch {
            try {
                // Llamamos a la función de Firebase para iniciar sesión. Usamos .await() para esperar el resultado de forma asíncrona.
                val authResult = auth.signInWithEmailAndPassword(email.value.trim(), password.value.trim()).await()

                // Si llegamos aquí, la autenticación fue exitosa.
                // Es importante verificar que el usuario no sea nulo.
                authResult.user?.let {
                    loginState.value = LoginUiState.Success(it)
                } ?: run {
                    loginState.value = LoginUiState.Error("No se pudo obtener la información del usuario.")
                }

            } catch (e: Exception) {
                // Si ocurre cualquier excepción durante el proceso (ej. contraseña incorrecta, sin internet), la capturamos.
                val errorMessage = e.message ?: "Ocurrió un error desconocido."
                loginState.value = LoginUiState.Error(errorMessage)
            }
        }
    }
}