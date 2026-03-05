package com.yakp.pantallas

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ArrowBack
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.yakp.ui.theme.*

// Aqui use un composable reutilizable, llame el mismo composable 3
// veces con nombres distindos
@Composable
fun PantallaNiveles(
    titulo: String = "Idioma",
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
        )
        {
            IconButton(onClick = alRegresar) {
                Icon(
                    imageVector = Icons.Filled.ArrowBack,
                    contentDescription = "Regresar",
                    tint = VerdePrimario
                )
            }
            Text(
                text = titulo,
                fontSize = 22.sp,
                fontWeight = FontWeight.Bold,
                color = VerdePrimario
            )
        }

        Spacer(modifier = Modifier.height(16.dp))


        Text(
            text = "Selecciona un nivel para comenzar",
            fontSize = 16.sp,
            color = GrisMedio,
            modifier = Modifier.padding(horizontal = 24.dp)
        )

        Spacer(modifier = Modifier.weight(1f))

        // Botones de niveles
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .padding(16.dp),
            verticalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            // Nivel 1
            Button(
                onClick = {  },
                modifier = Modifier
                    .fillMaxWidth()
                    .height(60.dp),
                colors = ButtonDefaults.buttonColors(
                    containerColor = VerdePrimario
                ),
                shape = RoundedCornerShape(12.dp)
            ) {
                Text(
                    text = "Nivel 1",
                    fontSize = 30.sp,
                    fontWeight = FontWeight.Bold
                )
            }

            // Nivel 2
            Button(
                onClick = {  },
                modifier = Modifier
                    .fillMaxWidth()
                    .height(60.dp),
                colors = ButtonDefaults.buttonColors(
                    containerColor = VerdeClaro
                ),
                shape = RoundedCornerShape(12.dp)
            ) {
                Text(
                    text = "Nivel 2",
                    fontSize = 30.sp,
                    fontWeight = FontWeight.Bold
                )
            }

            // Nivel 3
            Button(
                onClick = {  },
                modifier = Modifier
                    .fillMaxWidth()
                    .height(60.dp),
                colors = ButtonDefaults.buttonColors(
                    containerColor = VerdeOscuro
                ),
                shape = RoundedCornerShape(12.dp)
            ) {
                Text(
                    text = "Nivel 3",
                    fontSize = 30.sp,
                    fontWeight = FontWeight.Bold
                )
            }
        }

        Spacer(modifier = Modifier.height(24.dp))
    }
}

@Preview(showBackground = true, showSystemUi = true)
@Composable
fun VistaPreviewNivelesChol() {
    YakPTheme {
        PantallaNiveles(titulo = "Chol")
    }
}

@Preview(showBackground = true, showSystemUi = true)
@Composable
fun VistaPreviewNivelesMaya() {
    YakPTheme {
        PantallaNiveles(titulo = "Maya")
    }
}

@Preview(showBackground = true, showSystemUi = true)
@Composable
fun VistaPreviewNivelesLSM() {
    YakPTheme {
        PantallaNiveles(titulo = "LSM")
    }
}
