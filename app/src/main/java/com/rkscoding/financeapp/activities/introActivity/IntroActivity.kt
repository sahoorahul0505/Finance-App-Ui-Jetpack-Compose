package com.rkscoding.financeapp.activities.introActivity

import android.content.Intent
import android.os.Bundle
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.compose.ui.platform.LocalContext
import com.rkscoding.financeapp.activities.DashboardActivity.MainActivity
import com.rkscoding.financeapp.activities.introActivity.screens.IntroScreen

class IntroActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            val context = LocalContext.current
            IntroScreen(onStartClick = {
                startActivity(Intent(context, MainActivity::class.java))
            })
        }
    }
}