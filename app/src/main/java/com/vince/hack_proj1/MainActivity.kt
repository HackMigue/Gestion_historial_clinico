package com.tuequipo.historialclinico

import android.os.Bundle
import android.widget.Toast
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.viewModels
import com.tuequipo.historialclinico.login.LoginScreen
import com.tuequipo.historialclinico.login.LoginViewModel
import com.tuequipo.historialclinico.ui.theme.HistorialClinicoTheme // Asegúrate que el nombre de tu tema sea correcto

class MainActivity : ComponentActivity() {

    // Obtenemos una instancia del ViewModel que sobrevivirá a cambios de configuración.
    private val loginViewModel: LoginViewModel by viewModels()

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            HistorialClinicoTheme {
                // Llamamos a nuestra pantalla de login.
                // Le pasamos el ViewModel y una función lambda que se ejecutará
                // cuando el login sea exitoso.
                LoginScreen(
                    viewModel = loginViewModel,
                    onLoginSuccess = {
                        // Aquí es donde pondrías la lógica de navegación a la siguiente pantalla (Dashboard).
                        // Por ahora, solo mostraremos un mensaje.
                        Toast.makeText(this, "Navegando a la pantalla principal...", Toast.LENGTH_LONG).show()

                        // Lógica para determinar si es médico o paciente y navegar
                        // a la pantalla correcta iría aquí.
                    }
                )
            }
        }
    }
}