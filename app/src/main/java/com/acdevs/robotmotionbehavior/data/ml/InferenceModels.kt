package com.acdevs.robotmotionbehavior.data.ml

data class InferenceResult(
    val label: String,
    val confidence: Float,
    val allProbabilities: Map<String, Float>,
    val inferenceTimeMs: Long,
    val processorType: ProcessorType
)

enum class ProcessorType {
    CPU,
    NNAPI
}

data class PerformanceMetrics(
    val cpuInferenceTimeMs: Long = 0,
    val nnapiInferenceTimeMs: Long = 0,
    val fps: Int = 0,
    val frameTime: Long = 0,
    val avgCpuTime: Float = 0f,
    val avgNnapiTime: Float = 0f
)