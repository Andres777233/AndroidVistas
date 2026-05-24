// Paquete donde está este archivo
package com.example.sennaccess.ui.theme

// Importamos herramientas necesarias para la interfaz
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.Send
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.shadow
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.graphicsLayer
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.text.SpanStyle
import androidx.compose.ui.text.buildAnnotatedString
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.withStyle
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import coil.compose.rememberAsyncImagePainter


// Color amarillo para el texto "Recuperar Contraseña"
private val WarningYellow = Color(0xFFFFC107)


// ESTA ES LA PANTALLA DE RECUPERAR CONTRASEÑA
@Composable
fun PasswordRecoveryScreen(

    // Función para volver al login
    onBackToLogin: () -> Unit
) {

    // Variable para guardar el correo
    var email by remember {
        mutableStateOf("")
    }

    // Caja principal que ocupa toda la pantalla
    Box(
        modifier = Modifier
            .fillMaxSize()

            // color de fondo oscuro
            .background(Color(0xFF07090D))
    ) {

        // Imagen de fondo (patrón)
        Image(

            // Cargar imagen desde internet
            painter = rememberAsyncImagePainter(
                "https://www.sena.edu.co/Style%20Library/alayout/images/pattern.png"
            ),

            contentDescription = null,

            modifier = Modifier
                .fillMaxSize()

                // transparencia para que no se vea muy fuerte
                .graphicsLayer(alpha = 0.12f),

            // hace que la imagen cubra toda la pantalla
            contentScale = ContentScale.Crop
        )


        // Caja principal centrada
        Box(
            modifier = Modifier
                .fillMaxSize()
                .padding(16.dp),

            // centrar contenido
            contentAlignment = Alignment.Center
        ) {

            // TARJETA CENTRAL (glass card)
            Box(
                modifier = Modifier

                    // ancho de la tarjeta
                    .fillMaxWidth(0.95f)

                    // sombra verde
                    .shadow(
                        15.dp,
                        RoundedCornerShape(20.dp),
                        spotColor = SenaGreen,
                        ambientColor = SenaGreen.copy(alpha = 0.3f)
                    )

                    // esquinas redondeadas
                    .clip(RoundedCornerShape(20.dp))

                    // fondo
                    .background(GlassBackground)

                    // borde verde
                    .border(
                        2.dp,
                        SenaGreen,
                        RoundedCornerShape(20.dp)
                    )

                    // espacio interno
                    .padding(
                        horizontal = 24.dp,
                        vertical = 40.dp
                    ),

                contentAlignment = Alignment.Center
            ) {

                // Column organiza elementos verticalmente
                Column(

                    modifier = Modifier.fillMaxWidth(),

                    // centra elementos horizontalmente
                    horizontalAlignment = Alignment.CenterHorizontally
                ) {

                    // Texto grande SENA
                    Text(
                        "SENA",
                        fontSize = 28.sp,
                        fontWeight = FontWeight.ExtraBold,
                        color = Color.White
                    )

                    // Texto pequeño debajo
                    Text(
                        "Bienvenido al CCyS",
                        fontSize = 16.sp,

                        // copia color pero con transparencia
                        color = ThemeText.copy(alpha = 0.8f),

                        modifier = Modifier.padding(bottom = 16.dp)
                    )


                    // Logo del sena
                    Image(
                        painter = rememberAsyncImagePainter(
                            "https://www.sena.edu.co/Style%20Library/alayout/images/logoSena.png?rev=40"
                        ),

                        contentDescription = "Logo SENA",

                        modifier = Modifier
                            .size(90.dp)
                            .padding(bottom = 16.dp)
                    )


                    // Título de recuperar contraseña
                    Text(
                        text = "Recuperar Contraseña",

                        fontSize = 18.sp,
                        fontWeight = FontWeight.Medium,

                        // color amarillo
                        color = WarningYellow,

                        modifier = Modifier.padding(bottom = 32.dp)
                    )


                    // INPUT DEL CORREO
                    OutlinedTextField(

                        // valor escrito
                        value = email,

                        // guardar cambios del texto
                        onValueChange = {
                            email = it
                        },

                        // texto del input
                        label = {
                            Text(
                                "Correo Electrónico",
                                color = Color.Gray
                            )
                        },

                        modifier = Modifier.fillMaxWidth(),

                        // solo una línea
                        singleLine = true,

                        // colores personalizados
                        colors = OutlinedTextFieldDefaults.colors(

                            // borde cuando está seleccionado
                            focusedBorderColor = SenaGreen,

                            // borde cuando no está seleccionado
                            unfocusedBorderColor =
                                Color.Gray.copy(alpha = 0.5f),

                            // color del texto
                            focusedTextColor = ThemeText,
                            unfocusedTextColor = ThemeText,

                            // fondo del input
                            focusedContainerColor =
                                Color.Gray.copy(alpha = 0.1f),

                            unfocusedContainerColor =
                                Color.Gray.copy(alpha = 0.1f)
                        )
                    )


                    Spacer(
                        modifier = Modifier.height(32.dp)
                    )


                    // BOTÓN ENVIAR CÓDIGO
                    Button(

                        // acción del botón
                        onClick = {
                            /* lógica envío */
                        },

                        modifier = Modifier
                            .fillMaxWidth()

                            // sombra del botón
                            .shadow(
                                15.dp,
                                RoundedCornerShape(12.dp),
                                spotColor = SenaGreen
                            ),

                        // colores botón
                        colors = ButtonDefaults.buttonColors(
                            containerColor = SenaGreen,
                            contentColor = Color.Black
                        ),

                        // esquinas redondeadas
                        shape = RoundedCornerShape(12.dp),

                        contentPadding = PaddingValues(
                            vertical = 14.dp
                        )
                    ) {

                        // Row organiza horizontalmente
                        Row(
                            verticalAlignment =
                                Alignment.CenterVertically
                        ) {

                            // icono enviar
                            Icon(
                                imageVector =
                                    Icons.AutoMirrored.Filled.Send,

                                contentDescription = null,

                                modifier =
                                    Modifier.size(20.dp)
                            )

                            Spacer(
                                modifier =
                                    Modifier.width(8.dp)
                            )

                            // texto botón
                            Text(
                                text = "ENVIAR CÓDIGO",

                                fontWeight =
                                    FontWeight.ExtraBold,

                                letterSpacing = 2.sp
                            )
                        }
                    }


                    Spacer(
                        modifier = Modifier.height(24.dp)
                    )


                    // BOTÓN TEXTO VOLVER AL LOGIN
                    TextButton(

                        // volver al login
                        onClick = onBackToLogin
                    ) {

                        // texto con color personalizado
                        Text(
                            text = buildAnnotatedString {

                                append(
                                    "¿Recordaste tu contraseña? "
                                )

                                // cambiar color solo a esta parte
                                withStyle(
                                    style = SpanStyle(
                                        color = SenaGreen,
                                        fontWeight =
                                            FontWeight.Bold
                                    )
                                ) {
                                    append("Inicia sesión")
                                }
                            },

                            color =
                                ThemeText.copy(alpha = 0.8f),

                            fontSize = 14.sp
                        )
                    }
                }
            }
        }
    }
}