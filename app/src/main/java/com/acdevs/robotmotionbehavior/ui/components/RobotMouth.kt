package com.acdevs.robotmotionbehavior.ui.components


import androidx.compose.animation.core.*
import androidx.compose.foundation.Canvas
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.geometry.CornerRadius
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.geometry.Size
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import com.acdevs.robotmotionbehavior.domain.model.Emotion
import kotlin.math.abs
import kotlin.math.sin
import kotlin.random.Random

@Composable
fun RobotMouth(
    emotion: Emotion,
    modifier: Modifier = Modifier
) {
    val infiniteTransition = rememberInfiniteTransition(label = "mouthAnimations")

    val animationTime by infiniteTransition.animateFloat(
        initialValue = 0f,
        targetValue = 360f,
        animationSpec = infiniteRepeatable(
            animation = tween(
                durationMillis = (1500 / emotion.animationSpeed).toInt(),
                easing = LinearEasing
            ),
            repeatMode = RepeatMode.Restart
        ),
        label = "animationTime"
    )

    // Intensity pulse for energy emotions
    val intensityPulse by infiniteTransition.animateFloat(
        initialValue = 0.7f,
        targetValue = 1.0f,
        animationSpec = infiniteRepeatable(
            animation = tween(
                durationMillis = (500 / emotion.animationSpeed).toInt(),
                easing = EaseInOutCubic
            ),
            repeatMode = RepeatMode.Reverse
        ),
        label = "intensityPulse"
    )

    // Random noise for ANGRY emotion
    var randomSeed by remember { mutableStateOf(0) }

    LaunchedEffect(emotion) {
        if (emotion == Emotion.ANGRY) {
            while (true) {
                kotlinx.coroutines.delay(50)
                randomSeed = Random.nextInt()
            }
        }
    }

    Canvas(modifier = modifier.fillMaxWidth().height(100.dp)) {
        val canvasWidth = size.width
        val canvasHeight = size.height
        val barCount = emotion.mouthBarCount
        val barWidth = (canvasWidth * 0.75f) / barCount
        val spacing = barWidth * 0.2f
        val actualBarWidth = barWidth - spacing
        val startX = (canvasWidth - (barCount * barWidth)) / 2

        val maxBarHeight = canvasHeight * 0.7f * emotion.mouthBarMaxHeight
        val minBarHeight = canvasHeight * 0.08f

        for (i in 0 until barCount) {
            val waveOffset = sin(Math.toRadians((animationTime + i * 45).toDouble())).toFloat()

            val heightMultiplier = when (emotion) {
                Emotion.ANGRY -> {
                    // Aggressive, chaotic pattern
                    val chaos = Random(randomSeed + i).nextFloat() * 0.3f
                    val spike = sin(Math.toRadians((animationTime * 3 + i * 60).toDouble())).toFloat()
                    0.6f + abs(spike) * 0.4f + chaos
                }

                Emotion.IDLE -> {
                    // Gentle, breathing pattern
                    val breathe = sin(Math.toRadians((animationTime * 0.5 + i * 20).toDouble())).toFloat()
                    0.3f + breathe * 0.2f + waveOffset * 0.1f
                }

                Emotion.SLEEP -> {
                    // Very slow, minimal movement
                    val slowWave = sin(Math.toRadians((animationTime * 0.3).toDouble())).toFloat()
                    0.1f + slowWave * 0.05f
                }
            }

            val barHeight = minBarHeight + (maxBarHeight - minBarHeight) * heightMultiplier.coerceIn(0f, 1f)
            val x = startX + i * barWidth
            val y = canvasHeight / 2 - barHeight / 2

            // Calculate brightness based on height and emotion
            val baseBrightness = 0.5f + 0.5f * heightMultiplier
            val brightness = when (emotion) {
                Emotion.ANGRY -> baseBrightness * intensityPulse
                else -> baseBrightness
            }

            // Enhanced gradient for each bar
            val barGradient = Brush.verticalGradient(
                colors = listOf(
                    Color.White.copy(alpha = brightness * 0.3f * emotion.eyeGlowIntensity),
                    emotion.primaryColor.copy(alpha = brightness * emotion.eyeGlowIntensity),
                    emotion.secondaryColor.copy(alpha = brightness * 0.7f * emotion.eyeGlowIntensity),
                    emotion.primaryColor.copy(alpha = brightness * 0.4f * emotion.eyeGlowIntensity)
                ),
                startY = y,
                endY = y + barHeight
            )

            // Multi-layer glow effect
            val glowIntensity = brightness * emotion.eyeGlowIntensity

            // Outer glow
            drawRoundRect(
                color = emotion.primaryColor.copy(alpha = 0.2f * glowIntensity),
                topLeft = Offset(x - 4, y - 4),
                size = Size(actualBarWidth + 8, barHeight + 8),
                cornerRadius = CornerRadius(6f, 6f)
            )

            // Mid glow
            drawRoundRect(
                color = emotion.primaryColor.copy(alpha = 0.4f * glowIntensity),
                topLeft = Offset(x - 2, y - 2),
                size = Size(actualBarWidth + 4, barHeight + 4),
                cornerRadius = CornerRadius(5f, 5f)
            )

            // Main bar with gradient
            drawRoundRect(
                brush = barGradient,
                topLeft = Offset(x, y),
                size = Size(actualBarWidth, barHeight),
                cornerRadius = CornerRadius(4f, 4f)
            )

            // Top highlight
            drawRoundRect(
                color = Color.White.copy(alpha = 0.5f * brightness),
                topLeft = Offset(x, y),
                size = Size(actualBarWidth, barHeight * 0.25f),
                cornerRadius = CornerRadius(4f, 4f)
            )

            // Bottom shadow/depth
            drawRoundRect(
                color = Color.Black.copy(alpha = 0.3f),
                topLeft = Offset(x, y + barHeight * 0.8f),
                size = Size(actualBarWidth, barHeight * 0.2f),
                cornerRadius = CornerRadius(4f, 4f)
            )

            // Energy core line for ANGRY
            if (emotion == Emotion.ANGRY && heightMultiplier > 0.7f) {
                drawRoundRect(
                    color = Color.White.copy(alpha = 0.8f * intensityPulse),
                    topLeft = Offset(x + actualBarWidth * 0.4f, y),
                    size = Size(actualBarWidth * 0.2f, barHeight),
                    cornerRadius = CornerRadius(2f, 2f)
                )
            }
        }

        // Energy wave overlay for ANGRY emotion
        if (emotion == Emotion.ANGRY) {
            val waveY = canvasHeight / 2
            val waveAmplitude = 15f * intensityPulse

            for (i in 0 until canvasWidth.toInt() step 3) {
                val waveOffset = sin(Math.toRadians((animationTime * 4 + i * 2).toDouble())).toFloat()
                val y = waveY + waveOffset * waveAmplitude

                drawCircle(
                    color = emotion.primaryColor.copy(alpha = 0.3f * intensityPulse),
                    radius = 1.5f,
                    center = Offset(i.toFloat(), y)
                )
            }
        }
    }
}