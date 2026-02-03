package com.acdevs.robotmotionbehavior.domain.behavior

import com.acdevs.robotmotionbehavior.domain.model.Emotion

class RoboBrain {
    fun mapLabelToEmotion(label: String): Emotion {
        return when(label){
            "MOVE" -> Emotion.ANGRY
            "REST" -> Emotion.SLEEP
            else -> Emotion.IDLE
        }
    }
}
