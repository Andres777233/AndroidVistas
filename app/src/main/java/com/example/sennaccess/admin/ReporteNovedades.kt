package com.example.sennaccess.admin

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ArrowBack
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.shadow
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.sennaccess.ui.theme.FondoOscuro
import com.example.sennaccess.ui.theme.GlassBackground
import com.example.sennaccess.ui.theme.ThemeText
import com.example.sennaccess.ui.theme.SenaGreen

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun ReporteNovedades(
    onNavigate: (AdminScreen) -> Unit,
    onCerrarSesion: () -> Unit
) {
    var elemento by remember { mutableStateOf("") }
    var fecha by remember { mutableStateOf("") }
    var hora by remember { mutableStateOf("") }
    var accesorio by remember { mutableStateOf("") }
    var propietario by remember { mutableStateOf("") }
    var admin by remember { mutableStateOf("") }

    Scaffold(
        containerColor = FondoOscuro,
        topBar = {
            TopAppBar(
                title = { Text("Comprobante De Ingreso", color = Color.White) },
                navigationIcon = {
                    IconButton(onClick = { onNavigate(AdminScreen.PANEL) }) {
                        Icon(Icons.Default.ArrowBack, contentDescription = "Volver", tint = Color.White)
                    }
                },
                colors = TopAppBarDefaults.topAppBarColors(containerColor = Color.Transparent)
            )
        }
    ) { padding ->
        Column(
            modifier = Modifier.fillMaxSize().padding(padding).verticalScroll(rememberScrollState()).padding(16.dp)
        ) {
            Card(
                modifier = Modifier
                    .fillMaxWidth()
                    .shadow(15.dp, RoundedCornerShape(20.dp), spotColor = SenaGreen, ambientColor = SenaGreen.copy(alpha = 0.3f)),
                shape = RoundedCornerShape(20.dp),
                colors = CardDefaults.cardColors(containerColor = GlassBackground),
                border = BorderStroke(2.dp, SenaGreen.copy(alpha = 0.4f))
            ) {
                Column(modifier = Modifier.padding(24.dp)) {
                    CampoReporte("Elemento", elemento, { elemento = it })
                    Spacer(modifier = Modifier.height(12.dp))
                    Row(horizontalArrangement = Arrangement.spacedBy(12.dp)) {
                        OutlinedTextField(value = fecha, onValueChange = { fecha = it }, label = { Text("Fecha") }, modifier = Modifier.weight(1f), colors = campoRepColors())
                        OutlinedTextField(value = hora, onValueChange = { hora = it }, label = { Text("Hora") }, modifier = Modifier.weight(1f), colors = campoRepColors())
                    }
                    Spacer(modifier = Modifier.height(12.dp))
                    CampoReporte("Accesorio Adicional", accesorio, { accesorio = it })
                    Spacer(modifier = Modifier.height(12.dp))
                    CampoReporte("Propietario", propietario, { propietario = it })
                    Spacer(modifier = Modifier.height(12.dp))
                    CampoReporte("Administrador que Registra", admin, { admin = it })
                    Spacer(modifier = Modifier.height(24.dp))
                    Card(
                        modifier = Modifier.fillMaxWidth(),
                        shape = RoundedCornerShape(12.dp),
                        colors = CardDefaults.cardColors(containerColor = Color(0x33FF0000))
                    ) {
                        Text(
                            "AVISO - El Centro De Servicio Y Comercio no se hace responsable por objetos de valor no reportados en este comprobante.",
                            color = Color(0xFFFF6B6B), fontSize = 12.sp, textAlign = TextAlign.Center,
                            modifier = Modifier.padding(12.dp)
                        )
                    }
                    Spacer(modifier = Modifier.height(24.dp))
                    Button(
                        onClick = { },
                        modifier = Modifier.fillMaxWidth().height(50.dp),
                        shape = RoundedCornerShape(12.dp),
                        colors = ButtonDefaults.buttonColors(containerColor = SenaGreen, contentColor = Color.Black)
                    ) { Text("Enviar", fontWeight = FontWeight.Bold, fontSize = 16.sp) }
                }
            }
        }
    }
}

@Composable
private fun CampoReporte(label: String, value: String, onChange: (String) -> Unit) {
    OutlinedTextField(
        value = value, onValueChange = onChange,
        label = { Text(label) },
        modifier = Modifier.fillMaxWidth(),
        colors = campoRepColors()
    )
}

@Composable
private fun campoRepColors() = OutlinedTextFieldDefaults.colors(
    focusedBorderColor = SenaGreen, unfocusedBorderColor = ThemeText,
    focusedLabelColor = SenaGreen, unfocusedLabelColor = ThemeText,
    cursorColor = SenaGreen, focusedTextColor = Color.White, unfocusedTextColor = Color.White
)
