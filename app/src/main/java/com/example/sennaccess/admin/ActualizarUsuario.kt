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
fun ActualizarUsuario(
    usuarioId: Int,
    onNavigate: (AdminScreen) -> Unit,
    onCerrarSesion: () -> Unit
) {
    var correo by remember { mutableStateOf("") }
    var tipoId by remember { mutableStateOf("") }
    var numeroId by remember { mutableStateOf("") }
    var direccion by remember { mutableStateOf("") }
    var telefono by remember { mutableStateOf("") }
    var pin by remember { mutableStateOf("") }

    Scaffold(
        containerColor = FondoOscuro,
        topBar = {
            TopAppBar(
                title = { Text("Actualizar Datos", color = Color.White) },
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
                    Text("Actualizar Datos Del Aprendiz", color = Color.White, fontSize = 20.sp, fontWeight = FontWeight.Bold)
                    Spacer(modifier = Modifier.height(24.dp))
                    Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.spacedBy(12.dp)) {
                        Column(modifier = Modifier.weight(1f)) {
                            OutlinedTextField(value = correo, onValueChange = { correo = it }, label = { Text("Correo Electronico") }, modifier = Modifier.fillMaxWidth(), colors = campoColors())
                            Spacer(modifier = Modifier.height(12.dp))
                            OutlinedTextField(value = tipoId, onValueChange = { tipoId = it }, label = { Text("Tipo De Identificacion") }, modifier = Modifier.fillMaxWidth(), colors = campoColors())
                            Spacer(modifier = Modifier.height(12.dp))
                            OutlinedTextField(value = numeroId, onValueChange = { numeroId = it }, label = { Text("Numero De Identificacion") }, modifier = Modifier.fillMaxWidth(), colors = campoColors())
                        }
                        Column(modifier = Modifier.weight(1f)) {
                            OutlinedTextField(value = direccion, onValueChange = { direccion = it }, label = { Text("Direccion") }, modifier = Modifier.fillMaxWidth(), colors = campoColors())
                            Spacer(modifier = Modifier.height(12.dp))
                            OutlinedTextField(value = telefono, onValueChange = { telefono = it }, label = { Text("Telefono") }, modifier = Modifier.fillMaxWidth(), colors = campoColors())
                            Spacer(modifier = Modifier.height(12.dp))
                            OutlinedTextField(value = pin, onValueChange = { pin = it }, label = { Text("PIN") }, modifier = Modifier.fillMaxWidth(), colors = campoColors())
                        }
                    }
                    Spacer(modifier = Modifier.height(32.dp))
                    Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.spacedBy(12.dp)) {
                        OutlinedButton(
                            onClick = { onNavigate(AdminScreen.PANEL) },
                            modifier = Modifier.weight(1f).height(50.dp),
                            shape = RoundedCornerShape(12.dp),
                            border = BorderStroke(1.dp, ThemeText)
                        ) { Text("CANCELAR", color = ThemeText, fontWeight = FontWeight.Bold) }
                        Button(
                            onClick = { },
                            modifier = Modifier.weight(1f).height(50.dp),
                            shape = RoundedCornerShape(12.dp),
                            colors = ButtonDefaults.buttonColors(containerColor = SenaGreen, contentColor = Color.Black)
                        ) { Text("ACTUALIZAR", fontWeight = FontWeight.Bold) }
                    }
                }
            }
        }
    }
}

@Composable
private fun campoColors() = OutlinedTextFieldDefaults.colors(
    focusedBorderColor = SenaGreen, unfocusedBorderColor = ThemeText,
    focusedLabelColor = SenaGreen, unfocusedLabelColor = ThemeText,
    cursorColor = SenaGreen, focusedTextColor = Color.White, unfocusedTextColor = Color.White
)
