package com.acdevs.robotmotionbehavior.domain.model

import androidx.compose.ui.graphics.Color

enum class Emotion(
    val displayName: String,
    val primaryColor: Color,
    val secondaryColor: Color,
    val eyeGlowIntensity: Float,
    val animationSpeed: Float,
    val mouthBarCount: Int,
    val mouthBarMaxHeight: Float,
    val eyeOpenness: Float,
    val particleIntensity: Float,
    val energyLevel: Float
) {
    ANGRY(
        displayName = "Angry",
        primaryColor = Color(0xFFFF3D00),
        secondaryColor = Color(0xFFFF6E40),
        eyeGlowIntensity = 1.0f,
        animationSpeed = 2.5f,
        mouthBarCount = 12,
        mouthBarMaxHeight = 1.0f,
        eyeOpenness = 1.0f,
        particleIntensity = 1.5f,
        energyLevel = 1.0f
    ),

    IDLE(
        displayName = "Idle",
        primaryColor = Color(0xFF00E5FF),
        secondaryColor = Color(0xFF00B8D4),
        eyeGlowIntensity = 0.6f,
        animationSpeed = 1.0f,
        mouthBarCount = 8,
        mouthBarMaxHeight = 0.5f,
        eyeOpenness = 1.0f,
        particleIntensity = 0.5f,
        energyLevel = 0.5f
    ),

    SLEEP(
        displayName = "Sleep",
        primaryColor = Color(0xFF7C4DFF),
        secondaryColor = Color(0xFF9575CD),
        eyeGlowIntensity = 0.2f,
        animationSpeed = 0.5f,
        mouthBarCount = 5,
        mouthBarMaxHeight = 0.2f,
        eyeOpenness = 0.2f,
        particleIntensity = 0.2f,
        energyLevel = 0.1f
    )
}