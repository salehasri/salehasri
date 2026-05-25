package com.etsytracker

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import com.etsytracker.ui.navigation.AppNavigation
import com.etsytracker.ui.theme.EtsyTrackerTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            EtsyTrackerTheme {
                AppNavigation()
            }
        }
    }
}
