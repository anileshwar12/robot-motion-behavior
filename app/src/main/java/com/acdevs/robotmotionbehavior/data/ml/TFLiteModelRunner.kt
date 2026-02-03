package com.acdevs.robotmotionbehavior.data.ml

import android.content.Context
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext
import org.tensorflow.lite.Interpreter
import java.io.FileInputStream
import java.nio.MappedByteBuffer
import java.nio.channels.FileChannel

class TFLiteRunner(context: Context) {

    private val cpuInterpreter: Interpreter
    private val nnapiInterpreter: Interpreter

    private val movingAvgCpu = MovingAverage(20)
    private val movingAvgNnapi = MovingAverage(20)

    init {
        val modelBuffer = loadModelFile(context)

        // CPU Interpreter
        val cpuOptions = Interpreter.Options().apply {
            setNumThreads(4)
        }
        cpuInterpreter = Interpreter(modelBuffer, cpuOptions)

        // NNAPI Interpreter
        val nnapiOptions = Interpreter.Options().apply {
            setUseNNAPI(true)
            setNumThreads(4)
        }
        nnapiInterpreter = Interpreter(loadModelFile(context), nnapiOptions)
    }

    private fun loadModelFile(context: Context): MappedByteBuffer {
        val fileDescriptor = context.assets.openFd("har_model_android.tflite")
        val inputStream = FileInputStream(fileDescriptor.fileDescriptor)
        val fileChannel = inputStream.channel

        return fileChannel.map(
            FileChannel.MapMode.READ_ONLY,
            fileDescriptor.startOffset,
            fileDescriptor.declaredLength
        )
    }

    suspend fun runInference(
        features: FloatArray,
        useNNAPI: Boolean = false
    ): InferenceResult = withContext(Dispatchers.Default) {

        val interpreter = if (useNNAPI) nnapiInterpreter else cpuInterpreter
        val processorType = if (useNNAPI) ProcessorType.NNAPI else ProcessorType.CPU

        android.util.Log.d(
            "FEATURE_DEBUG",
            "First20=${features.take(20)} | Sum=${features.sum()}"
        )

        val input = arrayOf(features)
        val output = Array(1) { FloatArray(3) }

        val startTime = System.currentTimeMillis()
        interpreter.run(input, output)
        val inferenceTime = System.currentTimeMillis() - startTime

        if (useNNAPI) movingAvgNnapi.add(inferenceTime)
        else movingAvgCpu.add(inferenceTime)

        val probabilities = output[0]

        android.util.Log.d(
            "ML_OUTPUT",
            "Probs -> STILL=${probabilities[0]} MOVE=${probabilities[1]} REST=${probabilities[2]}"
        )

        val maxIndex = probabilities.indices.maxByOrNull { probabilities[it] } ?: 0
        val label = ModelLabels.labels[maxIndex]
        val confidence = probabilities[maxIndex]

        android.util.Log.d(
            "ML_DECISION",
            "Label=$label Confidence=$confidence Inference=${inferenceTime}ms"
        )

        val probabilityMap = ModelLabels.labels.zip(probabilities.toList()).toMap()

        InferenceResult(
            label = label,
            confidence = confidence,
            allProbabilities = probabilityMap,
            inferenceTimeMs = inferenceTime,
            processorType = processorType
        )
    }


    fun getAverageTimes(): Pair<Float, Float> {
        return Pair(movingAvgCpu.average(), movingAvgNnapi.average())
    }

    fun close() {
        cpuInterpreter.close()
        nnapiInterpreter.close()
    }
}

private class MovingAverage(private val windowSize: Int) {
    private val values = mutableListOf<Long>()

    fun add(value: Long) {
        values.add(value)
        if (values.size > windowSize) {
            values.removeAt(0)
        }
    }

    fun average(): Float {
        return if (values.isEmpty()) 0f else values.average().toFloat()
    }
}