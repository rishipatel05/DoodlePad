
package com.example.doodlepad

import androidx.compose.foundation.Canvas
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.gestures.awaitEachGesture
import androidx.compose.foundation.gestures.awaitFirstDown
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.StrokeCap
import androidx.compose.ui.input.pointer.pointerInput
import androidx.compose.ui.unit.dp

@Composable
fun DrawingCanvas(
    modifier: Modifier = Modifier,
    strokes: List<DrawingStroke>,
    brushColor: Color,
    brushSize: Float,
    onStrokeFinished: (DrawingStroke) -> Unit
) {

    var currentStroke by remember {
        mutableStateOf<DrawingStroke?>(null)
    }

    // Keep brush settings updated during touch interactions.
    val latestColor by rememberUpdatedState(brushColor)
    val latestSize by rememberUpdatedState(brushSize)
    val latestOnStrokeFinished by rememberUpdatedState(
        onStrokeFinished
    )

    Canvas(
        modifier = modifier
            .clip(RoundedCornerShape(12.dp))
            .background(Color.White)
            .border(
                1.dp,
                Color.LightGray,
                RoundedCornerShape(12.dp)
            )
            .pointerInput(Unit) {

                awaitEachGesture {

                    val down = awaitFirstDown()

                    // Start a new drawing stroke.
                    currentStroke = DrawingStroke(
                        points = listOf(down.position),
                        color = latestColor,
                        width = latestSize.dp.toPx()
                    )

                    down.consume()

                    try {
                        while (true) {

                            val event = awaitPointerEvent()

                            val change = event.changes.firstOrNull {
                                it.id == down.id
                            } ?: break

                            if (change.isConsumed) {
                                break
                            }

                            // Record the position as the user moves.
                            if (change.position != change.previousPosition) {

                                currentStroke = currentStroke?.let {
                                    it.copy(
                                        points = it.points + change.position
                                    )
                                }
                            }

                            change.consume()

                            // Save the stroke when the finger is lifted.
                            if (!change.pressed) {

                                currentStroke?.let {
                                    latestOnStrokeFinished(it)
                                }

                                break
                            }
                        }
                    } finally {
                        currentStroke = null
                    }
                }
            }
    ) {

        val allStrokes = strokes + listOfNotNull(currentStroke)

        // Redraw all completed and active strokes.
        allStrokes.forEach { stroke ->

            // A single tap creates a dot.
            if (stroke.points.size == 1) {

                drawCircle(
                    color = stroke.color,
                    radius = stroke.width / 2,
                    center = stroke.points.first()
                )
            }

            // Connect consecutive points to create a line.
            for (i in 1 until stroke.points.size) {

                drawLine(
                    color = stroke.color,
                    start = stroke.points[i - 1],
                    end = stroke.points[i],
                    strokeWidth = stroke.width,
                    cap = StrokeCap.Round
                )
            }
        }
    }
}
