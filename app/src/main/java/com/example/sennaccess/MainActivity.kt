package com.example.sennaccess

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color

import com.example.sennaccess.ui.theme.LandingScreen
import com.example.sennaccess.ui.theme.LoginScreen
import com.example.sennaccess.ui.theme.RegisterScreen
import com.example.sennaccess.ui.theme.PasswordRecoveryScreen
import com.example.sennaccess.ui.theme.FingerprintScreen
import com.example.sennaccess.ui.theme.SennaccessTheme

import com.example.sennaccess.admin.*

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            SennaccessTheme {
                var currentScreen by remember { mutableStateOf("landing") }
                var adminScreen by remember { mutableStateOf(AdminScreen.PANEL) }
                var usuarioId by remember { mutableIntStateOf(0) }
                var tituloMensaje by remember { mutableStateOf("") }
                var descripcionMensaje by remember { mutableStateOf("") }
                var tipoMensaje by remember { mutableStateOf("success") }

                Box(modifier = Modifier.fillMaxSize().background(Color.Black)) {
                    when (currentScreen) {
                        "landing" -> LandingScreen(
                            onNavigateToLogin = { currentScreen = "login" },
                            onNavigateToRegister = { currentScreen = "register" }
                        )
                        "login" -> LoginScreen(
                            onNavigateToRegister = { currentScreen = "register" },
                            onNavigateToRecovery = { currentScreen = "recovery" },
                            onNavigateToFingerprint = { currentScreen = "fingerprint" },
                            onLoginSuccess = {
                                adminScreen = AdminScreen.PANEL
                                currentScreen = "admin"
                            }
                        )
                        "register" -> RegisterScreen(
                            onBackToLogin = { currentScreen = "login" }
                        )
                        "recovery" -> PasswordRecoveryScreen(
                            onBackToLogin = { currentScreen = "landing" }
                        )
                        "fingerprint" -> FingerprintScreen(
                            onBackToLogin = { currentScreen = "login" },
                            onNavigateToLoading = { currentScreen = "landing" }
                        )
                        "admin" -> {
                            when (adminScreen) {
                                AdminScreen.PANEL -> PanelPrincipal(
                                    onNavigate = { screen -> adminScreen = screen },
                                    onCerrarSesion = { currentScreen = "landing" }
                                )
                                AdminScreen.USUARIOS -> Usuarios(
                                    onNavigate = { screen -> adminScreen = screen },
                                    onCerrarSesion = { currentScreen = "landing" },
                                    onEditarUsuario = { id ->
                                        usuarioId = id
                                        adminScreen = AdminScreen.ACTUALIZAR_USUARIO
                                    }
                                )
                                AdminScreen.CREAR_USUARIO -> CrearUsuario(
                                    onNavigate = { screen -> adminScreen = screen },
                                    onCerrarSesion = { currentScreen = "landing" }
                                )
                                AdminScreen.ACTUALIZAR_USUARIO -> ActualizarUsuario(
                                    usuarioId = usuarioId,
                                    onNavigate = { screen -> adminScreen = screen },
                                    onCerrarSesion = { currentScreen = "landing" }
                                )
                                AdminScreen.ACCESO_APRENDICES -> AccesoAprendices(
                                    onNavigate = { screen -> adminScreen = screen },
                                    onCerrarSesion = { currentScreen = "landing" }
                                )
                                AdminScreen.ACCESO_INSTRUCTORES -> AccesoInstructores(
                                    onNavigate = { screen -> adminScreen = screen },
                                    onCerrarSesion = { currentScreen = "landing" }
                                )
                                AdminScreen.REPORTE_NOVEDADES -> ReporteNovedades(
                                    onNavigate = { screen -> adminScreen = screen },
                                    onCerrarSesion = { currentScreen = "landing" }
                                )
                                AdminScreen.REPORTE_INSTRUCTOR -> ReporteInstructor(
                                    onNavigate = { screen -> adminScreen = screen },
                                    onCerrarSesion = { currentScreen = "landing" }
                                )
                                AdminScreen.PERFIL -> Perfil(
                                    onNavigate = { screen -> adminScreen = screen },
                                    onCerrarSesion = { currentScreen = "landing" }
                                )
                                AdminScreen.MENSAJE -> Mensaje(
                                    titulo = tituloMensaje,
                                    descripcion = descripcionMensaje,
                                    tipo = tipoMensaje,
                                    onVolver = { adminScreen = AdminScreen.PANEL }
                                )
                            }
                        }
                    }
                }
            }
        }
    }
}
