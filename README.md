# DoodlePad

## Overview

DoodlePad is a simple Android drawing application developed using Kotlin and Jetpack Compose. The application allows users to create freehand drawings and customize their brush settings using an interactive tool panel.

This project was developed for a mobile computing course to explore Android development, declarative user interfaces, state management, canvas drawing, and touch interactions.

## Features

- Freehand drawing using touch gestures
- Six selectable brush colors
- Adjustable brush thickness from 2 to 40 dp
- Real-time drawing updates
- Clear canvas functionality
- Confirmation before clearing a drawing
- Visual indicators for selected tools and colors

## Bonus Features

### Undo

The undo feature allows users to remove their most recent drawing stroke without clearing the entire canvas.

### Eraser

The eraser allows users to remove specific portions of their drawings. Eraser strokes can also be reversed using the undo feature.

## Technologies Used

- Kotlin
- Jetpack Compose
- Material 3
- Android Studio
- Android SDK
- Gradle
- Git and GitHub

## Project Structure

- MainActivity.kt: Contains the main application layout and state management.
- DrawingStroke.kt: Stores drawing coordinates, brush colors, and stroke thickness.
- DrawingCanvas.kt: Handles touch gestures and renders drawings using Compose Canvas.
- ToolPanel.kt: Provides brush color, brush size, and drawing tool controls.

## How to Run

1. Clone this repository:

   `git clone https://github.com/rishipatel05/DoodlePad.git`

2. Open Android Studio.
3. Select Open and navigate to the DoodlePad project folder.
4. Allow Gradle to synchronize and download the required dependencies.
5. Start an Android emulator or connect a physical Android device.
6. Click the Run button in Android Studio.

The application does not require API keys or additional third-party libraries.

## How It Works

The application uses Jetpack Compose's Canvas composable to display drawings and pointer input APIs to detect touch interactions.

Each drawing gesture is stored as a DrawingStroke object containing its coordinates, color, and thickness. Completed strokes are stored using mutableStateListOf, allowing Compose to update the drawing surface automatically whenever the state changes.

Brush settings are stored using mutableStateOf. Changing the brush color or size affects future strokes without changing existing drawings.

The undo feature removes the most recent stroke from the list. The eraser uses white strokes to match the canvas background.

## Limitations

Drawings are stored in memory and are not permanently saved when the application closes or the activity is recreated.

The eraser uses white strokes rather than transparent pixel removal.

## References

- Jetpack Compose Tutorial: https://developer.android.com/develop/ui/compose/tutorial
- Compose Lists: https://developer.android.com/develop/ui/compose/lists
- Touch Input and Gestures: https://developer.android.com/develop/ui/compose/touch-input/pointer-input/understand-gestures
- Compose Phases: https://developer.android.com/develop/ui/compose/phases
- Drawing in Compose: https://developer.android.com/develop/ui/compose/graphics/draw/overview
- State in Compose: https://developer.android.com/develop/ui/compose/state
- ChatGPT: Used to assist with project planning and documentation.