# Robot Motion Behavior

An Android app featuring a vector-drawn robot face that reacts to real phone motion using on-device machine learning.

---

## What It Does

The robot responds emotionally to how you move your phone:

- **Move** the phone → Robot becomes curious and active
- **Keep it still** → Robot stays idle
- **Lay it flat** → Robot falls asleep

All processing happens **locally on your device** — no internet required.

---

## How It Works

The app uses:

- **Accelerometer + Gyroscope** to capture phone motion
- **TensorFlow Lite** to classify motion in real-time
- **Jetpack Compose** for smooth vector animations
- **MVVM architecture** for clean separation of concerns

The pipeline: **Sensors → Feature Extraction → ML Model → Robot Emotion → Animation**

---

## Tech Stack

- **Language:** Kotlin
- **UI:** Jetpack Compose with Canvas-based vector graphics
- **ML:** TensorFlow Lite (on-device inference)
- **Architecture:** MVVM with clean architecture principles
- **Sensors:** Android SensorManager (Accelerometer, Gyroscope)

---

## Project Structure

```
app/
├── data/
│   ├── sensors/          # Sensor data collection
│   └── ml/               # TFLite model runner
├── domain/
│   ├── processing/       # Feature extraction from sensor data
│   └── behavior/         # Motion → Emotion mapping logic
├── ui/
│   ├── components/       # Robot face vector graphics
│   └── screen/           # Main Compose UI
└── viewmodel/            # RobotViewModel (state management)
```

---

## Motion Classes

The model recognizes three motion states:

| Motion | Activities | Robot Emotion |
|--------|-----------|---------------|
| **MOVE** | Walking, movement | Curious / Active |
| **STILL** | Standing, sitting | Idle |
| **REST** | Lying down | Sleepy |

---

## Setup

1. Clone this repository
2. Open in Android Studio
3. Ensure `har_model_android.tflite` is in `app/src/main/assets/`
4. Run on a **physical Android device** (emulator won't provide real motion data)
5. Move your phone and watch the robot react!

---

## Dataset & Model

The model is trained on the **UCI Human Activity Recognition Dataset** using smartphone sensor data.

- **Input:** 561 engineered features from accelerometer and gyroscope
- **Output:** Motion classification (MOVE, STILL, REST)
- **Format:** TensorFlow Lite (`.tflite`)

The app replicates the dataset's feature engineering pipeline on-device to ensure compatibility.

📚 [UCI HAR Dataset](https://archive.ics.uci.edu/ml/datasets/human+activity+recognition+using+smartphones)

---

## Key Dependencies

```gradle
implementation("org.tensorflow:tensorflow-lite:2.14.0")
```

No additional ML libraries or custom ops required — just the standard TFLite runtime.

---

## Resources

- [TensorFlow Lite Documentation](https://www.tensorflow.org/lite)
- [Android Sensors Guide](https://developer.android.com/guide/topics/sensors/sensors_overview)
- [Jetpack Compose Graphics](https://developer.android.com/jetpack/compose/graphics)
- [UCI HAR Dataset](https://archive.ics.uci.edu/ml/datasets/human+activity+recognition+using+smartphones)

---

## Features

✅ Fully offline, on-device ML inference  
✅ Real-time sensor processing  
✅ Smooth vector-based animations  
✅ Clean MVVM architecture  
✅ No external dependencies beyond TFLite  

---

## Requirements

- Android device with accelerometer and gyroscope
- Android Studio Arctic Fox or newer
- Minimum SDK: 24 (Android 7.0)

---
