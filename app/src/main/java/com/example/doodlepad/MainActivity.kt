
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

    // Store completed drawing strokes in Compose state.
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

        DrawingCanvas(
            modifier = Modifier
                .fillMaxWidth()
                .weight(1f),

            strokes = strokes,
            brushColor = Color.Black,
            brushSize = 8f,

            onStrokeFinished = {
                strokes.add(it)
            }
        )
    }
}
