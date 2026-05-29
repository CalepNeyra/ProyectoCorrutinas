package com.example.concorrutinas

import android.os.Bundle
import android.util.Log
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import kotlinx.coroutines.delay
import kotlinx.coroutines.launch

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            MaterialTheme {
                Surface(modifier = Modifier.fillMaxSize()) {
                    PantallaCorrutinas()
                }
            }
        }
    }
}

@Composable
fun PantallaCorrutinas() {
    val scope = rememberCoroutineScope()

    Column(
        modifier = Modifier.fillMaxSize(),
        verticalArrangement = Arrangement.Center,
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Text(text = "Proyecto: Corrutinas", style = MaterialTheme.typography.titleLarge)
        Spacer(modifier = Modifier.height(30.dp))

        // 1. CON CORRUTINA (MODERNO)
        Button(
            onClick = {
                Log.d("Lavanderia", "--- CON CORRUTINA ---")
                scope.launch {
                    Log.d("Lavanderia", "Programé el temporizador. Lavando...")
                    delay(4000) // ⏱️ Suspende sin congelar la pantalla
                    Log.d("Lavanderia", "¡Reloj vibró! Ropa lista.")
                }
                Log.d("Lavanderia", "EXTRA: Yo atiendo el mostrador libremente.")
            },
            modifier = Modifier.fillMaxWidth(0.8f),
            colors = ButtonDefaults.buttonColors(containerColor = Color(0xFF4CAF50))
        ) {
            Text("1. Con Corrutina (Eficiente)")
        }

        Spacer(modifier = Modifier.height(16.dp))

        // 2. SIN CORRUTINA (USANDO CALLBACKS)
        Button(
            onClick = {
                Log.d("Lavanderia", "--- SIN CORRUTINA (CALLBACK) ---")
                Log.d("Lavanderia", "Meto la ropa y dejo un recado al asistente.")

                iniciarLavadoConCallback {
                    Log.d("Lavanderia", "El asistente avisa: ¡Ropa lista!")
                }

                Log.d("Lavanderia", "EXTRA: Sigo atendiendo mientras leen el recado.")
            },
            modifier = Modifier.fillMaxWidth(0.8f),
            colors = ButtonDefaults.buttonColors(containerColor = Color.DarkGray)
        ) {
            Text("2. Sin Corrutina (Callback)")
        }
    }
}

// Función auxiliar para simular la asincronía antigua (Sin Corrutina)
fun iniciarLavadoConCallback(alTerminar: () -> Unit) {
    Thread {
        Thread.sleep(4000)
        alTerminar()
    }.start()
}