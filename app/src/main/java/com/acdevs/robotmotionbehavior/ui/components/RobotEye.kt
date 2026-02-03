package com.acdevs.robotmotionbehavior.ui.components

import androidx.compose.animation.core.*
import androidx.compose.foundation.Canvas
import androidx.compose.foundation.layout.size
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.drawscope.Stroke
import androidx.compose.ui.unit.dp
import com.acdevs.robotmotionbehavior.domain.model.Emotion
import kotlin.math.PI
import kotlin.math.cos
import kotlin.math.sin

@Composable
fun RobotEye(
    emotion: Emotion,
    isLeft: Boolean,
    modifier: Modifier = Modifier
) {
    val infiniteTransition = rememberInfiniteTransition(label = "eye")

    val pulse by infiniteTransition.animateFloat(
        0.9f, 1.1f,
        infiniteRepeatable(
            tween((800 / emotion.animationSpeed).toInt()),
            RepeatMode.Reverse
        ), label = ""
    )

    Canvas(modifier = modifier.size(140.dp)) {
        val center = Offset(size.width / 2, size.height / 2)
        val radius = size.minDimension / 2.5f * pulse

        // Outer ring
        drawCircle(
            color = emotion.primaryColor.copy(alpha = 0.8f),
            radius = radius,
            center = center,
            style = Stroke(width = 6f)
        )

        // Inner glow
        drawCircle(
            color = emotion.secondaryColor.copy(alpha = 0.5f),
            radius = radius * 0.6f,
            center = center
        )

        // Core
        drawCircle(
            color = Color.White,
            radius = radius * 0.2f,
            center = center
        )
    }
}
