package com.acdevs.robotmotionbehavior.viewmodel

import android.content.Context
import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import com.acdevs.robotmotionbehavior.data.ml.TFLiteRunner
import com.acdevs.robotmotionbehavior.data.sensors.SensorRepository

class RobotViewModelFactory(
    private val context: Context
) : ViewModelProvider.Factory {

    @Suppress("UNCHECKED_CAST")
    override fun <T : ViewModel> create(modelClass: Class<T>): T {

        val sensors = SensorRepository(context)
        val mlRunner = TFLiteRunner(context)

        return RobotViewModel(
            sensors,
            mlRunner
        ) as T
    }
}
