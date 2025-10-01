package com.rkscoding.financeapp.activities.DashboardActivity

import android.content.Intent
import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.activity.viewModels
import com.rkscoding.financeapp.activities.DashboardActivity.screens.MainScreen
import com.rkscoding.financeapp.activities.reportActivity.ReportActivity
import com.rkscoding.financeapp.ui.theme.FinanceAppTheme
import com.rkscoding.financeapp.viewModel.MainViewModel

class MainActivity : ComponentActivity() {
    private val mainViewModel: MainViewModel by viewModels()
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            FinanceAppTheme {
                MainScreen(expenses = mainViewModel.loadData(), onCardClick = {
                    startActivity(Intent(this, ReportActivity::class.java))
                })
            }
        }
    }
}