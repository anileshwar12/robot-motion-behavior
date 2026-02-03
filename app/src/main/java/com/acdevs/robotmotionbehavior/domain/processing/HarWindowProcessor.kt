package com.acdevs.robotmotionbehavior.domain.processing

import com.acdevs.robotmotionbehavior.domain.model.SensorSample


class HarWindowProcessor(
    private val extractor: HarFeatureExtractor
) {

    private val window = ArrayDeque<SensorSample>()
    private val WINDOW_SIZE = 128

    fun addSample(sample: SensorSample): FloatArray? {
        window.addLast(sample)

        if (window.size < WINDOW_SIZE) return null

        if (window.size > WINDOW_SIZE) {
            window.removeFirst()
        }

        return extractor.extract(window.toList())
    }
}
