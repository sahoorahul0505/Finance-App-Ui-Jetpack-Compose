package com.rkscoding.financeapp.viewModel

import androidx.lifecycle.ViewModel
import com.rkscoding.financeapp.repository.MainRepository

class MainViewModel(val repository: MainRepository) : ViewModel() {
    constructor() : this(MainRepository())

    fun loadData() = repository.items
    fun loadBudget() = repository.budget
}