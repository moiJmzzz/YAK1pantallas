package com.yakp.pantallas

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ArrowBack
import androidx.compose.material.icons.filled.Person
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.yakp.ui.theme.*

@Composable
fun PantallaPerfil(
    alRegresar: () -> Unit = {}
) {
    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(Blanco)
    ) {
        // Barra superior con botón de regresar
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(16.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            IconButton(onClick = alRegresar) {
                Icon(
                    imageVector = Icons.Filled.ArrowBack,
                    contentDescription = "Regresar",
                    tint = VerdePrimario
                )
            }
            Text(
                text = "Mi Perfil",
                fontSize = 22.sp,
                fontWeight = FontWeight.Bold,
                color = VerdePrimario
            )
        }

        Spacer(modifier = Modifier.height(32.dp))

        // Icono de perfil grande
        Column(
            modifier = Modifier.fillMaxWidth(),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Box(
                modifier = Modifier
                    .size(100.dp)
                    .background(VerdeSuave, CircleShape),
                contentAlignment = Alignment.Center
            ) {
                Icon(
                    imageVector = Icons.Filled.Person,
                    contentDescription = "Foto de perfil",
                    tint = VerdeOscuro,
                    modifier = Modifier.size(60.dp)
                )
            }

            Spacer(modifier = Modifier.height(16.dp))

            Text(
                text = "Moi_jmz",
                fontSize = 22.sp,
                fontWeight = FontWeight.Bold,
                color = TextoOscuro
            )

            Spacer(modifier = Modifier.height(4.dp))

            Text(
                text = "moi@gmail.com",
                fontSize = 14.sp,
                color = GrisMedio
            )
        }

        Spacer(modifier = Modifier.height(40.dp))

        // Información del perfil (placeholder)
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 24.dp),
            verticalArrangement = Arrangement.spacedBy(16.dp)
        ) {
            // Tarjeta de info
            Card(
                modifier = Modifier.fillMaxWidth(),
                colors = CardDefaults.cardColors(containerColor = GrisClaro),
                shape = RoundedCornerShape(12.dp)
            ) {
                Column(modifier = Modifier.padding(16.dp)) {
                    Text(
                        text = "Usuario",
                        fontSize = 12.sp,
                        color = GrisMedio
                    )
                    Text(
                        text = "Moi_jmz",
                        fontSize = 16.sp,
                        fontWeight = FontWeight.Medium,
                        color = TextoOscuro
                    )
                }
            }

            Card(
                modifier = Modifier.fillMaxWidth(),
                colors = CardDefaults.cardColors(containerColor = GrisClaro),
                shape = RoundedCornerShape(12.dp)
            ) {
                Column(modifier = Modifier.padding(16.dp)) {
                    Text(
                        text = "Correo electrónico",
                        fontSize = 12.sp,
                        color = GrisMedio
                    )
                    Text(
                        text = "moi@gmail.com",
                        fontSize = 16.sp,
                        fontWeight = FontWeight.Medium,
                        color = TextoOscuro
                    )
                }
            }

            Card(
                modifier = Modifier.fillMaxWidth(),
                colors = CardDefaults.cardColors(containerColor = GrisClaro),
                shape = RoundedCornerShape(12.dp)
            ) {
                Column(modifier = Modifier.padding(16.dp)) {
                    Text(
                        text = "Progreso",
                        fontSize = 12.sp,
                        color = GrisMedio
                    )
                    Text(
                        text = "Nivel 1 en curso",
                        fontSize = 16.sp,
                        fontWeight = FontWeight.Medium,
                        color = TextoOscuro
                    )
                }
            }
        }
    }
}

@Preview(showBackground = true, showSystemUi = true)
@Composable
fun VistaPreviewPerfil() {
    YakPTheme {
        PantallaPerfil()
    }
}
