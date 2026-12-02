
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
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

// Application theme colors.
val DoodlePurple = Color(0xFF7951B7)
val DoodleBackground = Color(0xFFF5F5FC)

class MainActivity : ComponentActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        setContent {

            MaterialTheme(
                colorScheme = lightColorScheme(
                    primary = DoodlePurple,
                    background = DoodleBackground
                )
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

    var isEraser by remember {
        mutableStateOf(false)
    }

    var showClearDialog by remember {
        mutableStateOf(false)
    }

    // Store all completed strokes.
    val strokes = remember {
        mutableStateListOf<DrawingStroke>()
    }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(DoodleBackground)
            .safeDrawingPadding()
            .padding(16.dp)
    ) {

        Text(
            text = "DoodlePad",
            fontSize = 30.sp,
            fontWeight = FontWeight.Bold,
            color = DoodlePurple
        )

        Text(
            text = "Your space to get creative",
            fontSize = 14.sp,
            color = Color(0xFF736C85)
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
                if (strokes.isNotEmpty()) {
                    showClearDialog = true
                }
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

    // Confirm before clearing the entire drawing.
    if (showClearDialog) {

        AlertDialog(
            onDismissRequest = {
                showClearDialog = false
            },

            title = {
                Text("Clear Canvas?")
            },

            text = {
                Text(
                    "This will remove your entire drawing. " +
                            "Are you sure you want to continue?"
                )
            },

            confirmButton = {

                TextButton(
                    onClick = {
                        strokes.clear()
                        showClearDialog = false
                    }
                ) {
                    Text("Clear")
                }
            },

            dismissButton = {

                TextButton(
                    onClick = {
                        showClearDialog = false
                    }
                ) {
                    Text("Cancel")
                }
            }
        )
    }
}
