package com.rkscoding.financeapp.activities.reportActivity.screens

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.statusBarsPadding
import androidx.compose.foundation.layout.wrapContentHeight
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.itemsIndexed
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.colorResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.constraintlayout.compose.ConstraintLayout
import com.rkscoding.financeapp.R
import com.rkscoding.financeapp.activities.DashboardActivity.components.BottomNavigationBar
import com.rkscoding.financeapp.activities.reportActivity.components.BudgetItem
import com.rkscoding.financeapp.activities.reportActivity.components.CenterStatsCard
import com.rkscoding.financeapp.activities.reportActivity.components.GradientHeader
import com.rkscoding.financeapp.activities.reportActivity.components.SummaryColumns
import com.rkscoding.financeapp.domain.BudgetDomain

@Composable
fun ReportScreen(
    budgets: List<BudgetDomain>,
    onBack: () -> Unit
) {
    ConstraintLayout(
        modifier = Modifier.fillMaxSize()
    ) {
        val (scrollRef, bottomNavRef) = createRefs()
        ReportContent(
            budgets = budgets,
            onBack = { onBack },
            modifier = Modifier.constrainAs(scrollRef) {
                start.linkTo(parent.start)
                top.linkTo(parent.top)
                end.linkTo(parent.end)
                bottom.linkTo(bottomNavRef.top)
            }
        )

        BottomNavigationBar(
            modifier = Modifier.constrainAs(bottomNavRef) {
                start.linkTo(parent.start)
                end.linkTo(parent.end)
                bottom.linkTo(parent.bottom)

            },
            onItemSelected = { itemId ->
                if (itemId == R.drawable.wallet) {

                }
            }
        )
    }
}

@Composable
fun ReportContent(
    budgets: List<BudgetDomain>,
    onBack: () -> Unit,
    modifier: Modifier = Modifier
) {
    Box(
        modifier = Modifier.fillMaxSize().statusBarsPadding().background(Color.White)
    ){
        LazyColumn(
            modifier = modifier.fillMaxSize()
        ) {
            item {
                ConstraintLayout(
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(420.dp)
                ) {
                    val (header, card) = createRefs()
                    GradientHeader(
                        modifier = Modifier
                            .fillMaxWidth()
                            .height(250.dp)
                            .constrainAs(header) {
                                start.linkTo(parent.start)
                                top.linkTo(parent.top)
                                end.linkTo(parent.end)
                            },
                        onBack = onBack
                    )

                    CenterStatsCard(
                        modifier = Modifier
                            .fillMaxWidth()
                            .wrapContentHeight()
                            .padding(horizontal = 24.dp)
                            .constrainAs(card) {
                                start.linkTo(parent.start)
                                top.linkTo(header.bottom)
                                end.linkTo(parent.end)
                                bottom.linkTo(header.bottom)
                            }
                    )
                }
            }

            item {
                SummaryColumns(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(horizontal = 16.dp)
                        .background(
                            color = colorResource(R.color.lightBlue),
                            shape = RoundedCornerShape(16.dp)
                        )
                        .padding(8.dp)
                )
            }

            item {
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(top = 16.dp)
                        .padding(horizontal = 16.dp),
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.SpaceBetween
                ) {
                    Text(
                        text = "My Budget",
                        fontSize = 19.sp,
                        fontWeight = FontWeight.Bold,
                        color = colorResource(R.color.darkBlue)
                    )

                    Text(
                        text = "Edit",
                        fontSize = 16.sp,
                        fontWeight = FontWeight.SemiBold,
                        color = colorResource(R.color.darkBlue)
                    )
                }
            }

            itemsIndexed(budgets) { index, item ->
                BudgetItem(budget = item, index = index)
            }
        }
    }

}

@Preview(showBackground = true, showSystemUi = true)
@Composable
private fun ReportScreenPrev() {
    val budgets = listOf(
        BudgetDomain("Home Loan", 1200.0, 80.0),
        BudgetDomain("Subscription", 550.0, 10.0),
        BudgetDomain("Car Loan", 800.0, 18.0),
    )
    ReportScreen(budgets = budgets, onBack = {})
}