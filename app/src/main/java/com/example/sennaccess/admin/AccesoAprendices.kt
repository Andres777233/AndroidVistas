package com.example.sennaccess.admin

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ArrowBack
import androidx.compose.material.icons.filled.Person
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

data class RegistroAccesoMock(
    val nombre: String,
    val fecha: String,
    val hora: String,
    val ficha: String,
    val documento: String
)

private val registros = listOf(
    RegistroAccesoMock("Juan Perez", "2026-05-19", "08:30", "Ficha 2876541", "1.234.567"),
    RegistroAccesoMock("Maria Lopez", "2026-05-19", "09:15", "Ficha 2876541", "1.345.678"),
    RegistroAccesoMock("Ana Torres", "2026-05-19", "10:00", "Ficha 2876542", "1.456.789"),
    RegistroAccesoMock("Luis Castro", "2026-05-19", "11:30", "Ficha 2876543", "1.567.890")
)

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun AccesoAprendices(
    onNavigate: (AdminScreen) -> Unit,
    onCerrarSesion: () -> Unit
) {
    Scaffold(
        containerColor = FondoOscuro,
        topBar = {
            TopAppBar(
                title = { Text("Registro De Acceso - Aprendices", color = Color.White) },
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
            registros.forEach { r ->
                Card(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(vertical = 6.dp)
                        .shadow(12.dp, RoundedCornerShape(12.dp), spotColor = SenaGreen, ambientColor = SenaGreen.copy(alpha = 0.2f)),
                    shape = RoundedCornerShape(12.dp),
                    colors = CardDefaults.cardColors(containerColor = GlassBackground),
                    border = BorderStroke(2.dp, SenaGreen.copy(alpha = 0.3f))
                ) {
                    Row(modifier = Modifier.padding(16.dp), verticalAlignment = Alignment.CenterVertically) {
                        Icon(Icons.Default.Person, contentDescription = null, tint = SenaGreen, modifier = Modifier.size(40.dp))
                        Spacer(modifier = Modifier.width(12.dp))
                        Column(modifier = Modifier.weight(1f)) {
                            Text(r.nombre, color = Color.White, fontWeight = FontWeight.Bold, fontSize = 15.sp)
                            Text("${r.fecha} - ${r.hora}", color = ThemeText, fontSize = 12.sp)
                        }
                        Column(horizontalAlignment = Alignment.End) {
                            Text(r.ficha, color = SenaGreen, fontSize = 12.sp, fontWeight = FontWeight.Bold)
                            Text("Aprendiz", color = SenaGreen.copy(alpha = 0.7f), fontSize = 11.sp)
                            Text("ID: ${r.documento}", color = ThemeText, fontSize = 10.sp)
                        }
                    }
                }
            }
            Spacer(modifier = Modifier.height(16.dp))
            TextButton(onClick = { onNavigate(AdminScreen.ACCESO_INSTRUCTORES) }) {
                Text("Ver registro de instructores >", color = SenaGreen)
            }
        }
    }
}
