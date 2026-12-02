
package com.example.doodlepad

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp

@Composable
fun ToolPanel(
    brushColor: Color,
    brushSize: Float,
    isEraser: Boolean,
    canUndo: Boolean,
    onColorChange: (Color) -> Unit,
    onSizeChange: (Float) -> Unit,
    onDraw: () -> Unit,
    onErase: () -> Unit,
    onUndo: () -> Unit,
    onClear: () -> Unit
) {

    val colors = listOf(
        Color.Black,
        Color(0xFFE5484D),
        Color(0xFF3478EB),
        Color(0xFF2FA86A),
        Color(0xFFF6BA36),
        Color(0xFF914BD8)
    )

    Card(
        modifier = Modifier.fillMaxWidth(),
        shape = RoundedCornerShape(16.dp)
    ) {

        Column(
            modifier = Modifier.padding(12.dp)
        ) {

            Text(
                text = "Brush Color",
                style = MaterialTheme.typography.titleMedium
            )

            Spacer(modifier = Modifier.height(12.dp))

            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceEvenly
            ) {

                colors.forEach { color ->

                    val selected =
                        brushColor == color && !isEraser

                    Box(
                        modifier = Modifier
                            .size(38.dp)
                            .clip(CircleShape)
                            .border(
                                width = if (selected) 3.dp else 0.dp,

                                color = if (selected)
                                    Color(0xFF7951B7)
                                else
                                    Color.Transparent,

                                shape = CircleShape
                            )
                            .clickable {
                                onColorChange(color)
                            }
                            .padding(5.dp)
                            .background(color, CircleShape)
                    )
                }
            }

            Spacer(modifier = Modifier.height(16.dp))

            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {

                Text(
                    text = "Brush Size",
                    style = MaterialTheme.typography.titleMedium
                )

                Text(
                    text = "${brushSize.toInt()} dp"
                )
            }

            Slider(
                value = brushSize,
                onValueChange = onSizeChange,
                valueRange = 2f..40f
            )

            Text(
                text = if (isEraser)
                    "Current Tool: Eraser"
                else
                    "Current Tool: Brush"
            )

            Spacer(modifier = Modifier.height(8.dp))

            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(8.dp)
            ) {

                Button(
                    onClick = onDraw,
                    modifier = Modifier.weight(1f)
                ) {
                    Text("Draw")
                }

                Button(
                    onClick = onErase,
                    modifier = Modifier.weight(1f)
                ) {
                    Text("Eraser")
                }
            }

            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(8.dp)
            ) {

                OutlinedButton(
                    onClick = onUndo,
                    enabled = canUndo,
                    modifier = Modifier.weight(1f)
                ) {
                    Text("Undo")
                }

                OutlinedButton(
                    onClick = onClear,
                    modifier = Modifier.weight(1f)
                ) {
                    Text("Clear")
                }
            }
        }
    }
}
