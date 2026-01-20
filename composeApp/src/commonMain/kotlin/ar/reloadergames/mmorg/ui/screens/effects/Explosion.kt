package ar.reloadergames.mmorg.ui.screens.effects
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.drawscope.DrawScope
import kotlin.math.PI
import kotlin.math.cos
import kotlin.math.sin

 data class Explosion(
    val origin: Offset,
    val scale: Float
)

 fun DrawScope.drawExplosion(
    origin: Offset,
    scale: Float,
    progress: Float,
    seed: Int
) {
    val particles = (60 * scale).toInt()
    val maxRadius = size.minDimension * 0.35f * scale

    repeat(particles) { i ->
        val angle =
            ((i * 360f / particles) + seed * 12f) * (PI / 180f)

        val distance =
            maxRadius * progress

        val x =
            origin.x + cos(angle) * distance
        val y =
            origin.y + sin(angle) * distance

        val radius =
            (6f + (i % 4) * 2f) * scale

        drawCircle(
            color = Color.hsv(
                hue = (i * 30f + seed * 20f) % 360,
                saturation = 0.9f,
                value = 1f
            ),
            radius = radius,
            center = Offset(x.toFloat(), y.toFloat()),
            alpha = 1f - progress
        )
    }
}
