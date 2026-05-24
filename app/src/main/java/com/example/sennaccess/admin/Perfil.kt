package com.example.sennaccess.admin

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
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
fun Perfil(
    onNavigate: (AdminScreen) -> Unit,
    onCerrarSesion: () -> Unit
) {
    var nombre by remember { mutableStateOf("Juan Perez") }
    var email by remember { mutableStateOf("juan.perez@sena.edu.co") }
    var passActual by remember { mutableStateOf("") }
    var passNueva by remember { mutableStateOf("") }
    var passConfirm by remember { mutableStateOf("") }

    Scaffold(
        containerColor = FondoOscuro,
        topBar = {
            TopAppBar(
                title = { Text("Mi Perfil", color = Color.White) },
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
            modifier = Modifier.fillMaxSize().padding(padding).verticalScroll(rememberScrollState()).padding(16.dp),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Box(
                modifier = Modifier
                    .size(100.dp)
                    .shadow(15.dp, CircleShape, spotColor = SenaGreen, ambientColor = SenaGreen.copy(alpha = 0.3f))
                    .clip(CircleShape)
                    .background(SenaGreen.copy(alpha = 0.2f)),
                contentAlignment = Alignment.Center
            ) { Icon(Icons.Default.Person, contentDescription = null, tint = SenaGreen, modifier = Modifier.size(70.dp)) }
            Spacer(modifier = Modifier.height(8.dp))
            Text(nombre, color = Color.White, fontSize = 20.sp, fontWeight = FontWeight.Bold)
            Text("Administrador", color = SenaGreen, fontSize = 14.sp)
            Spacer(modifier = Modifier.height(24.dp))
            SeccionPerfil("Informacion Personal") {
                OutlinedTextField(value = nombre, onValueChange = { nombre = it }, label = { Text("Nombre") }, modifier = Modifier.fillMaxWidth(), colors = perfilColors())
                Spacer(modifier = Modifier.height(12.dp))
                OutlinedTextField(value = email, onValueChange = { email = it }, label = { Text("Correo") }, modifier = Modifier.fillMaxWidth(), colors = perfilColors())
                Spacer(modifier = Modifier.height(12.dp))
                Button(
                    onClick = { },
                    modifier = Modifier.fillMaxWidth().height(45.dp),
                    shape = RoundedCornerShape(10.dp),
                    colors = ButtonDefaults.buttonColors(containerColor = SenaGreen, contentColor = Color.Black)
                ) { Text("Guardar", fontWeight = FontWeight.Bold) }
            }
            Spacer(modifier = Modifier.height(16.dp))
            SeccionPerfil("Actualizar Contrasena") {
                OutlinedTextField(value = passActual, onValueChange = { passActual = it }, label = { Text("Contrasena actual") }, modifier = Modifier.fillMaxWidth(), colors = perfilColors())
                Spacer(modifier = Modifier.height(12.dp))
                OutlinedTextField(value = passNueva, onValueChange = { passNueva = it }, label = { Text("Nueva contrasena") }, modifier = Modifier.fillMaxWidth(), colors = perfilColors())
                Spacer(modifier = Modifier.height(12.dp))
                OutlinedTextField(value = passConfirm, onValueChange = { passConfirm = it }, label = { Text("Confirmar contrasena") }, modifier = Modifier.fillMaxWidth(), colors = perfilColors())
                Spacer(modifier = Modifier.height(12.dp))
                Button(
                    onClick = { },
                    modifier = Modifier.fillMaxWidth().height(45.dp),
                    shape = RoundedCornerShape(10.dp),
                    colors = ButtonDefaults.buttonColors(containerColor = SenaGreen, contentColor = Color.Black)
                ) { Text("Guardar", fontWeight = FontWeight.Bold) }
            }
            Spacer(modifier = Modifier.height(16.dp))
            SeccionPerfil("Eliminar Cuenta") {
                Text("Una vez eliminada tu cuenta, todos tus datos se perderan permanentemente.", color = ThemeText, fontSize = 13.sp)
                Spacer(modifier = Modifier.height(12.dp))
                OutlinedButton(
                    onClick = { },
                    modifier = Modifier.fillMaxWidth().height(45.dp),
                    shape = RoundedCornerShape(10.dp),
                    border = BorderStroke(1.dp, Color.Red),
                    colors = ButtonDefaults.outlinedButtonColors(contentColor = Color.Red)
                ) { Text("Eliminar Cuenta", fontWeight = FontWeight.Bold) }
            }
            Spacer(modifier = Modifier.height(24.dp))
        }
    }
}

@Composable
private fun SeccionPerfil(titulo: String, content: @Composable ColumnScope.() -> Unit) {
    Card(
        shape = RoundedCornerShape(16.dp),
        modifier = Modifier.shadow(12.dp, RoundedCornerShape(16.dp), spotColor = SenaGreen, ambientColor = SenaGreen.copy(alpha = 0.2f)),
        colors = CardDefaults.cardColors(containerColor = GlassBackground),
        border = BorderStroke(2.dp, SenaGreen.copy(alpha = 0.3f))
    ) {
        Column(modifier = Modifier.padding(16.dp)) {
            Text(titulo, color = Color.White, fontWeight = FontWeight.Bold, fontSize = 16.sp)
            Spacer(modifier = Modifier.height(12.dp))
            content()
        }
    }
}

@Composable
private fun perfilColors() = OutlinedTextFieldDefaults.colors(
    focusedBorderColor = SenaGreen, unfocusedBorderColor = ThemeText,
    focusedLabelColor = SenaGreen, unfocusedLabelColor = ThemeText,
    cursorColor = SenaGreen, focusedTextColor = Color.White, unfocusedTextColor = Color.White
)
