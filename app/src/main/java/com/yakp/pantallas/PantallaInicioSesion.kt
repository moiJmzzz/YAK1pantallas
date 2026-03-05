package com.yakp.pantallas

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.PasswordVisualTransformation
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.yakp.ui.theme.*

@Composable
fun PantallaInicioSesion(
    alIniciarSesion: () -> Unit = {},
    alIrARegistro: () -> Unit = {}
) {
    var usuario by remember { mutableStateOf("") }
    var contrasena by remember { mutableStateOf("") }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(Blanco)
            .padding(32.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center
    ) {
        // Título de la app
        Text(
            text = "YAKs",
            fontSize = 40.sp,
            fontWeight = FontWeight.Bold,
            color = VerdePrimario
        )

        Spacer(modifier = Modifier.height(8.dp))

        Text(
            text = "Bienvenido",
            fontSize = 18.sp,
            color = GrisMedio
        )

        Spacer(modifier = Modifier.height(40.dp))

        // Campo de usuario
        OutlinedTextField(
            value = usuario,
            onValueChange = { usuario = it },
            label = { Text("Usuario") },
            singleLine = true,
            modifier = Modifier.fillMaxWidth(),
            colors = OutlinedTextFieldDefaults.colors(
                focusedBorderColor = VerdePrimario,
                focusedLabelColor = VerdePrimario,
                cursorColor = VerdePrimario
            )
        )

        Spacer(modifier = Modifier.height(16.dp))

        // Campo de contraseña
        OutlinedTextField(
            value = contrasena,
            onValueChange = { contrasena = it },
            label = { Text("Contraseña") },
            singleLine = true,
            visualTransformation = PasswordVisualTransformation(),
            modifier = Modifier.fillMaxWidth(),
            colors = OutlinedTextFieldDefaults.colors(
                focusedBorderColor = VerdePrimario,
                focusedLabelColor = VerdePrimario,
                cursorColor = VerdePrimario
            )
        )

        Spacer(modifier = Modifier.height(32.dp))

        // Botón Iniciar Sesión
        Button(
            onClick = alIniciarSesion,
            modifier = Modifier
                .fillMaxWidth()
                .height(50.dp),
            colors = ButtonDefaults.buttonColors(
                containerColor = VerdePrimario
            ),
            shape = RoundedCornerShape(12.dp)
        ) {
            Text(
                text = "Iniciar Sesión",
                fontSize = 16.sp,
                fontWeight = FontWeight.Bold
            )
        }

        Spacer(modifier = Modifier.height(24.dp))

        // Texto para ir a registro
        Row {
            Text(
                text = "¿No tienes cuenta? ",
                fontSize = 14.sp,
                color = TextoOscuro
            )
            Text(
                text = "Regístrate ahora",
                fontSize = 14.sp,
                fontWeight = FontWeight.Bold,
                color = VerdePrimario,
                modifier = Modifier.clickable { alIrARegistro() }
            )
        }
    }
}

@Preview(showBackground = true, showSystemUi = true)
@Composable
fun VistaPreviewInicioSesion() {
    YakPTheme {
        PantallaInicioSesion()
    }
}
