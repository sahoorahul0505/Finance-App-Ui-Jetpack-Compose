package com.rkscoding.financeapp.activities.reportActivity.components

import android.icu.text.DecimalFormat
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
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.colorResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.constraintlayout.compose.ConstraintLayout
import com.rkscoding.financeapp.R
import com.rkscoding.financeapp.domain.BudgetDomain

@Composable
fun BudgetItem(
    budget: BudgetDomain,
    index: Int
) {
    ConstraintLayout(
        modifier = Modifier
            .fillMaxWidth()
            .height(110.dp)
            .background(color = Color.White, shape = RoundedCornerShape(16.dp))
            .padding(horizontal = 24.dp, vertical = 4.dp)
            .border(width = 1.dp, shape = RoundedCornerShape(12.dp), color = Color.LightGray)
    ) {
        val (progress, title,
            price, percent) = createRefs()

        CircularProgressBar(
            progress = budget.percentage.toFloat(),
            max = 100f,
            color = if ((index % 2) == 1) colorResource(R.color.blue) else colorResource(R.color.pink),
            backgroundColor = colorResource(R.color.lightGray),
            stroke = 7.dp,
            modifier = Modifier
                .size(70.dp)
                .constrainAs(progress) {
                    start.linkTo(parent.start, margin = 16.dp)
                    top.linkTo(parent.top)
                    bottom.linkTo(parent.bottom)
                }
        )

        Text(
            text = budget.title,
            fontSize = 16.sp,
            fontWeight = FontWeight.Bold,
            color = Color.Black,
            modifier = Modifier.constrainAs(title){
                start.linkTo(progress.end, margin = 8.dp)
                top.linkTo(progress.top, margin = 8.dp)
            }
        )

        Text(
            text = "$${DecimalFormat("###,###,###,###").format(budget.price)} / Month",
            color = colorResource(R.color.gray),
            modifier = Modifier.constrainAs(price){
                start.linkTo(title.start)
                top.linkTo(title.bottom)
                bottom.linkTo(progress.bottom)
            }
        )

        Text(
            text = "%${budget.percentage}",
            fontWeight = FontWeight.SemiBold,
            color = if ((index%2) == 1) colorResource(R.color.blue) else colorResource(R.color.pink),
            modifier = Modifier.constrainAs(percent){
                centerTo(progress)
            }
        )
    }
}

@Preview
@Composable
private fun BidgetItemPrev() {
    val budget = BudgetDomain("Food", 1000.0, 10.0)
    BudgetItem(
        budget = budget,
        index = 0
    )
}