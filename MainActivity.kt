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
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            PantallaEV()
        }
    }
}

@Composable
fun PantallaEV() {
    val ev = remember { EvAssistant() }
    var mensaje by remember { mutableStateOf("") }
    var respuesta by remember { mutableStateOf("Hola, soy EV. ¿En qué te ayudo hoy?") }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(Color(0xFF020A1A))
            .padding(20.dp),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        // LOGO EV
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

        // RESPUESTA DE EV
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

        // BOTONES RÁPIDOS
        Row(horizontalArrangement = Arrangement.spacedBy(10.dp)) {
            Button(onClick = { respuesta = ev.responder("organiza mis archivos") }) {
                Text("Organizar")
            }
            Button(onClick = { respuesta = ev.responder("recuérdame estudiar") }) {
                Text("Recordatorio")
            }
            Button(onClick = { respuesta = ev.responder("manda mensaje") }) {
                Text("Mensaje")
            }
        }

        Spacer(modifier = Modifier.weight(1f))

        // INPUT
        OutlinedTextField(
            value = mensaje,
            onValueChange = { mensaje = it },
            label = { Text("Habla con EV...", color = Color.Gray) },
            modifier = Modifier.fillMaxWidth()
        )

        Spacer(modifier = Modifier.height(10.dp))

        Button(
            onClick = {
                respuesta = ev.responder(mensaje)
                mensaje = ""
            },
            modifier = Modifier.fillMaxWidth(),
            colors = ButtonDefaults.buttonColors(containerColor = Color(0xFF00E5FF))
        ) {
            Text("ENVIAR A EV", color = Color.Black, fontWeight = FontWeight.Bold)
        }
    }
}