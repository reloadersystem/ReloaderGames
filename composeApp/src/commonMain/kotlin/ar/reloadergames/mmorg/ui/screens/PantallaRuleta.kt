package ar.reloadergames.mmorg.ui.screens

import RuletaPremios
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.gestures.detectTapGestures
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.text.KeyboardActions
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.focus.FocusManager
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.input.pointer.pointerInput
import androidx.compose.ui.platform.LocalFocusManager
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.ImeAction
import androidx.compose.ui.unit.dp
import ar.reloadergames.mmorg.ui.screens.effects.CelebracionConfetti


@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun PantallaRuleta(
    onNavigateBack: (() -> Unit)? = null
) {
    val focusManager: FocusManager = LocalFocusManager.current
    val scrollState = rememberScrollState()

    var nombre by remember { mutableStateOf("") }

    val participantes = remember { mutableStateListOf<String>() }
    val ganadores = remember { mutableStateListOf<String>() }

    var iniciarRuleta by remember { mutableStateOf(false) }
    var mostrarCelebracion by remember { mutableStateOf(false) }
    var mostrarDialogoFinal by remember { mutableStateOf(false) }

    var ultimoGanador by remember { mutableStateOf<String?>(null) }

    val colorGanador = Color(0xFF4FC3F7) // celeste cielo noche

    Scaffold(
        topBar = {
            TopAppBar(
                title = {
                    Text(
                        text = "🎡 Ruleta de Premios",
                        fontWeight = FontWeight.Bold
                    )
                },
                navigationIcon = {
                    onNavigateBack?.let { onBack ->
                        IconButton(onClick = onBack) {
                            Icon(
                                Icons.AutoMirrored.Filled.ArrowBack,
                                contentDescription = "Volver"
                            )
                        }
                    }
                }
            )
        }
    ) { padding ->

        Box(
            modifier = Modifier
                .fillMaxSize()
                .padding(padding)
                // 👇 Oculta teclado al tocar fuera
                .pointerInput(Unit) {
                    detectTapGestures {
                        focusManager.clearFocus()
                    }
                }
        ) {

            // =============================
            // CONTENIDO SCROLLEABLE
            // =============================
            Column(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(16.dp)
                    .verticalScroll(scrollState)
            ) {

                // INPUT PARTICIPANTE (DONE AGREGA)
                OutlinedTextField(
                    value = nombre,
                    onValueChange = { nombre = it },
                    label = { Text("Nombre del participante") },
                    modifier = Modifier.fillMaxWidth(),
                    singleLine = true,
                    keyboardOptions = KeyboardOptions(
                        imeAction = ImeAction.Done
                    ),
                    keyboardActions = KeyboardActions(
                        onDone = {
                            if (nombre.isNotBlank()) {
                                participantes.add(nombre.trim())
                                nombre = ""
                                focusManager.clearFocus()
                            }
                        }
                    )
                )

                Spacer(Modifier.height(12.dp))

                // =============================
                // PARTICIPANTES ACTIVOS
                // =============================
                participantes.forEachIndexed { index, item ->
                    Row(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(vertical = 4.dp)
                            .background(MaterialTheme.colorScheme.primaryContainer)
                            .padding(8.dp),
                        horizontalArrangement = Arrangement.SpaceBetween,
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Text(item)
                        Text(
                            text = "❌",
                            modifier = Modifier.clickable {
                                participantes.removeAt(index)
                            }
                        )
                    }
                }

                // =============================
                // GANADORES (CELESTE)
                // =============================
                ganadores.forEach { ganador ->
                    Row(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(vertical = 4.dp)
                            .background(colorGanador)
                            .padding(8.dp)
                    ) {
                        Text(
                            text = ganador,
                            color = Color.White,
                            fontWeight = FontWeight.Bold
                        )
                    }
                }

                Spacer(Modifier.height(16.dp))

                // INICIAR RULETA
                Button(
                    onClick = {
                        focusManager.clearFocus()
                        iniciarRuleta = true
                    },
                    enabled = participantes.size >= 2,
                    modifier = Modifier.fillMaxWidth()
                ) {
                    Text("🎯 Iniciar ruleta")
                }

                Spacer(Modifier.height(8.dp))

                // REINICIAR (SIEMPRE VISIBLE)
                OutlinedButton(
                    onClick = {
                        participantes.addAll(ganadores)
                        ganadores.clear()
                        ultimoGanador = null
                        iniciarRuleta = false
                        focusManager.clearFocus()
                    },
                    modifier = Modifier.fillMaxWidth()
                ) {
                    Text("🔄 Reiniciar ruleta")
                }

                Spacer(Modifier.height(24.dp))

                // =============================
                // RULETA
                // =============================
                if (iniciarRuleta && participantes.size >= 2) {
                    RuletaPremios(
                        participantes = participantes,
                        onGanadorConfirmado = { ganador ->

                            // 🎆 EXPLOSIÓN INMEDIATA
                            mostrarCelebracion = true

                            participantes.remove(ganador)
                            ganadores.add(ganador)

                            // Si queda uno solo, no se gira más
                            if (participantes.size == 1) {
                                ultimoGanador = participantes.first()
                                mostrarDialogoFinal = true
                            }
                        }
                    )
                }

                // Padding final para evitar que quede pegado abajo
                Spacer(Modifier.height(120.dp))
            }

            // =============================
            // EFECTO (DETRÁS DEL POPUP)
            // =============================
            CelebracionConfetti(
                visible = mostrarCelebracion,
                onFinish = { mostrarCelebracion = false }
            )
        }
    }

    // =============================
    // POPUP FINAL (CON NOMBRE)
    // =============================
    if (mostrarDialogoFinal && ultimoGanador != null) {
        AlertDialog(
            onDismissRequest = {
                mostrarDialogoFinal = false
            },
            title = {
                Text("🏆 Ganador final")
            },
            text = {
                Text(
                    "🎉 El ganador final es:\n\n👉 ${ultimoGanador!!}"
                )
            },
            confirmButton = {
                TextButton(
                    onClick = {
                        mostrarDialogoFinal = false
                    }
                ) {
                    Text("OK")
                }
            }
        )
    }
}
