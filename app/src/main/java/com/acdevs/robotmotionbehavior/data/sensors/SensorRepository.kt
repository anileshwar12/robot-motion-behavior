package com.acdevs.robotmotionbehavior.data.sensors

import android.content.Context
import android.hardware.Sensor
import android.hardware.SensorEvent
import android.hardware.SensorEventListener
import android.hardware.SensorManager
import com.acdevs.robotmotionbehavior.domain.model.SensorSample
import kotlinx.coroutines.channels.awaitClose
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.callbackFlow

class SensorRepository(context: Context) {

    private val sensorManager =
        context.getSystemService(Context.SENSOR_SERVICE) as SensorManager

    private val accelSensor = sensorManager.getDefaultSensor(Sensor.TYPE_ACCELEROMETER)
    private val gyroSensor = sensorManager.getDefaultSensor(Sensor.TYPE_GYROSCOPE)

    val sensorFlow: Flow<SensorSample> = callbackFlow {

        var ax = 0f; var ay = 0f; var az = 0f
        var gx = 0f; var gy = 0f; var gz = 0f

        val listener = object : SensorEventListener {
            override fun onSensorChanged(event: SensorEvent) {
                when (event.sensor.type) {

                    Sensor.TYPE_ACCELEROMETER -> {
                        ax = event.values[0]
                        ay = event.values[1]
                        az = event.values[2]
                    }

                    Sensor.TYPE_GYROSCOPE -> {
                        gx = event.values[0]
                        gy = event.values[1]
                        gz = event.values[2]
                    }
                }

                // Emit combined sample whenever we have updated values
                trySend(
                    SensorSample(
                        ax = ax, ay = ay, az = az,
                        gx = gx, gy = gy, gz = gz
                    )
                )
            }

            override fun onAccuracyChanged(sensor: Sensor?, accuracy: Int) = Unit
        }

        // 50Hz sampling rate (SENSOR_DELAY_GAME ≈ 50Hz)
        sensorManager.registerListener(
            listener,
            accelSensor,
            SensorManager.SENSOR_DELAY_GAME
        )

        sensorManager.registerListener(
            listener,
            gyroSensor,
            SensorManager.SENSOR_DELAY_GAME
        )

        awaitClose {
            sensorManager.unregisterListener(listener)
        }
    }
}
