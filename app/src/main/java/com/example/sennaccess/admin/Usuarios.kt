package com.example.sennaccess.admin

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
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

data class UsuarioMock(
    val nombre: String,
    val rol: String,
    val cc: String,
    val ficha: String,
    val programa: String,
    val jornada: String
)

private val instructores = listOf(
    UsuarioMock("Carlos Mendez", "Instructor", "79.123.456", "Ficha 2876541", "Análisis y Desarrollo de Software", "Mañana"),
    UsuarioMock("Laura Gomez", "Instructor", "52.987.654", "Ficha 2876542", "Gestión Empresarial", "Tarde"),
    UsuarioMock("Pedro Ramirez", "Instructor", "33.456.789", "Ficha 2876543", "Diseño Gráfico", "Noche")
)

private val aprendices = listOf(
    UsuarioMock("Juan Perez", "Aprendiz", "1.234.567", "Ficha 2876541", "ADSO", "Mañana"),
    UsuarioMock("Maria Lopez", "Aprendiz", "1.345.678", "Ficha 2876541", "ADSO", "Mañana"),
    UsuarioMock("Ana Torres", "Aprendiz", "1.456.789", "Ficha 2876542", "Gestión Empresarial", "Tarde"),
    UsuarioMock("Luis Castro", "Aprendiz", "1.567.890", "Ficha 2876543", "Diseño Gráfico", "Noche")
)

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun Usuarios(
    onNavigate: (AdminScreen) -> Unit,
    onCerrarSesion: () -> Unit,
    onEditarUsuario: (Int) -> Unit
) {
    var busquedaInstructor by remember { mutableStateOf("") }
    var busquedaAprendiz by remember { mutableStateOf("") }

    Scaffold(
        containerColor = FondoOscuro,
        topBar = {
            TopAppBar(
                title = { Text("Panel de Administrador", color = Color.White) },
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
            Text("[INSTRUCTORES]", color = SenaGreen, fontWeight = FontWeight.Bold, fontSize = 18.sp)
            Spacer(modifier = Modifier.height(8.dp))
            OutlinedTextField(
                value = busquedaInstructor,
                onValueChange = { busquedaInstructor = it },
                placeholder = { Text("Buscar instructor por nombre...", color = ThemeText) },
                modifier = Modifier.fillMaxWidth(),
                leadingIcon = { Icon(Icons.Default.Search, contentDescription = null, tint = ThemeText) },
                colors = OutlinedTextFieldDefaults.colors(
                    focusedBorderColor = SenaGreen, unfocusedBorderColor = ThemeText,
                    cursorColor = SenaGreen, focusedTextColor = Color.White, unfocusedTextColor = Color.White
                )
            )
            Spacer(modifier = Modifier.height(12.dp))
            LazyRow(horizontalArrangement = Arrangement.spacedBy(12.dp)) {
                items(instructores) { instructor ->
                    TarjetaUsuario(instructor, onEditar = { onEditarUsuario(1) }, onBorrar = { })
                }
            }
            Spacer(modifier = Modifier.height(24.dp))
            Text("[APRENDICES]", color = SenaGreen, fontWeight = FontWeight.Bold, fontSize = 18.sp)
            Spacer(modifier = Modifier.height(8.dp))
            OutlinedTextField(
                value = busquedaAprendiz,
                onValueChange = { busquedaAprendiz = it },
                placeholder = { Text("Buscar aprendiz por nombre...", color = ThemeText) },
                modifier = Modifier.fillMaxWidth(),
                leadingIcon = { Icon(Icons.Default.Search, contentDescription = null, tint = ThemeText) },
                colors = OutlinedTextFieldDefaults.colors(
                    focusedBorderColor = SenaGreen, unfocusedBorderColor = ThemeText,
                    cursorColor = SenaGreen, focusedTextColor = Color.White, unfocusedTextColor = Color.White
                )
            )
            Spacer(modifier = Modifier.height(12.dp))
            LazyRow(horizontalArrangement = Arrangement.spacedBy(12.dp)) {
                items(aprendices) { aprendiz ->
                    TarjetaUsuario(aprendiz, onEditar = { onEditarUsuario(2) }, onBorrar = { })
                }
            }
            Spacer(modifier = Modifier.height(24.dp))
            OutlinedButton(
                onClick = { onNavigate(AdminScreen.CREAR_USUARIO) },
                modifier = Modifier.fillMaxWidth().height(50.dp),
                shape = RoundedCornerShape(12.dp),
                border = BorderStroke(1.dp, SenaGreen)
            ) { Text("+ AGREGAR NUEVO USUARIO", color = SenaGreen, fontWeight = FontWeight.Bold) }
            Spacer(modifier = Modifier.height(12.dp))
            TextButton(onClick = onCerrarSesion) { Text("CERRAR SESION", color = ThemeText) }
            Spacer(modifier = Modifier.height(20.dp))
        }
    }
}

@Composable
fun TarjetaUsuario(usuario: UsuarioMock, onEditar: () -> Unit, onBorrar: () -> Unit) {
    var menuExpandido by remember { mutableStateOf(false) }

    Card(
        modifier = Modifier
            .width(220.dp)
            .shadow(15.dp, RoundedCornerShape(16.dp), spotColor = SenaGreen, ambientColor = SenaGreen.copy(alpha = 0.3f)),
        shape = RoundedCornerShape(16.dp),
        colors = CardDefaults.cardColors(containerColor = GlassBackground),
        border = BorderStroke(2.dp, SenaGreen.copy(alpha = 0.4f))
    ) {
        Column(modifier = Modifier.padding(16.dp), horizontalAlignment = Alignment.CenterHorizontally) {
            Box(
                modifier = Modifier.size(60.dp).clip(CircleShape).background(SenaGreen.copy(alpha = 0.15f)),
                contentAlignment = Alignment.Center
            ) { Icon(Icons.Default.Person, contentDescription = null, tint = SenaGreen, modifier = Modifier.size(40.dp)) }
            Spacer(modifier = Modifier.height(8.dp))
            Row(
                modifier = Modifier.fillMaxWidth(),
                verticalAlignment = Alignment.CenterVertically
            ) {
                Text(
                    usuario.nombre,
                    color = Color.White,
                    fontWeight = FontWeight.Bold,
                    fontSize = 14.sp,
                    modifier = Modifier.weight(1f)
                )
                Box {
                    IconButton(onClick = { menuExpandido = true }, modifier = Modifier.size(28.dp)) {
                        Icon(Icons.Default.MoreVert, contentDescription = "Opciones", tint = SenaGreen, modifier = Modifier.size(20.dp))
                    }
                    DropdownMenu(expanded = menuExpandido, onDismissRequest = { menuExpandido = false }) {
                        DropdownMenuItem(
                            text = { Text("Actualizar") },
                            onClick = { menuExpandido = false; onEditar() },
                            leadingIcon = { Icon(Icons.Default.Edit, contentDescription = null) }
                        )
                        DropdownMenuItem(
                            text = { Text("Borrar", color = Color.Red) },
                            onClick = { menuExpandido = false; onBorrar() },
                            leadingIcon = { Icon(Icons.Default.Delete, contentDescription = null, tint = Color.Red) }
                        )
                    }
                }
            }
            Text(usuario.rol, color = SenaGreen, fontSize = 12.sp)
            Spacer(modifier = Modifier.height(6.dp))
            Text("CC: ${usuario.cc}", color = ThemeText, fontSize = 11.sp)
            Text(usuario.ficha, color = ThemeText, fontSize = 11.sp)
            Text(usuario.programa, color = ThemeText, fontSize = 11.sp)
            Text(usuario.jornada, color = ThemeText, fontSize = 11.sp)
        }
    }
}
