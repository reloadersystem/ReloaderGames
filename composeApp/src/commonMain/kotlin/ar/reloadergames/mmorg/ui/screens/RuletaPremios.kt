import androidx.compose.animation.core.Animatable
import androidx.compose.animation.core.FastOutSlowInEasing
import androidx.compose.animation.core.tween
import androidx.compose.foundation.Canvas
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.Button
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.rotate
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.drawText
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.rememberTextMeasurer
import androidx.compose.ui.unit.min
import androidx.compose.ui.unit.sp
import kotlinx.coroutines.launch
import kotlin.math.PI
import kotlin.math.cos
import kotlin.math.min
import kotlin.math.sin
import kotlin.random.Random

@Composable
fun RuletaPremios(
    participantes: List<String>,
    onGanadorConfirmado: (String) -> Unit
) {
    val scope = rememberCoroutineScope()
    val rotation = remember { Animatable(0f) }
    var ganador by remember { mutableStateOf<String?>(null) }

    val gradosPorItem = 360f / participantes.size
    val textMeasurer = rememberTextMeasurer()

    BoxWithConstraints(
        modifier = Modifier.fillMaxSize(),
        contentAlignment = Alignment.Center
    ) {
        // ✅ límite real: ancho de pantalla
        val size = min(maxWidth, maxHeight)

        Canvas(
            modifier = Modifier
                .size(size)
                .rotate(rotation.value)
        ) {
            val radius = this.size.minDimension / 2f
            val textRadius = radius * 0.6f
            var startAngle = 0f

            participantes.forEachIndexed { index, nombre ->
                val sweep = gradosPorItem

                // 🎨 Segmento
                drawArc(
                    color = Color.hsv(
                        hue = (index * 45f) % 360,
                        saturation = 0.7f,
                        value = 0.9f
                    ),
                    startAngle = startAngle,
                    sweepAngle = sweep,
                    useCenter = true
                )

                // 📐 Ángulo central del segmento
                val angleRad =
                    (startAngle + sweep / 2f) * (PI / 180f)

                // 📍 Posición centrada
                val x = center.x + textRadius * cos(angleRad).toFloat()
                val y = center.y + textRadius * sin(angleRad).toFloat()

                // 📏 Medimos texto
                val textLayout = textMeasurer.measure(
                    text = nombre,
                    style = TextStyle(
                        fontSize = (radius * 0.03f).sp,
                        fontWeight = FontWeight.Bold,
                        color = Color.Black
                    )
                )

                // 🏷️ Texto centrado
                drawText(
                    textLayoutResult = textLayout,
                    topLeft = Offset(
                        x = x - textLayout.size.width / 2,
                        y = y - textLayout.size.height / 2
                    )
                )

                startAngle += sweep
            }
        }

        // 🔘 Botón central
        Button(
            shape = CircleShape,
            modifier = Modifier.size(size * 0.26f),
            onClick = {
                scope.launch {
                    val giro =
                        (3..6).random() * 360f + Random.nextFloat() * 360f

                    rotation.animateTo(
                        rotation.value + giro,
                        animationSpec = tween(
                            durationMillis = 3000,
                            easing = FastOutSlowInEasing
                        )
                    )

                    val anguloFinal =
                        (360f - (rotation.value % 360f)) % 360f
                    val index = (anguloFinal / gradosPorItem).toInt()
                    ganador = participantes[index]
                }
            }
        ) {
            Text("GIRAR")
        }
    }

    // 🏆 Resultado
    ganador?.let { nombreGanador ->
        AlertDialog(
            onDismissRequest = {
                ganador = null
                onGanadorConfirmado(nombreGanador)
            },
            confirmButton = {
                TextButton(
                    onClick = {
                        ganador = null
                        onGanadorConfirmado(nombreGanador)
                    }
                ) {
                    Text("OK")
                }
            },
            title = { Text("🎉 Ganador") },
            text = { Text(nombreGanador) }
        )
    }
}




