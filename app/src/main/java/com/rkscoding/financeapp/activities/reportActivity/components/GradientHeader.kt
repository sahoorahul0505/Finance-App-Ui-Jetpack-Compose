package com.rkscoding.financeapp.activities.reportActivity.components

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.wrapContentHeight
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.colorResource
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.constraintlayout.compose.ConstraintLayout
import com.rkscoding.financeapp.R

@Composable
fun GradientHeader(modifier: Modifier = Modifier, onBack: () -> Unit) {
    ConstraintLayout(
        modifier = modifier
            .background(
                brush = Brush.horizontalGradient(
                    colors = listOf(
//                        colorResource(R.color.lightBlue),
//                        Color.Blue,
                        Color(0xFF94A6E7),
                        Color(0xFF3959D4),
                    ),
                    startX = 50f,
                    endX = 500f
//                    start = Offset(0f, 0f),
//                    end = Offset(1000f, 600f)
                ),
                shape = RoundedCornerShape(bottomStart = 32.dp, bottomEnd = 32.dp)
            )
    ) {
        val (backBtn, title) = createRefs()
        IconButton(
            onClick = onBack,
            modifier = Modifier
                .size(48.dp)
                .padding(16.dp)
                .constrainAs(backBtn){
                    start.linkTo(parent.start, margin = 16.dp)
                    top.linkTo(parent.top, margin = 48.dp)
                }
        ) {
            Icon(
                painter = painterResource(R.drawable.arrow),
                contentDescription = null,
                tint = Color.White
            )
        }
        Text(
            text = "Monthly Report",
            fontSize = 19.sp,
            fontWeight = FontWeight.Bold,
            color = Color.White,
            modifier = Modifier.constrainAs(title){
                start.linkTo(backBtn.end)
                top.linkTo(backBtn.top)
                bottom.linkTo(backBtn.bottom)
            }
        )
    }
}

@Preview
@Composable
private fun GradientHeaderPrev() {
    GradientHeader(onBack = {})
}