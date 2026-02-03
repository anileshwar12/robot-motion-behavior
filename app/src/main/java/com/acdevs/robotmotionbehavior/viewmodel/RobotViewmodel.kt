package com.acdevs.robotmotionbehavior.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.acdevs.robotmotionbehavior.data.ml.InferenceResult
import com.acdevs.robotmotionbehavior.data.ml.TFLiteRunner
import com.acdevs.robotmotionbehavior.data.sensors.SensorRepository
import com.acdevs.robotmotionbehavior.domain.behavior.RoboBrain
import com.acdevs.robotmotionbehavior.domain.model.Emotion
import com.acdevs.robotmotionbehavior.domain.model.SensorSample
import com.acdevs.robotmotionbehavior.domain.processing.HarFeatureExtractor
import com.acdevs.robotmotionbehavior.domain.processing.HarWindowProcessor
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch

class RobotViewModel(
    private val sensors: SensorRepository,
    private val mlRunner: TFLiteRunner
) : ViewModel() {

    private val roboBrain = RoboBrain()

    private val extractor = HarFeatureExtractor()
    private val windowProcessor = HarWindowProcessor(extractor)

    private val _currentEmotion = MutableStateFlow(Emotion.IDLE)
    val currentEmotion: StateFlow<Emotion> = _currentEmotion.asStateFlow()

    private val _inferenceResult = MutableStateFlow<InferenceResult?>(null)
    val inferenceResult: StateFlow<InferenceResult?> = _inferenceResult.asStateFlow()

    private val _useNNAPI = MutableStateFlow(false)
    val useNNAPI: StateFlow<Boolean> = _useNNAPI.asStateFlow()

    init {
        startSensorPipeline()
    }

    private fun startSensorPipeline() {
        viewModelScope.launch {
            sensors.sensorFlow.collect { sample ->

                // 🔥 Sliding window logic happens here
                val features = windowProcessor.addSample(sample)

                if (features != null) {
                    val result = mlRunner.runInference(
                        features,
                        useNNAPI = _useNNAPI.value
                    )

                    _inferenceResult.value = result

                    val newEmotion = roboBrain.mapLabelToEmotion(result.label)
                    _currentEmotion.value = newEmotion
                }
            }
        }
    }

    fun toggleProcessor() {
        _useNNAPI.value = !_useNNAPI.value
    }

    override fun onCleared() {
        super.onCleared()
        mlRunner.close()
    }
}
