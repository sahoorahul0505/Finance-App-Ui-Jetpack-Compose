package com.rkscoding.financeapp.activities.DashboardActivity.components

import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.material3.NavigationBar
import androidx.compose.material3.NavigationBarDefaults
import androidx.compose.material3.NavigationBarItem
import androidx.compose.material3.NavigationBarItemColors
import androidx.compose.material3.NavigationBarItemDefaults
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.ColorFilter
import androidx.compose.ui.res.colorResource
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.unit.dp
import com.rkscoding.financeapp.R

@Composable
fun BottomNavigationBar(
    onItemSelected: (Int) -> Unit,
    modifier: Modifier
) {
    NavigationBar(
        containerColor = Color.White,
        modifier = modifier
            .fillMaxWidth()
            .height(80.dp)
    ) {
        // Home
        NavigationBarItem(
            selected = true,
            onClick = { onItemSelected(R.drawable.wallet) },
            icon = {
                Image(
                    painter = painterResource(R.drawable.wallet),
                    contentDescription = null,
                    modifier = Modifier.size(24.dp)
                )
            },
            label = {
                Text(text = "Home")
            },
            colors = NavigationBarItemDefaults.colors(
                indicatorColor = colorResource(R.color.lightBlue)
            )
        )
        // Market
        NavigationBarItem(
            selected = false,
            onClick = { onItemSelected(R.drawable.market) },
            icon = {
                Image(
                    painter = painterResource(R.drawable.market),
                    contentDescription = null,
                    modifier = Modifier.size(24.dp)
                )
            },
            label = {
                Text(text = "Market")
            }
        )
        // Trade
        NavigationBarItem(
            selected = false,
            onClick = { onItemSelected(R.drawable.trade) },
            icon = {
                Image(
                    painter = painterResource(R.drawable.trade),
                    contentDescription = null,
                    modifier = Modifier.size(24.dp)
                )
            },
            label = {
                Text(text = "Trade")
            }
        )
        // Future
        NavigationBarItem(
            selected = false,
            onClick = { onItemSelected(R.drawable.futures) },
            icon = {
                Image(
                    painter = painterResource(R.drawable.futures),
                    contentDescription = null,
                    modifier = Modifier.size(24.dp)
                )
            },
            label = {
                Text(text = "Future")
            }
        )
        // Profile
        NavigationBarItem(
            selected = false,
            onClick = { onItemSelected(R.drawable.profile) },
            icon = {
                Image(
                    painter = painterResource(R.drawable.profile),
                    contentDescription = null,
                    modifier = Modifier.size(24.dp)
                )
            },
            label = {
                Text(text = "Profile")
            }
        )
    }
}