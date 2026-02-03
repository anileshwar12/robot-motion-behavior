package com.acdevs.robotmotionbehavior.ui.components


import androidx.compose.animation.core.*
import androidx.compose.foundation.Canvas
import androidx.compose.foundation.layout.size
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.Path
import androidx.compose.ui.graphics.StrokeCap
import androidx.compose.ui.graphics.StrokeJoin
import androidx.compose.ui.graphics.drawscope.Stroke
import androidx.compose.ui.unit.dp
import com.acdevs.robotmotionbehavior.domain.model.Emotion

@Composable
fun RobotNose(
    emotion: Emotion,
    modifier: Modifier = Modifier
) {
    val infiniteTransition = rememberInfiniteTransition(label = "noseAnimations")

    // Sensor pulsing
    val sensorPulse by infiniteTransition.animateFloat(
        initialValue = 0.6f,
        targetValue = 1.0f,
        animationSpec = infiniteRepeatable(
            animation = tween(
                durationMillis = (700 / emotion.animationSpeed).toInt(),
                easing = EaseInOutCubic
            ),
            repeatMode = RepeatMode.Reverse
        ),
        label = "sensorPulse"
    )

    // Energy flow animation
    val energyFlow by infiniteTransition.animateFloat(
        initialValue = 0f,
        targetValue = 1f,
        animationSpec = infiniteRepeatable(
            animation = tween(
                durationMillis = (1200 / emotion.animationSpeed).toInt(),
                easing = LinearEasing
            ),
            repeatMode = RepeatMode.Restart
        ),
        label = "energyFlow"
    )

    Canvas(modifier = modifier.size(70.dp, 90.dp)) {
        val centerX = size.width / 2f
        val topY = size.height * 0.15f
        val bottomY = size.height * 0.65f
        val width = size.width * 0.45f

        // Main triangular outline
        val nosePath = Path().apply {
            moveTo(centerX - width / 2, bottomY)
            lineTo(centerX, topY)
            lineTo(centerX + width / 2, bottomY)
        }

        // Multiple glow layers
        for (i in 3 downTo 1) {
            drawPath(
                path = nosePath,
                color = emotion.primaryColor.copy(
                    alpha = (0.15f * emotion.eyeGlowIntensity) / i
                ),
                style = Stroke(
                    width = (4f + i * 2f),
                    cap = StrokeCap.Round,
                    join = StrokeJoin.Round
                )
            )
        }

        // Main outline
        drawPath(
            path = nosePath,
            color = emotion.primaryColor.copy(alpha = 0.9f * emotion.eyeGlowIntensity),
            style = Stroke(
                width = 3f,
                cap = StrokeCap.Round,
                join = StrokeJoin.Round
            )
        )

        // Inner highlight line
        drawPath(
            path = nosePath,
            color = Color.White.copy(alpha = 0.4f * emotion.eyeGlowIntensity),
            style = Stroke(
                width = 1f,
                cap = StrokeCap.Round,
                join = StrokeJoin.Round
            )
        )

        // Energy particles flowing down
        val particleCount = 5
        for (i in 0 until particleCount) {
            val progress = (energyFlow + i * 0.2f) % 1f
            val particleY = topY + (bottomY - topY) * progress
            val particleSize = (2f + 2f * (1f - progress)) * sensorPulse

            // Particle glow
            drawCircle(
                color = emotion.primaryColor.copy(
                    alpha = 0.4f * emotion.eyeGlowIntensity * (1f - progress)
                ),
                radius = particleSize * 2f,
                center = Offset(centerX, particleY)
            )

            // Particle core
            drawCircle(
                color = emotion.primaryColor.copy(
                    alpha = 0.9f * emotion.eyeGlowIntensity * (1f - progress)
                ),
                radius = particleSize,
                center = Offset(centerX, particleY)
            )
        }

        // Main sensor node
        val sensorY = bottomY + size.height * 0.18f
        val sensorRadius = (5f + 2f * emotion.energyLevel) * sensorPulse

        // Multi-layer sensor glow
        for (i in 3 downTo 1) {
            drawCircle(
                color = emotion.primaryColor.copy(
                    alpha = (0.2f * emotion.eyeGlowIntensity * sensorPulse) / i
                ),
                radius = sensorRadius * (1f + i * 0.5f),
                center = Offset(centerX, sensorY)
            )
        }

        // Sensor outer ring
        drawCircle(
            color = emotion.primaryColor.copy(alpha = 0.8f * emotion.eyeGlowIntensity),
            radius = sensorRadius * 1.3f,
            center = Offset(centerX, sensorY),
            style = Stroke(width = 2f)
        )

        // Sensor core
        drawCircle(
            color = emotion.primaryColor.copy(alpha = emotion.eyeGlowIntensity),
            radius = sensorRadius,
            center = Offset(centerX, sensorY)
        )

        // Sensor highlight
        drawCircle(
            color = Color.White.copy(alpha = 0.9f * sensorPulse),
            radius = sensorRadius * 0.5f,
            center = Offset(centerX - sensorRadius * 0.2f, sensorY - sensorRadius * 0.2f)
        )

        // Connection line with energy flow
        val lineSegments = 10
        for (i in 0 until lineSegments) {
            val segmentProgress = i.toFloat() / lineSegments
            val flowOffset = (energyFlow + segmentProgress) % 1f
            val alpha = 0.3f + 0.4f * flowOffset

            val startY = bottomY + (sensorY - sensorRadius - bottomY) * segmentProgress
            val endY = bottomY + (sensorY - sensorRadius - bottomY) * ((i + 1).toFloat() / lineSegments)

            drawLine(
                color = emotion.primaryColor.copy(alpha = alpha * emotion.eyeGlowIntensity),
                start = Offset(centerX, startY),
                end = Offset(centerX, endY),
                strokeWidth = 2f,
                cap = StrokeCap.Round
            )
        }
    }
}