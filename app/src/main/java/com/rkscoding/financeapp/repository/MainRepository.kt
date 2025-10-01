package com.rkscoding.financeapp.repository

import com.rkscoding.financeapp.domain.BudgetDomain
import com.rkscoding.financeapp.domain.ExpenseDomain

class MainRepository {
    val items = mutableListOf(
        ExpenseDomain(title = "Restaurant", price = 573.12, pic = "restaurant", time = "27 september 2025 20:30"),
        ExpenseDomain(title = "McDonal", price = 73.12, pic = "mcdonald", time = "27 september 2025 20:30"),
        ExpenseDomain(title = "Cinema", price = 53.12, pic = "cinema", time = "27 september 2025 20:30"),
        ExpenseDomain(title = "Restaurant", price = 573.12, pic = "restaurant", time = "27 september 2025 20:30"),
        ExpenseDomain(title = "Restaurant", price = 573.12, pic = "restaurant", time = "27 september 2025 20:30"),
        ExpenseDomain(title = "Restaurant", price = 573.12, pic = "restaurant", time = "27 september 2025 20:30"),
    )
    val budget = mutableListOf(
        BudgetDomain("Home Loan",1200.0, 80.0),
        BudgetDomain("Subscription",550.0, 10.0),
        BudgetDomain("Car Loan",800.0, 18.0),
    )
}