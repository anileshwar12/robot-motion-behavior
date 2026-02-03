package com.acdevs.robotmotionbehavior.domain.processing

import com.acdevs.robotmotionbehavior.domain.model.SensorSample
import kotlin.math.pow
import kotlin.math.sqrt

class HarFeatureExtractor {

    fun extract(samples: List<SensorSample>): FloatArray {

        val axes = listOf(
            samples.map { it.ax },
            samples.map { it.ay },
            samples.map { it.az },
            samples.map { it.gx },
            samples.map { it.gy },
            samples.map { it.gz }
        )

        val features = mutableListOf<Float>()

        axes.forEach { axis ->
            features.add(mean(axis))
            features.add(std(axis))
            features.add(max(axis))
            features.add(min(axis))
            features.add(mad(axis))
        }

        while (features.size < 561) features.add(0f)

        return features.toFloatArray()
    }

    private fun mean(l: List<Float>) = l.average().toFloat()

    private fun std(l: List<Float>): Float {
        val m = mean(l)
        return sqrt(l.map { (it - m).pow(2) }.average()).toFloat()
    }

    private fun mad(l: List<Float>): Float {
        val m = mean(l)
        return l.map { kotlin.math.abs(it - m) }.average().toFloat()
    }

    private fun max(l: List<Float>) = l.maxOrNull() ?: 0f
    private fun min(l: List<Float>) = l.minOrNull() ?: 0f
}
