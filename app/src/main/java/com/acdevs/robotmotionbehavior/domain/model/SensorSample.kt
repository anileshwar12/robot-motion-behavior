package com.acdevs.robotmotionbehavior.domain.model

data class SensorSample(
    val ax: Float, val ay: Float, val az: Float,
    val gx: Float, val gy: Float, val gz: Float
)
