package com.example.sennaccess.admin

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.Image
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.*
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.shadow
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.ColorFilter
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.platform.LocalConfiguration
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.sennaccess.R
import com.example.sennaccess.ui.theme.FondoOscuro
import com.example.sennaccess.ui.theme.GlassBackground
import com.example.sennaccess.ui.theme.ThemeText
import com.example.sennaccess.ui.theme.SenaGreen

enum class AdminScreen { PANEL, USUARIOS, CREAR_USUARIO, ACTUALIZAR_USUARIO,
    ACCESO_APRENDICES, ACCESO_INSTRUCTORES, REPORTE_NOVEDADES, REPORTE_INSTRUCTOR, PERFIL, MENSAJE }

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun PanelPrincipal(onNavigate: (AdminScreen) -> Unit, onCerrarSesion: () -> Unit) {
    val config = LocalConfiguration.current
    val esHorizontal = config.screenWidthDp > config.screenHeightDp

    Scaffold(
        containerColor = FondoOscuro,
        topBar = {
            TopAppBar(
                title = { Box(modifier = Modifier.fillMaxWidth(), contentAlignment = Alignment.Center) {
                    Image(painter = painterResource(id = R.drawable.logo_sena), contentDescription = "Logo", modifier = Modifier.size(40.dp), colorFilter = ColorFilter.tint(SenaGreen))
                }},
                navigationIcon = { IconButton(onClick = { }) { Icon(Icons.Default.Menu, contentDescription = null, tint = Color.White) } },
                actions = { IconButton(onClick = { onNavigate(AdminScreen.PERFIL) }) { Icon(Icons.Default.AccountCircle, contentDescription = null, tint = Color.White) } },
                colors = TopAppBarDefaults.topAppBarColors(containerColor = Color.Transparent)
            )
        },
        bottomBar = {
            NavigationBar(containerColor = FondoOscuro, tonalElevation = 0.dp) {
                NavigationBarItem(selected = true, onClick = { },
                    icon = { Icon(Icons.Default.Home, contentDescription = null) }, label = { Text("Inicio") },
                    colors = NavigationBarItemDefaults.colors(selectedIconColor = SenaGreen, selectedTextColor = SenaGreen, indicatorColor = Color.Transparent))
                NavigationBarItem(selected = false, onClick = { onNavigate(AdminScreen.USUARIOS) },
                    icon = { Icon(Icons.Default.People, contentDescription = null) }, label = { Text("Usuarios") })
            }
        }
    ) { padding ->
        Column(
            modifier = Modifier.fillMaxSize().padding(padding).padding(16.dp),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            TarjetaPerfilPanel(modifier = Modifier.fillMaxWidth())
            Spacer(modifier = Modifier.height(8.dp))
            Text("PANEL DE CONTROL", color = ThemeText, fontSize = 11.sp, fontWeight = FontWeight.Bold, letterSpacing = 2.sp)
            Spacer(modifier = Modifier.height(8.dp))

            Column(modifier = Modifier.weight(1f).fillMaxWidth()) {
                Row(modifier = Modifier.weight(1f).fillMaxWidth(), horizontalArrangement = Arrangement.spacedBy(12.dp)) {
                    BotonPanel("ACCESO", Icons.Default.VpnKey, Modifier.weight(1f)) { onNavigate(AdminScreen.ACCESO_APRENDICES) }
                    BotonPanel("NOVEDADES", Icons.Default.WarningAmber, Modifier.weight(1f)) { onNavigate(AdminScreen.REPORTE_NOVEDADES) }
                }
                Spacer(modifier = Modifier.height(12.dp))
                Row(modifier = Modifier.weight(1f).fillMaxWidth(), horizontalArrangement = Arrangement.spacedBy(12.dp)) {
                    BotonPanel("INSTRUCTOR", Icons.Default.AssignmentInd, Modifier.weight(1f)) { onNavigate(AdminScreen.REPORTE_INSTRUCTOR) }
                    BotonPanel("USUARIOS", Icons.Default.People, Modifier.weight(1f)) { onNavigate(AdminScreen.USUARIOS) }
                }
            }

            TextButton(onClick = onCerrarSesion, modifier = Modifier.padding(vertical = 6.dp)) {
                Text("CERRAR SESION", color = SenaGreen, fontWeight = FontWeight.Bold, fontSize = 13.sp)
            }
        }
    }
}

@Composable
fun TarjetaPerfilPanel(modifier: Modifier = Modifier) {
    Card(
        modifier = modifier.shadow(15.dp, RoundedCornerShape(16.dp), spotColor = SenaGreen, ambientColor = SenaGreen.copy(alpha = 0.3f)),
        shape = RoundedCornerShape(16.dp),
        colors = CardDefaults.cardColors(containerColor = GlassBackground),
        border = BorderStroke(2.dp, SenaGreen.copy(alpha = 0.4f))
    ) {
        Row(modifier = Modifier.padding(horizontal = 20.dp, vertical = 14.dp), verticalAlignment = Alignment.CenterVertically) {
            Box(
                modifier = Modifier.size(52.dp).border(2.dp, SenaGreen, CircleShape).clip(CircleShape),
                contentAlignment = Alignment.Center
            ) {
                Icon(Icons.Default.Person, contentDescription = null, tint = Color.LightGray, modifier = Modifier.size(38.dp))
            }
            Spacer(modifier = Modifier.width(16.dp))
            Column {
                Text("ADMINISTRADOR", color = Color.White, fontWeight = FontWeight.Bold, fontSize = 17.sp)
                Spacer(modifier = Modifier.height(2.dp))
                Text("admin@sena.edu.co", color = ThemeText, fontSize = 13.sp)
            }
        }
    }
}

@Composable
fun BotonPanel(texto: String, icono: ImageVector, modifier: Modifier = Modifier, onClick: () -> Unit) {
    OutlinedButton(
        onClick = onClick,
        modifier = modifier.fillMaxSize(),
        shape = RoundedCornerShape(14.dp),
        border = BorderStroke(1.dp, SenaGreen.copy(alpha = 0.5f))
    ) {
        Column(
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.Center
        ) {
            Icon(icono, contentDescription = null, tint = SenaGreen, modifier = Modifier.size(32.dp))
            Spacer(modifier = Modifier.height(6.dp))
            Text(texto, color = SenaGreen, fontSize = 13.sp, fontWeight = FontWeight.Bold, textAlign = TextAlign.Center)
        }
    }
}
