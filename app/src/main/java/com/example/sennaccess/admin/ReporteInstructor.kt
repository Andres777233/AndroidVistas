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
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.sennaccess.ui.theme.FondoOscuro
import com.example.sennaccess.ui.theme.GlassBackground
import com.example.sennaccess.ui.theme.ThemeText
import com.example.sennaccess.ui.theme.SenaGreen

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun ReporteInstructor(
    onNavigate: (AdminScreen) -> Unit,
    onCerrarSesion: () -> Unit
) {
    var usuario by remember { mutableStateOf("") }
    var fecha by remember { mutableStateOf("") }
    var hora by remember { mutableStateOf("") }
    var asunto by remember { mutableStateOf("") }
    var descripcion by remember { mutableStateOf("") }

    Scaffold(
        containerColor = FondoOscuro,
        topBar = {
            TopAppBar(
                title = { Text("Generar Reporte", color = Color.White) },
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
                    Text("Reporte Al Instructor", color = Color.White, fontSize = 20.sp, fontWeight = FontWeight.Bold)
                    Spacer(modifier = Modifier.height(24.dp))
                    OutlinedTextField(value = usuario, onValueChange = { usuario = it }, label = { Text("Usuario") }, modifier = Modifier.fillMaxWidth(), colors = campoRepInsColors())
                    Spacer(modifier = Modifier.height(12.dp))
                    Row(horizontalArrangement = Arrangement.spacedBy(12.dp)) {
                        OutlinedTextField(value = fecha, onValueChange = { fecha = it }, label = { Text("Fecha") }, modifier = Modifier.weight(1f), colors = campoRepInsColors())
                        OutlinedTextField(value = hora, onValueChange = { hora = it }, label = { Text("Hora") }, modifier = Modifier.weight(1f), colors = campoRepInsColors())
                    }
                    Spacer(modifier = Modifier.height(12.dp))
                    OutlinedTextField(value = asunto, onValueChange = { asunto = it }, label = { Text("Asunto") }, modifier = Modifier.fillMaxWidth(), colors = campoRepInsColors())
                    Spacer(modifier = Modifier.height(12.dp))
                    OutlinedTextField(value = descripcion, onValueChange = { descripcion = it }, label = { Text("Descripcion") }, modifier = Modifier.fillMaxWidth().height(120.dp), colors = campoRepInsColors())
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
private fun campoRepInsColors() = OutlinedTextFieldDefaults.colors(
    focusedBorderColor = SenaGreen, unfocusedBorderColor = ThemeText,
    focusedLabelColor = SenaGreen, unfocusedLabelColor = ThemeText,
    cursorColor = SenaGreen, focusedTextColor = Color.White, unfocusedTextColor = Color.White
)
