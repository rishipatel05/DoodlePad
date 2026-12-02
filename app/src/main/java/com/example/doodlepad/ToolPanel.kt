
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
import androidx.compose.ui.semantics.Role
import androidx.compose.ui.semantics.contentDescription
import androidx.compose.ui.semantics.selected
import androidx.compose.ui.semantics.semantics
import androidx.compose.ui.text.font.FontWeight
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

    // Named colors for accessibility.
    val colors = listOf(
        "Black" to Color.Black,
        "Red" to Color(0xFFE5484D),
        "Blue" to Color(0xFF3478EB),
        "Green" to Color(0xFF2FA86A),
        "Yellow" to Color(0xFFF6BA36),
        "Purple" to Color(0xFF914BD8)
    )

    Card(
        modifier = Modifier.fillMaxWidth(),
        shape = RoundedCornerShape(16.dp),

        colors = CardDefaults.cardColors(
            containerColor = Color(0xFFE9E4F6)
        )
    ) {

        Column(
            modifier = Modifier.padding(12.dp)
        ) {

            Text(
                text = "Brush Color",
                style = MaterialTheme.typography.titleSmall,
                fontWeight = FontWeight.SemiBold
            )

            Spacer(modifier = Modifier.height(8.dp))

            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceEvenly
            ) {

                colors.forEach { (name, color) ->

                    val isSelected =
                        brushColor == color && !isEraser

                    Box(
                        modifier = Modifier
                            .weight(1f)
                            .height(48.dp)
                            .semantics {
                                contentDescription = "$name brush"
                                selected = isSelected
                            }
                            .clickable(
                                role = Role.Button,
                                onClick = {
                                    onColorChange(color)
                                }
                            ),
                        contentAlignment = Alignment.Center
                    ) {

                        Box(
                            modifier = Modifier
                                .size(36.dp)
                                .clip(CircleShape)
                                .border(
                                    width = if (isSelected)
                                        3.dp else 0.dp,

                                    color = if (isSelected)
                                        DoodlePurple
                                    else
                                        Color.Transparent,

                                    shape = CircleShape
                                )
                                .padding(5.dp)
                                .background(color, CircleShape)
                        )
                    }
                }
            }

            Spacer(modifier = Modifier.height(8.dp))

            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {

                Text(
                    text = "Brush Size",
                    style = MaterialTheme.typography.titleSmall,
                    fontWeight = FontWeight.SemiBold
                )

                Text(
                    text = "${brushSize.toInt()} dp",
                    color = DoodlePurple,
                    fontWeight = FontWeight.Medium
                )
            }

            Slider(
                value = brushSize,
                onValueChange = onSizeChange,
                valueRange = 2f..40f,

                modifier = Modifier.semantics {
                    contentDescription = "Brush size"
                }
            )

            // Drawing mode buttons.
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(8.dp)
            ) {

                Button(
                    onClick = onDraw,
                    modifier = Modifier
                        .weight(1f)
                        .semantics {
                            selected = !isEraser
                        },

                    colors = ButtonDefaults.buttonColors(
                        containerColor = if (!isEraser)
                            DoodlePurple
                        else
                            Color.White,

                        contentColor = if (!isEraser)
                            Color.White
                        else
                            DoodlePurple
                    )
                ) {
                    Text("Draw")
                }

                Button(
                    onClick = onErase,
                    modifier = Modifier
                        .weight(1f)
                        .semantics {
                            selected = isEraser
                        },

                    colors = ButtonDefaults.buttonColors(
                        containerColor = if (isEraser)
                            DoodlePurple
                        else
                            Color.White,

                        contentColor = if (isEraser)
                            Color.White
                        else
                            DoodlePurple
                    )
                ) {
                    Text("Eraser")
                }
            }

            // Canvas management buttons.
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
                    enabled = canUndo,
                    modifier = Modifier.weight(1f)
                ) {
                    Text("Clear")
                }
            }
        }
    }
}
