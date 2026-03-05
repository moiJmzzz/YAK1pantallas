package com.yakp.navegacion

import androidx.compose.runtime.Composable
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.yakp.pantallas.*

// Rutas de navegación
sealed class Pantalla(val ruta: String) {
    object InicioSesion : Pantalla("inicio_sesion")
    object Registro : Pantalla("registro")
    object Principal : Pantalla("principal")
    object Perfil : Pantalla("perfil")
    object Chol : Pantalla("chol")
    object Maya : Pantalla("maya")
    object LSM : Pantalla("lsm")
}

@Composable
fun NavegacionApp() {
    val controladorNav = rememberNavController()

    NavHost(
        navController = controladorNav,
        startDestination = Pantalla.InicioSesion.ruta
    ) {
        // Pantalla de inicio de sesión
        composable(Pantalla.InicioSesion.ruta) {
            PantallaInicioSesion(
                alIniciarSesion = {
                    controladorNav.navigate(Pantalla.Principal.ruta) {
                        popUpTo(Pantalla.InicioSesion.ruta) { inclusive = true }
                    }
                },
                alIrARegistro = {
                    controladorNav.navigate(Pantalla.Registro.ruta)
                }
            )
        }

        // Pantalla de registro
        composable(Pantalla.Registro.ruta) {
            PantallaRegistro(
                alRegistrarse = {
                    controladorNav.navigate(Pantalla.InicioSesion.ruta) {
                        popUpTo(Pantalla.Registro.ruta) { inclusive = true }
                    }
                }
            )
        }

        // Pantalla Principal
        composable(Pantalla.Principal.ruta) {
            PantallaPrincipal(
                alIrAPerfil = {
                    controladorNav.navigate(Pantalla.Perfil.ruta)
                },
                alIrAChol = {
                    controladorNav.navigate(Pantalla.Chol.ruta)
                },
                alIrAMaya = {
                    controladorNav.navigate(Pantalla.Maya.ruta)
                },
                alIrALSM = {
                    controladorNav.navigate(Pantalla.LSM.ruta)
                }
            )
        }

        // Pantalla de perfil
        composable(Pantalla.Perfil.ruta) {
            PantallaPerfil(
                alRegresar = {
                    controladorNav.popBackStack()
                }
            )
        }

        // Pantalla chol
        composable(Pantalla.Chol.ruta) {
            PantallaNiveles(
                titulo = "Chol",
                alRegresar = {
                    controladorNav.popBackStack()
                }
            )
        }

        // Pantalla maya
        composable(Pantalla.Maya.ruta) {
            PantallaNiveles(
                titulo = "Maya",
                alRegresar = {
                    controladorNav.popBackStack()
                }
            )
        }

        composable(Pantalla.LSM.ruta) {
            PantallaNiveles(
                titulo = "LSM",
                alRegresar = {
                    controladorNav.popBackStack()
                }
            )
        }
    }
}
