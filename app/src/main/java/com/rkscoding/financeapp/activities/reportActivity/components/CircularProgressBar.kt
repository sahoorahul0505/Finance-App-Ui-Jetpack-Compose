package com.rkscoding.financeapp.activities.reportActivity.components

import androidx.compose.foundation.Canvas
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.StrokeCap
import androidx.compose.ui.graphics.drawscope.Stroke
import androidx.compose.ui.unit.Dp

@Composable
fun CircularProgressBar(
    progress: Float,
    max: Float,
    color: Color,
    backgroundColor: Color,
    stroke: Dp,
    modifier: Modifier = Modifier
) {
    Canvas(modifier = modifier) {
        /*
        *Initial progress
        */
        drawArc(
            color = backgroundColor,
            startAngle = -90f,
            sweepAngle = 360f,
            useCenter = false,
            style = Stroke(width = stroke.toPx(), cap = StrokeCap.Round),
        )

        /*
        *After progress
        */
        drawArc(
            color = color,
            startAngle = -90f,
            sweepAngle = (progress / max) * 360f,
            useCenter = false,
            style = Stroke(width = stroke.toPx(), cap = StrokeCap.Round)
        )
    }

}