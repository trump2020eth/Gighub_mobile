package com.gigpulse.app

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.navigation.compose.rememberNavController
import com.gigpulse.app.navigation.AppNavBar
import com.gigpulse.app.navigation.AppNavHost
import com.gigpulse.app.ui.theme.GigPulseTheme
import androidx.compose.foundation.layout.weight

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            App()
        }
    }
}

@Composable
fun App() {
    GigPulseTheme {
        val nav = rememberNavController()
        Column(Modifier.fillMaxSize()) {
            // Nav content
            androidx.compose.foundation.layout.Box(Modifier.weight(1f)) {
                AppNavHost(nav)
            }
            // Bottom bar
            AppNavBar(nav)
        }
    }
}
