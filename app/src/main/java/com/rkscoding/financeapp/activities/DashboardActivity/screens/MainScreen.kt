package com.rkscoding.financeapp.activities.DashboardActivity.screens

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.navigationBarsPadding
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.statusBarsPadding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.rkscoding.financeapp.R
import com.rkscoding.financeapp.activities.DashboardActivity.components.ActionButtonRow
import com.rkscoding.financeapp.activities.DashboardActivity.components.BottomNavigationBar
import com.rkscoding.financeapp.activities.DashboardActivity.components.CardSection
import com.rkscoding.financeapp.activities.DashboardActivity.components.ExpenseItem
import com.rkscoding.financeapp.activities.DashboardActivity.components.HeaderSection
import com.rkscoding.financeapp.domain.ExpenseDomain

@Preview(showBackground = true, showSystemUi = true)
@Composable
private fun MainScreenPrev() {
    val expenses = listOf(
        ExpenseDomain(title = "Restaurant", price = 573.12, pic = "restaurant", time = "27 september 2025 20:30"),
        ExpenseDomain(title = "McDonal", price = 73.12, pic = "mcdonald", time = "27 september 2025 20:30"),
        ExpenseDomain(title = "Cinema", price = 53.12, pic = "cinema", time = "27 september 2025 20:30"),
        ExpenseDomain(title = "Restaurant", price = 573.12, pic = "restaurant", time = "27 september 2025 20:30"),
        ExpenseDomain(title = "Restaurant", price = 573.12, pic = "restaurant", time = "27 september 2025 20:30"),
        ExpenseDomain(title = "Restaurant", price = 573.12, pic = "restaurant", time = "27 september 2025 20:30"),
    )
    MainScreen(expenses = expenses)
}

@Composable
fun MainScreen(
    onCardClick: () -> Unit = {},
    expenses: List<ExpenseDomain>
) {
    Box(
        modifier = Modifier.fillMaxSize().statusBarsPadding().background(Color.White)
    ) {
        LazyColumn(
            modifier = Modifier
                .fillMaxSize()
                .padding( bottom = 90.dp),
            verticalArrangement = Arrangement.spacedBy(16.dp)
        ) {
            item {
                HeaderSection()
            }
            item {
                CardSection(onCardClick = onCardClick)
            }
            item {
                ActionButtonRow()
            }
            items(expenses) {
                ExpenseItem(item = it)
            }
        }
        BottomNavigationBar(
            modifier = Modifier
                .align(Alignment.BottomCenter).height(90.dp),
            onItemSelected = {itemId ->
                if (itemId == R.drawable.wallet){

                }
            }
        )
    }
}