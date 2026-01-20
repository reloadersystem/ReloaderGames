package ar.reloadergames.mmorg.ui.screens.effects

import androidx.compose.animation.core.Animatable
import androidx.compose.animation.core.FastOutSlowInEasing
import androidx.compose.animation.core.tween
import androidx.compose.foundation.Canvas
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.remember
import androidx.compose.ui.Modifier

@Composable
fun CelebracionConfetti(
    visible: Boolean,
    onFinish: () -> Unit
) {
    if (!visible) return

    val progress = remember { Animatable(0f) }

    LaunchedEffect(Unit) {
        progress.animateTo(
            targetValue = 1f,
            animationSpec = tween(
                durationMillis = 2000,
                easing = FastOutSlowInEasing
            )
        )
        onFinish()
    }

    Canvas(
        modifier = Modifier.fillMaxSize()
    ) {
        val center = this.center

        // 🔥 Definimos 5 explosiones (posición + escala)
        val explosions = listOf(
            Explosion(center, 1.0f),                                 // centro grande
            Explosion(center.copy(y = center.y * 0.4f), 0.6f),       // arriba
            Explosion(center.copy(y = center.y * 1.6f), 0.6f),       // abajo
            Explosion(center.copy(x = center.x * 0.4f), 0.6f),       // izquierda
            Explosion(center.copy(x = center.x * 1.6f), 0.6f)        // derecha
        )

        explosions.forEachIndexed { index, explosion ->
            drawExplosion(
                origin = explosion.origin,
                scale = explosion.scale,
                progress = progress.value,
                seed = index
            )
        }
    }
}


