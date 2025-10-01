package com.rkscoding.financeapp.activities.DashboardActivity.components

import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.colorResource
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.rkscoding.financeapp.R

@Preview
@Composable
private fun HeaderSectionPrev() {
    HeaderSection()
}

@Composable
fun HeaderSection() {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .padding(16.dp),
        horizontalArrangement = Arrangement.SpaceBetween,
        verticalAlignment = Alignment.CenterVertically
    ) {
        Column {
            Text(
                text = "Hello Your Name",
                color = colorResource(id = R.color.darkBlue),
                fontSize = 20.sp,
                fontWeight = FontWeight.Bold
            )
            Text(
                text = "hyourname05@gmail.com",
                color = colorResource(id = R.color.darkBlue),
                fontSize = 14.sp,
                fontWeight = FontWeight.SemiBold
            )
        }

        Image(
            painter = painterResource(R.drawable.men),
            contentDescription = null,
            modifier = Modifier.size(48.dp)
        )
    }
}