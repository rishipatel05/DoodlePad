
package com.example.doodlepad

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

class MainActivity : ComponentActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        setContent {
            MaterialTheme(
                colorScheme = lightColorScheme()
            ) {
                DoodleApp()
            }
        }
    }
}

@Composable
fun DoodleApp() {

    var brushColor by remember {
        mutableStateOf(Color.Black)
    }

    var brushSize by remember {
        mutableStateOf(8f)
    }

    // Track whether the eraser is selected.
    var isEraser by remember {
        mutableStateOf(false)
    }

    val strokes = remember {
        mutableStateListOf<DrawingStroke>()
    }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(Color(0xFFF5F5FC))
            .safeDrawingPadding()
            .padding(16.dp)
    ) {

        Text(
            text = "DoodlePad",
            fontSize = 30.sp
        )

        Spacer(modifier = Modifier.height(16.dp))

        ToolPanel(
            brushColor = brushColor,
            brushSize = brushSize,
            isEraser = isEraser,
            canUndo = strokes.isNotEmpty(),

            onColorChange = {
                brushColor = it
                isEraser = false
            },

            onSizeChange = {
                brushSize = it
            },

            onDraw = {
                isEraser = false
            },

            onErase = {
                isEraser = true
            },

            onUndo = {
                if (strokes.isNotEmpty()) {
                    strokes.removeAt(strokes.lastIndex)
                }
            },

            onClear = {
                strokes.clear()
            }
        )

        Spacer(modifier = Modifier.height(16.dp))

        DrawingCanvas(
            modifier = Modifier
                .fillMaxWidth()
                .weight(1f),

            strokes = strokes,

            brushColor = if (isEraser)
                Color.White
            else
                brushColor,

            brushSize = brushSize,

            onStrokeFinished = {
                strokes.add(it)
            }
        )
    }
}
