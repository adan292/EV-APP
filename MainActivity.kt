package com.tuusuario.evapp

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

class MainActivity : ComponentActivity() {

    private lateinit var voiceManager: VoiceManager

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        // Iniciar voz de EV
        voiceManager = VoiceManager(this)

        setContent {
            PantallaEV(voiceManager)
        }
    }

    override fun onDestroy() {
        super.onDestroy()
        // No olvidar liberar la voz
        // voiceManager.liberar() // si agregas esa función
    }
}

@Composable
fun PantallaEV(voice: VoiceManager) {
    val ev = remember { EvAssistant() }
    val organizador = remember { FileOrganizer() }
    var mensaje by remember { mutableStateOf("") }
    var respuesta by remember { mutableStateOf("Hola, soy EV. Sistemas en línea.") }

    // EV saluda con voz al abrir la app
    LaunchedEffect(Unit) {
        voice.saludar()
    }

    fun responderConVoz(textoUsuario: String) {
        val nuevaRespuesta = when {
            textoUsuario.contains("organiza", ignoreCase = true) -> {
                organizador.organizar()
            }
            else -> ev.responder(textoUsuario)
        }
        respuesta = nuevaRespuesta
        voice.hablar(nuevaRespuesta)
    }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(Color(0xFF020A1A))
            .padding(20.dp),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Text(
            text = "E V",
            color = Color(0xFF00E5FF),
            fontSize = 48.sp,
            fontWeight = FontWeight.Bold
        )
        Text(
            text = "ASISTENTE INTELIGENTE • ONLINE",
            color = Color(0xFF00FF9D),
            fontSize = 12.sp
        )

        Spacer(modifier = Modifier.height(24.dp))

        Card(
            shape = RoundedCornerShape(16.dp),
            colors = CardDefaults.cardColors(containerColor = Color(0xFF0A1E3C)),
            modifier = Modifier.fillMaxWidth()
        ) {
            Text(
                text = respuesta,
                color = Color.White,
                fontSize = 16.sp,
                modifier = Modifier.padding(16.dp)
            )
        }

        Spacer(modifier = Modifier.height(20.dp))

        Row(horizontalArrangement = Arrangement.spacedBy(10.dp)) {
            Button(onClick = { responderConVoz("organiza mis archivos") }) {
                Text("Organizar")
            }
            Button(onClick = { responderConVoz("recuérdame estudiar") }) {
                Text("Recordatorio")
            }
            Button(onClick = { voice.hablar("Hola, soy EV. ¿En qué te ayudo?") }) {
                Text("Hablar")
            }
        }

        Spacer(modifier = Modifier.weight(1f))

        OutlinedTextField(
            value = mensaje,
            onValueChange = { mensaje = it },
            label = { Text("Habla con EV...", color = Color.Gray) },
            modifier = Modifier.fillMaxWidth()
        )

        Spacer(modifier = Modifier.height(10.dp))

        Button(
            onClick = {
                if (mensaje.isNotBlank()) {
                    responderConVoz(mensaje)
                    mensaje = ""
                }
            },
            modifier = Modifier.fillMaxWidth(),
            colors = ButtonDefaults.buttonColors(containerColor = Color(0xFF00E5FF))
        ) {
            Text("ENVIAR A EV", color = Color.Black, fontWeight = FontWeight.Bold)
        }

        Spacer(modifier = Modifier.height(10.dp))

        // Botón extra para probar la voz
        TextButton(onClick = { voice.saludar() }) {
            Text("Probar voz de EV", color = Color(0xFF00E5FF))
        }
    }
}