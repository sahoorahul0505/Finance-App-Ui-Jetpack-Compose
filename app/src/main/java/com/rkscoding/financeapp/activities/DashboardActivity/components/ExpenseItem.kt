package com.rkscoding.financeapp.activities.DashboardActivity.components

import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.colorResource
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.rkscoding.financeapp.R
import com.rkscoding.financeapp.domain.ExpenseDomain

@Preview
@Composable
private fun ExpenseItemPrev() {
    val expense = ExpenseDomain(title = "spotify", price = 12.00, pic = "mcdonald", time = "10:00")
    ExpenseItem(item = expense)
}

@Composable
fun ExpenseItem(item: ExpenseDomain) {
    Row(
        modifier = Modifier
            .padding(horizontal = 16.dp)
            .fillMaxWidth()
            .height(72.dp)
            .clip(RoundedCornerShape(16.dp))
            .background(Color.White)
            .border(width = 1.dp, shape = RoundedCornerShape(16.dp), color = Color.LightGray),
        verticalAlignment = Alignment.CenterVertically
    ) {
        // to parse raw string to res
        val context = LocalContext.current
        val resId = context.resources.getIdentifier(
            item.pic, "drawable", context.packageName
        )

        Image(
            painter = painterResource(resId),
            contentDescription = null,
            modifier = Modifier
                .padding(8.dp)
                .size(56.dp)
                .clip(RoundedCornerShape(12.dp))
                .background(colorResource(R.color.lightBlue))
                .padding(12.dp)
        )
        Column(
            modifier = Modifier
                .weight(1f)
                .padding(start = 16.dp)
        ) {
            Text(
                text = item.title,
                fontSize = 18.sp,
                fontWeight = FontWeight.SemiBold,
                color = colorResource(R.color.darkBlue)
            )
            Text(
                text = item.time,
                fontSize = 14.sp,
                fontWeight = FontWeight.Normal,
                color = colorResource(R.color.darkBlue)
            )
        }
        Text(
            text = "$${item.price}",
            fontSize = 18.sp,
            fontWeight = FontWeight.Bold,
            color = colorResource(R.color.darkBlue),
            modifier = Modifier.padding(end = 16.dp)
        )
    }
}