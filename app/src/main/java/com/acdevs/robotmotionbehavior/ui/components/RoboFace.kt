package com.acdevs.robotmotionbehavior.ui.components

import androidx.compose.animation.core.*
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import com.acdevs.robotmotionbehavior.domain.model.Emotion

@Composable
fun RobotFace(
    emotion: Emotion,
    modifier: Modifier = Modifier
) {
    val infiniteTransition = rememberInfiniteTransition(label = "face")

    val glow by infiniteTransition.animateFloat(
        0.2f, 0.5f,
        infiniteRepeatable(
            tween((2500 / emotion.animationSpeed).toInt()),
            RepeatMode.Reverse
        ), label = ""
    )

    Box(
        modifier = modifier
            .fillMaxSize()
            .background(
                Brush.radialGradient(
                    colors = listOf(
                        emotion.primaryColor.copy(alpha = glow * 0.2f),
                        Color(0xFF0A0E27),
                        Color.Black
                    ),
                    center = Offset.Unspecified,
                    radius = 1500f
                )
            ),
        contentAlignment = Alignment.Center
    ) {
        Column(
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.spacedBy(28.dp)
        ) {
            Row(horizontalArrangement = Arrangement.spacedBy(100.dp)) {
                RobotEye(emotion = emotion, isLeft = true)
                RobotEye(emotion = emotion, isLeft = false)
            }

            RobotNose(emotion)

            RobotMouth(
                emotion = emotion,
                modifier = Modifier.padding(horizontal = 40.dp)
            )
        }
    }
}
