package com.yakp.pantallas

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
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
fun PantallaPrincipal(
    alIrAPerfil: () -> Unit = {},
    alIrAChol: () -> Unit = {},
    alIrAMaya: () -> Unit = {},
    alIrALSM: () -> Unit = {}
) {
    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(Blanco)
    ) {
        // Barra superior con icono de perfil
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(16.dp),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically
        ) {
            Text(
                text = "YAK",
                fontSize = 24.sp,
                fontWeight = FontWeight.Bold,
                color = VerdePrimario
            )

            // Icono de perfil
            IconButton(
                onClick = alIrAPerfil,
                modifier = Modifier
                    .size(48.dp)
                    .background(VerdeSuave, CircleShape)
            ) {
                Icon(
                    imageVector = Icons.Filled.Person,
                    contentDescription = "Perfil",
                    tint = VerdeOscuro,
                    modifier = Modifier.size(28.dp)
                )
            }
        }

        Spacer(modifier = Modifier.height(16.dp))

        // Mensaje de bienvenida
        Text(
            text = "Qué quieres aprender hoy?",
            fontSize = 20.sp,
            fontWeight = FontWeight.Medium,
            color = TextoOscuro,
            modifier = Modifier.padding(horizontal = 16.dp)
        )

        Spacer(modifier = Modifier.weight(1f))

        // Botones de idiomas
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .padding(16.dp),
            verticalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            // Botón Chol
            Button(
                onClick = alIrAChol,
                modifier = Modifier
                    .fillMaxWidth()
                    .height(60.dp),
                colors = ButtonDefaults.buttonColors(
                    containerColor = VerdePrimario
                ),
                shape = RoundedCornerShape(12.dp)
            ) {
                Text(
                    text = "Chol",
                    fontSize = 20.sp,
                    fontWeight = FontWeight.Bold
                )
            }

            // Botón Maya
            Button(
                onClick = alIrAMaya,
                modifier = Modifier
                    .fillMaxWidth()
                    .height(60.dp),
                colors = ButtonDefaults.buttonColors(
                    containerColor = VerdeClaro
                ),
                shape = RoundedCornerShape(12.dp)
            ) {
                Text(
                    text = "Maya",
                    fontSize = 20.sp,
                    fontWeight = FontWeight.Bold
                )
            }

            // Botón LSM
            Button(
                onClick = alIrALSM,
                modifier = Modifier
                    .fillMaxWidth()
                    .height(60.dp),
                colors = ButtonDefaults.buttonColors(
                    containerColor = VerdeOscuro
                ),
                shape = RoundedCornerShape(12.dp)
            ) {
                Text(
                    text = "LSM",
                    fontSize = 20.sp,
                    fontWeight = FontWeight.Bold
                )
            }
        }

        Spacer(modifier = Modifier.height(24.dp))
    }
}

@Preview(showBackground = true, showSystemUi = true)
@Composable
fun VistaPreviewPrincipal() {
    YakPTheme {
        PantallaPrincipal()
    }
}
