package com.leocheung.sample.shopping.feature.home

import androidx.compose.material3.Text
import androidx.compose.runtime.Composable

@Composable
fun HomeScreen(appLabel: String) {
    Text(text = "$appLabel — platform catalog synced")
}
