# 🚦 Signal Light Project

An Android application that simulates a realistic traffic signal with animated lights and countdown timer.

## 📱 Overview

Signal Light Project is a native Android application built with Kotlin that displays an interactive traffic light simulation. The app features smooth animations, a countdown timer, and follows standard traffic light timing patterns.

## ✨ Features

- **Realistic Traffic Light Animation**: Fully animated traffic signal with RED, YELLOW, and GREEN lights
- **Countdown Timer**: Visual countdown display showing remaining time for each light
- **Custom View Implementation**: Built using Android's Canvas API for smooth, efficient rendering
- **Automatic Cycling**: Lights automatically transition in a realistic sequence
- **Responsive Design**: Adapts to different screen sizes while maintaining proper proportions
- **Coroutine-Based Animation**: Utilizes Kotlin Coroutines for smooth, non-blocking animations

## 🎨 Light Sequence

The traffic light follows this timing pattern:
- 🔴 **Red Light**: 5 seconds
- 🟢 **Green Light**: 5 seconds  
- 🟡 **Yellow Light**: 5 seconds

The cycle repeats continuously while the app is running.

## 🛠️ Technical Details

### Built With
- **Language**: Kotlin
- **Min SDK**: API 24 (Android 7.0)
- **Target SDK**: API 36
- **Architecture**: Custom View with Canvas rendering
- **Concurrency**: Kotlin Coroutines

### Key Components
- **SignalLights.kt**: Custom View class that handles rendering and animation logic
- **MainActivity.kt**: Host activity with edge-to-edge display support
- **Canvas API**: For drawing traffic light components
- **Paint**: For customizing colors, styles, and text rendering

### Dependencies
```gradle
- AndroidX Core KTX
- AndroidX AppCompat
- Material Components
- Kotlin Coroutines (Core & Android)
- ConstraintLayout
```

## 📦 Installation

1. Clone the repository:
```bash
git clone https://github.com/yourusername/SignalLightProject.git
```

2. Open the project in Android Studio

3. Sync Gradle files

4. Run the app on an emulator or physical device (Android 7.0+)

## 🏗️ Project Structure

```
SignalLightProject/
├── app/
│   ├── src/
│   │   └── main/
│   │       ├── java/com/example/signallightproject/
│   │       │   ├── MainActivity.kt
│   │       │   └── SignalLights.kt
│   │       ├── res/
│   │       │   └── layout/
│   │       │       └── activity_main.xml
│   │       └── AndroidManifest.xml
│   └── build.gradle.kts
└── build.gradle.kts
```

## 🎯 How It Works

1. **Custom View**: The `SignalLights` class extends Android's `View` class and overrides `onDraw()` to render the traffic light
2. **Animation Loop**: A coroutine continuously cycles through light states with proper timing
3. **State Management**: The `TrafficLight` enum tracks the current active light (RED, YELLOW, or GREEN)
4. **Dynamic Sizing**: All dimensions are calculated proportionally based on screen size in `onSizeChanged()`
5. **Lifecycle Aware**: Animation starts/stops automatically when the view is attached/detached

## 🖼️ UI Components

- **Housing**: Gray rounded rectangle containing all lights
- **Traffic Lights**: Three circular lights (Red, Yellow, Green) with active/inactive states
- **Countdown Box**: Displays remaining seconds for the current light
- **Responsive Layout**: All elements scale proportionally to screen size

## 🔧 Customization

You can easily modify the timing by changing the countdown values in `SignalLights.kt`:

```kotlin
// Red light duration
for (i in 5 downTo 1) { ... }

// Green light duration  
for (i in 5 downTo 1) { ... }

// Yellow light duration
for (i in 5 downTo 1) { ... }
```

## 📄 License

This project is available for educational and personal use.

## 👨‍💻 Author

Created as a demonstration of Android custom views, Canvas API, and Kotlin Coroutines.

## 🤝 Contributing

Feel free to fork this project and submit pull requests with improvements!

## 📱 Screenshots

![](res/drawable/img.png)

---

**Note**: This is a demonstration project showcasing Android development techniques including custom views, Canvas drawing, and coroutine-based animations.

