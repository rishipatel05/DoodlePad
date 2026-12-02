package com.example.doodlepad

import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Color

// Represents one continuous drawing stroke.
data class DrawingStroke(
    val points: List<Offset>,
    val color: Color,
    val width: Float
)