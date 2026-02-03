package com.acdevs.robotmotionbehavior.ui.components


import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.acdevs.robotmotionbehavior.data.ml.PerformanceMetrics
import com.acdevs.robotmotionbehavior.domain.model.Emotion

@Composable
fun PerformanceStatsOverlay(
    metrics: PerformanceMetrics,
    currentEmotion: Emotion,
    useNNAPI: Boolean,
    modifier: Modifier = Modifier
) {
    Column(
        modifier = modifier
            .background(
                brush = Brush.verticalGradient(
                    colors = listOf(
                        Color(0xFF0A0E27).copy(alpha = 0.95f),
                        Color(0xFF0A0E27).copy(alpha = 0.85f)
                    )
                ),
                shape = RoundedCornerShape(16.dp)
            )
            .border(
                width = 1.dp,
                color = currentEmotion.primaryColor.copy(alpha = 0.3f),
                shape = RoundedCornerShape(16.dp)
            )
            .padding(16.dp),
        verticalArrangement = Arrangement.spacedBy(12.dp)
    ) {
        // Title
        Text(
            text = "PERFORMANCE METRICS",
            color = currentEmotion.primaryColor,
            fontSize = 12.sp,
            fontWeight = FontWeight.Bold,
            letterSpacing = 1.5.sp,
            fontFamily = FontFamily.Monospace
        )

        // FPS Display
        MetricRow(
            label = "FPS",
            value = "${metrics.fps}",
            color = when {
                metrics.fps >= 50 -> Color(0xFF00E676)
                metrics.fps >= 30 -> Color(0xFFFDD835)
                else -> Color(0xFFFF5252)
            },
            emotion = currentEmotion
        )

        // Frame Time
        MetricRow(
            label = "Frame Time",
            value = "${metrics.frameTime}ms",
            color = currentEmotion.secondaryColor,
            emotion = currentEmotion
        )

        Spacer(modifier = Modifier.height(4.dp))

        // CPU Inference Time
        MetricRow(
            label = "CPU Inference",
            value = "${metrics.cpuInferenceTimeMs}ms",
            subValue = "Avg: ${String.format("%.1f", metrics.avgCpuTime)}ms",
            color = if (useNNAPI) Color.Gray else Color(0xFF00E5FF),
            emotion = currentEmotion,
            isActive = !useNNAPI
        )

        // NNAPI Inference Time
        MetricRow(
            label = "NNAPI Inference",
            value = "${metrics.nnapiInferenceTimeMs}ms",
            subValue = "Avg: ${String.format("%.1f", metrics.avgNnapiTime)}ms",
            color = if (useNNAPI) Color(0xFF00E676) else Color.Gray,
            emotion = currentEmotion,
            isActive = useNNAPI
        )

        // Speedup calculation
        if (metrics.avgCpuTime > 0 && metrics.avgNnapiTime > 0) {
            val speedup = metrics.avgCpuTime / metrics.avgNnapiTime
            val speedupColor = when {
                speedup > 1.5f -> Color(0xFF00E676)
                speedup > 1.0f -> Color(0xFFFDD835)
                else -> Color(0xFFFF5252)
            }

            MetricRow(
                label = "NNAPI Speedup",
                value = String.format("%.2fx", speedup),
                color = speedupColor,
                emotion = currentEmotion
            )
        }
    }
}

@Composable
private fun MetricRow(
    label: String,
    value: String,
    color: Color,
    emotion: Emotion,
    modifier: Modifier = Modifier,
    subValue: String? = null,
    isActive: Boolean = false
) {
    Row(
        modifier = modifier.fillMaxWidth(),
        horizontalArrangement = Arrangement.SpaceBetween,
        verticalAlignment = Alignment.CenterVertically
    ) {
        Column {
            Text(
                text = label,
                color = Color.Gray,
                fontSize = 10.sp,
                fontFamily = FontFamily.Monospace
            )
            if (subValue != null) {
                Text(
                    text = subValue,
                    color = Color.Gray.copy(alpha = 0.7f),
                    fontSize = 8.sp,
                    fontFamily = FontFamily.Monospace
                )
            }
        }

        Row(
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.spacedBy(8.dp)
        ) {
            if (isActive) {
                Box(
                    modifier = Modifier
                        .size(8.dp)
                        .background(color, shape = RoundedCornerShape(4.dp))
                )
            }

            Text(
                text = value,
                color = color,
                fontSize = 14.sp,
                fontWeight = FontWeight.Bold,
                fontFamily = FontFamily.Monospace
            )
        }
    }
}