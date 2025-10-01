package com.rkscoding.financeapp.activities.reportActivity.components

import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.colorResource
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.constraintlayout.compose.ConstraintLayout
import com.rkscoding.financeapp.R
import kotlin.math.max

@Composable
fun CenterStatsCard(modifier: Modifier = Modifier) {
    ConstraintLayout(
        modifier = modifier
            .border(width = 1.dp, color = Color.LightGray, shape = RoundedCornerShape(24.dp))
            .clip(shape = RoundedCornerShape(24.dp))
            .background(Color.White)
            .padding(16.dp)
    ) {
        val (progressBar, totalTxt, totalLabel,
            incomeIcon, incomeLabel, incomeValue,
            expenseIcon, expenseLabel, expenseValue
        ) = createRefs()

        CircularProgressBar(
            progress = 60f,
            max = 100f,
            color = colorResource(R.color.blue),
            backgroundColor = colorResource(R.color.lightGray),
            stroke = 16.dp,
            modifier = Modifier
                .size(175.dp)
                .constrainAs(progressBar) {
                    start.linkTo(parent.start)
                    top.linkTo(parent.top)
                    end.linkTo(parent.end)
                }
        )

        Text(
            text = "$3,546.21",
            fontSize = 20.sp,
            fontWeight = FontWeight.Bold,
            color = colorResource(R.color.darkBlue),
            modifier = Modifier.constrainAs(totalTxt) {
                centerTo(progressBar)
            }
        )
        Text(
            text = "Total",
            fontWeight = FontWeight.SemiBold,
            color = colorResource(R.color.darkBlue),
            modifier = Modifier
                .padding(bottom = 4.dp)
                .constrainAs(totalLabel) {
                    start.linkTo(totalTxt.start)
                    end.linkTo(totalTxt.end)
                    bottom.linkTo(totalTxt.top)
                }
        )

        // Income Stat
        Image(
            painter = painterResource(R.drawable.income),
            contentDescription = null,
            modifier = Modifier.constrainAs(incomeIcon) {
                start.linkTo(parent.start, margin = 32.dp)
                top.linkTo(progressBar.bottom, margin = 24.dp)
            }
        )

        Text(
            text = "Income",
            fontSize = 18.sp,
            fontWeight = FontWeight.Bold,
            color = colorResource(R.color.darkBlue),
            modifier = Modifier.constrainAs(incomeLabel) {
                start.linkTo(incomeIcon.end, margin = 16.dp)
                top.linkTo(incomeIcon.top)
            }
        )
        Text(
            text = "$3,245.21",
            fontSize = 20.sp,
            fontWeight = FontWeight.Bold,
            color = Color(0xff2d9738),
            modifier = Modifier
                .padding(top = 4.dp)
                .constrainAs(incomeValue) {
                    start.linkTo(incomeLabel.start)
                    top.linkTo(incomeLabel.bottom)
                    end.linkTo(incomeLabel.end)
                }
        )


        // Expense Stat
        Image(
            painter = painterResource(R.drawable.expense),
            contentDescription = null,
            modifier = Modifier.constrainAs(expenseIcon) {
                top.linkTo(expenseLabel.top)
                end.linkTo(expenseLabel.start, margin = 16.dp)
            }
        )

        Text(
            text = "Expense",
            fontSize = 18.sp,
            fontWeight = FontWeight.Bold,
            color = colorResource(R.color.darkBlue),
            modifier = Modifier.constrainAs(expenseLabel) {
                end.linkTo(parent.end, margin = 32.dp)
                top.linkTo(progressBar.bottom, margin = 24.dp)
            }
        )
        Text(
            text = "$1,345.21",
            fontSize = 20.sp,
            fontWeight = FontWeight.Bold,
            color = Color(0xffef2642),
            modifier = Modifier
                .padding(top = 4.dp)
                .constrainAs(expenseValue) {
                    start.linkTo(expenseLabel.start)
                    top.linkTo(expenseLabel.bottom)
                    end.linkTo(expenseLabel.end)
                }
        )
    }
}


@Preview
@Composable
private fun CenterStatsCardPrev() {
    CenterStatsCard()
}