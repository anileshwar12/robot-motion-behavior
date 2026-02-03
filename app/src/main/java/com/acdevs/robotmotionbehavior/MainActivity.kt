package com.acdevs.robotmotionbehavior

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.activity.viewModels
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.ui.Modifier
import com.acdevs.robotmotionbehavior.ui.screen.RobotScreen
import com.acdevs.robotmotionbehavior.ui.theme.RobotMotionBehaviorTheme
import com.acdevs.robotmotionbehavior.viewmodel.RobotViewModel
import com.acdevs.robotmotionbehavior.viewmodel.RobotViewModelFactory

class MainActivity : ComponentActivity() {

    private val viewModel: RobotViewModel by viewModels {
        RobotViewModelFactory(applicationContext)
    }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()

        setContent {
            RobotMotionBehaviorTheme {
                Surface(
                    modifier = Modifier.fillMaxSize(),
                    color = MaterialTheme.colorScheme.background
                ) {
                    RobotScreen(viewModel = viewModel)
                }
            }
        }
    }
}
