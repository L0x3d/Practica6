package mx.ipn.upiicsa.programacionmovil.practica6

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.ui.Modifier
import mx.ipn.upiicsa.programacionmovil.practica6.screens.CatalogoScreen
import mx.ipn.upiicsa.programacionmovil.practica6.ui.theme.Practica6Theme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            // Aquí se aplica el estilo visual de tu proyecto
            Practica6Theme {
                // Surface es el contenedor principal (el fondo de la pantalla)
                Surface(
                    modifier = Modifier.fillMaxSize(),
                    color = MaterialTheme.colorScheme.background
                ) {
                    // ¡Aquí llamamos a tu pantalla!
                    CatalogoScreen()
                }
            }
        }
    }
}