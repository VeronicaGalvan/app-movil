package com.example.practica

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.animation.AnimatedVisibility
import androidx.compose.animation.core.tween
import androidx.compose.animation.fadeIn
import androidx.compose.animation.slideInVertically
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Favorite
import androidx.compose.material.icons.filled.Star
import androidx.compose.material.icons.filled.CheckCircle
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.shadow
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.TextFieldValue
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.practica.ui.theme.PracticaTheme
import kotlin.random.Random

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            PracticaTheme {
                MainScreen()
            }
        }
    }
}

@Composable
fun MainScreen() {
    var nombre by remember { mutableStateOf(TextFieldValue("")) }
    var mostrarSaludo by remember { mutableStateOf(false) }
    var mensaje by remember { mutableStateOf("") }


    val frases = listOf(
        "espero que tengas un día increíble 🌟",
        "que la felicidad te acompañe hoy ✨",
        "espero que te encuentres de maravilla 🌼",
        "que tu día esté lleno de sonrisas 😄",
        "te deseo lo mejor en todo lo que hagas 🚀",
        "que la energía positiva guíe cada uno de tus pasos hoy ☀️",
        "confía en tu magia interior, eres capaz de lo que sea 💫",
        "que encuentres motivos para sonreír en los pequeños detalles 🌈",
        "hoy es un lienzo en blanco, píntalo con tus colores favoritos 🎨",
        "eres más fuerte de lo que crees, recuérdalo siempre 💪",
        "que tu día esté lleno de momentos que te llenen el alma ❤️",
        "brilla tan fuerte como el sol que llevas dentro 🌟",
        "avanza con confianza, hoy trae cosas buenas para ti 🚶‍♀️✨",
        "que la paz sea tu compañera hoy y siempre 🕊️",
        "eres una persona increíble, no dejes que nada opaque tu luz 💡",
        "que cada logro, por pequeño que sea, te llene de orgullo 🏆",
        "hoy es un nuevo comienzo, ¡aprovéchalo al máximo 🌱",
        "que la gratitud inunde tu corazón hoy 🙏",
        "eres el arquitecto de tu día, constrúyelo con alegría 🏗️😊",
        "que tu actitud positiva atraiga todo lo bueno 🧲",
        "tómate un momento para ti, lo mereces 🧘‍♀️",
        "que la creatividad fluya en todo lo que emprendas ✍️",
        "eres una fuente de inspiración para los demás 🌟",
        "que hoy superes cualquier reto con una sonrisa 😄",
        "el universo conspira a tu favor, cree en ello 🌌"
    )


    val gradientBackground = Brush.verticalGradient(
        colors = listOf(
            Color(0xFF667eea),
            Color(0xFF764ba2),
            Color(0xFFf093fb),
            Color(0xFFCD5C5C),
        )
    )

    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(gradientBackground)
    ) {
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(24.dp),
            verticalArrangement = Arrangement.Center,
            horizontalAlignment = Alignment.CenterHorizontally
        ) {

            Column(
                horizontalAlignment = Alignment.CenterHorizontally,
                modifier = Modifier.padding(bottom = 40.dp)
            ) {
                Icon(
                    imageVector = Icons.Default.Favorite,
                    contentDescription = "Corazón",
                    tint = Color.White,
                    modifier = Modifier.size(48.dp)
                )

                Spacer(modifier = Modifier.height(16.dp))

                Text(
                    text = "Bienvenido a la APP\nsaludos motivacionales ",
                    style = MaterialTheme.typography.headlineMedium.copy(
                        fontWeight = FontWeight.Bold,
                        fontSize = 24.sp
                    ),
                    color = Color.White,
                    textAlign = TextAlign.Center,
                    lineHeight = 32.sp
                )
            }


            Card(
                modifier = Modifier
                    .fillMaxWidth()
                    .shadow(
                        elevation = 16.dp,
                        shape = RoundedCornerShape(20.dp),
                        clip = true
                    ),
                shape = RoundedCornerShape(20.dp),
                colors = CardDefaults.cardColors(
                    containerColor = Color.White
                )
            ) {
                Column(
                    modifier = Modifier.padding(24.dp),
                    horizontalAlignment = Alignment.CenterHorizontally
                ) {


                    Column(modifier = Modifier.fillMaxWidth()) {
                        Text(
                            text = "¿Cuál es tu nombre?",
                            style = MaterialTheme.typography.titleMedium.copy(
                                fontWeight = FontWeight.SemiBold,
                                color = MaterialTheme.colorScheme.primary
                            ),
                            modifier = Modifier.padding(bottom = 8.dp)
                        )

                        OutlinedTextField(
                            value = nombre,
                            onValueChange = { nombre = it },
                            label = { Text("Escribe tu nombre aquí...") },
                            shape = RoundedCornerShape(12.dp),
                            modifier = Modifier.fillMaxWidth(),
                            colors = TextFieldDefaults.colors(
                                focusedContainerColor = Color(0xFFf8f9fa),
                                unfocusedContainerColor = Color(0xFFCD5C5C),
                                focusedIndicatorColor = MaterialTheme.colorScheme.primary,
                                focusedLabelColor = MaterialTheme.colorScheme.primary
                            )
                        )
                    }

                    Spacer(modifier = Modifier.height(28.dp))


                    Button(
                        onClick = {
                            if (nombre.text.isNotBlank()) {
                                val fraseAleatoria = frases[Random.nextInt(frases.size)]
                                mensaje = "👋 Hola ${nombre.text}, $fraseAleatoria"
                                mostrarSaludo = true
                            } else {
                                mensaje = "Por favor escribe tu nombre 😊"
                                mostrarSaludo = true
                            }
                        },
                        modifier = Modifier
                            .fillMaxWidth()
                            .height(56.dp),
                        shape = RoundedCornerShape(12.dp),
                        colors = ButtonDefaults.buttonColors(
                            containerColor = MaterialTheme.colorScheme.primary
                        ),
                        elevation = ButtonDefaults.buttonElevation(
                            defaultElevation = 8.dp,
                            pressedElevation = 4.dp
                        )
                    ) {
                        Icon(
                            imageVector = Icons.Default.Star,
                            contentDescription = "Saludo",
                            modifier = Modifier.size(20.dp)
                        )
                        Spacer(modifier = Modifier.width(8.dp))
                        Text("Saludar", fontSize = 16.sp, fontWeight = FontWeight.SemiBold)
                    }

                    Spacer(modifier = Modifier.height(30.dp))


                    AnimatedVisibility(
                        visible = mostrarSaludo,
                        enter = fadeIn(animationSpec = tween(1000)) +
                                slideInVertically(animationSpec = tween(1000))
                    ) {
                        Card(
                            modifier = Modifier
                                .fillMaxWidth()
                                .padding(vertical = 8.dp),
                            shape = RoundedCornerShape(16.dp),
                            colors = CardDefaults.cardColors(
                                containerColor = MaterialTheme.colorScheme.secondaryContainer
                            ),
                            elevation = CardDefaults.cardElevation(defaultElevation = 8.dp)
                        ) {
                            Box(
                                modifier = Modifier
                                    .background(
                                        brush = Brush.linearGradient(
                                            colors = listOf(
                                                MaterialTheme.colorScheme.secondaryContainer,
                                                MaterialTheme.colorScheme.primaryContainer
                                            )
                                        )
                                    )
                                    .clip(RoundedCornerShape(16.dp))
                            ) {
                                Text(
                                    text = mensaje,
                                    modifier = Modifier.padding(24.dp),
                                    style = MaterialTheme.typography.bodyLarge.copy(
                                        fontSize = 16.sp,
                                        fontWeight = FontWeight.Medium,
                                        lineHeight = 22.sp
                                    ),
                                    color = MaterialTheme.colorScheme.onSecondaryContainer,
                                    textAlign = TextAlign.Center
                                )
                            }
                        }
                    }
                }
            }


            Spacer(modifier = Modifier.height(40.dp))
            Text(
                text = "¡Que tengas un día maravilloso! 💫",
                color = Color.White,
                style = MaterialTheme.typography.bodyMedium,
                fontWeight = FontWeight.Medium
            )
        }
    }
}

@Preview(showBackground = true)
@Composable
fun PreviewMainScreen() {
    PracticaTheme {
        MainScreen()
    }
}