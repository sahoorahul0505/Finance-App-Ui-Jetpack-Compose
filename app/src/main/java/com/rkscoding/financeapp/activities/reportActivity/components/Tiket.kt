package com.rkscoding.financeapp.activities.reportActivity.components

import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.drawWithContent
import androidx.compose.ui.geometry.CornerRadius
import androidx.compose.ui.geometry.Rect
import androidx.compose.ui.geometry.RoundRect
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.Path
import androidx.compose.ui.graphics.drawscope.Stroke
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp

@Composable
fun Ticket(modifier: Modifier = Modifier) {
    Box(
        modifier = Modifier
            .height(400.dp)
            .width(300.dp)
            // Iteration 1
//            .drawWithContent {
//                val path = Path()
//                path.moveTo(0f, 0f)
//                path.lineTo(0f, 400f)
//                path.lineTo(50f,450f)
//                path.lineTo(0f, 500f)
//                path.lineTo(0f, 900f)
//                path.lineTo(size.width, 900f)
//                path.lineTo(size.width, 500f)
//                path.lineTo(size.width - 50f, 450f)
//                path.lineTo(size.width, 400f)
//                path.lineTo(size.width, 0f)
//                path.close()
//                drawPath(path = path, color = Color.Red, style = Stroke(width = 4.dp.toPx()))
//            }
            // Iteration 2
            .drawWithContent {
                val cutSize = 40f
                val path = Path().apply {
                    // starting point top-left
                    moveTo(0f, 0f)

                    // left down to left cut start
                    lineTo(0f, size.height * .7f - cutSize)

                    // left cut
                    lineTo(cutSize, size.height * .7f)
                    lineTo(0f, size.height * .7f + cutSize)

                    // continue bottom-left
                    lineTo(0f, size.height)

                    // bottom edge
                    lineTo(size.width, size.height)

                    // Right side up to cut start
                    lineTo(size.width, size.height * .7f + cutSize)

                    // right cut
                    lineTo(size.width - cutSize, size.height * .7f)
                    lineTo(size.width, size.height * .7f - cutSize)

                    // continue to top right
                    lineTo(size.width, 0f)

                    // close the shape
                    close()
                }
                drawPath(path = path, color = Color.Red, style = Stroke(4.dp.toPx()))
            }

    )
}

// Iteration 3
fun Modifier.ticketShape(
    cutSize: Float = 40f,
    cutPositionRatio: Float = 0.7f
) = this.drawWithContent {
    val cutY = size.height * cutPositionRatio

    val path = Path().apply {
        moveTo(0f, 0f)

        // Left cut
        lineTo(0f, cutY - cutSize)
        lineTo(cutSize, cutY)
        lineTo(0f, cutY + cutSize)

        lineTo(0f, size.height)         // bottom-left
        lineTo(size.width, size.height) // bottom edge

        // Right cut
        lineTo(size.width, cutY + cutSize)
        lineTo(size.width - cutSize, cutY)
        lineTo(size.width, cutY - cutSize)

        lineTo(size.width, 0f) // top-right
        close()
    }

    drawPath(path, Color.Red, style = Stroke(4.dp.toPx()))
}

// Iteration 4
fun Modifier.ticketRoundedCornerShape(
    cutRadius: Float = 40f,
    cutPositionRatio: Float = 0.7f,
    cornerRadius: Float = 32f
) = this.drawWithContent {
    val cutY = size.height * cutPositionRatio

    val path = Path().apply {
        addRoundRect(
            roundRect = RoundRect(
                rect = Rect(0f, 0f, size.width, size.height),
                cornerRadius = CornerRadius(cornerRadius, cornerRadius)
            )
        )

        addOval(
            Rect(
                left = -cutRadius,
                top = cutY - cutRadius,
                right = cutRadius,
                bottom = cutY + cutRadius
            )
        )
    }

    drawPath(path, Color.Red, style = Stroke(4.dp.toPx()))
}

@Preview(showBackground = true, showSystemUi = true)
@Composable
private fun TicketPrev() {
    Box(
        modifier = Modifier.fillMaxSize(),
        contentAlignment = Alignment.Center
    ) {
//        Ticket()
        Box(
//            modifier = Modifier.size(300.dp, 400.dp).ticketShape()
            modifier = Modifier
                .size(300.dp, 400.dp)
                .ticketRoundedCornerShape()
        )
    }
}