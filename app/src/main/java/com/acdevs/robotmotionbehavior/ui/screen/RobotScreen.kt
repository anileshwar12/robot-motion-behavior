package com.acdevs.robotmotionbehavior.ui.screen

import androidx.compose.animation.AnimatedVisibility
import androidx.compose.animation.fadeIn
import androidx.compose.animation.fadeOut
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import com.acdevs.robotmotionbehavior.domain.model.Emotion
import com.acdevs.robotmotionbehavior.ui.components.*
import com.acdevs.robotmotionbehavior.viewmodel.RobotViewModel

@Composable
fun RobotScreen(viewModel: RobotViewModel) {

    val emotion by viewModel.currentEmotion.collectAsState()
    val result by viewModel.inferenceResult.collectAsState()
    val useNNAPI by viewModel.useNNAPI.collectAsState()

    var showStats by remember { mutableStateOf(true) }

    Box(
        Modifier
            .fillMaxSize()
            .background(Color.Black)
    ) {

        RobotFace(
            emotion = emotion,
            modifier = Modifier.fillMaxSize()
        )

        TopStatusBar(
            emotion = emotion,
            modifier = Modifier.align(Alignment.TopCenter)
        )

        AnimatedVisibility(
            visible = showStats,
            enter = fadeIn(),
            exit = fadeOut(),
            modifier = Modifier
                .align(Alignment.TopEnd)
                .padding(16.dp)
        ) {
            InferenceResultDisplay(
                inferenceResult = result,
                currentEmotion = emotion,
                modifier = Modifier.width(280.dp)
            )
        }

        BottomControlPanel(
            useNNAPI = useNNAPI,
            onToggleProcessor = { viewModel.toggleProcessor() },
            onToggleStats = { showStats = !showStats },
            modifier = Modifier
                .align(Alignment.BottomCenter)
                .padding(16.dp)
        )
    }
}

@Composable
private fun TopStatusBar(
    emotion: Emotion,
    modifier: Modifier = Modifier
) {
    Card(modifier = modifier.padding(16.dp)) {
        Text(
            text = "EMOTION: ${emotion.displayName}",
            modifier = Modifier.padding(20.dp),
            color = emotion.primaryColor
        )
    }
}

@Composable
private fun BottomControlPanel(
    useNNAPI: Boolean,
    onToggleProcessor: () -> Unit,
    onToggleStats: () -> Unit,
    modifier: Modifier = Modifier
) {
    Card(modifier = modifier) {
        Row(
            modifier = Modifier.padding(16.dp),
            horizontalArrangement = Arrangement.spacedBy(16.dp)
        ) {
            Button(onClick = onToggleProcessor) {
                Text(if (useNNAPI) "Using NNAPI" else "Using CPU")
            }
            Button(onClick = onToggleStats) {
                Text("Stats")
            }
        }
    }
}
