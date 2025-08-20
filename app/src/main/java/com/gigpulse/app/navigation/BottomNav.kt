package com.gigpulse.app.navigation

import androidx.compose.material3.Icon
import androidx.compose.material3.NavigationBar
import androidx.compose.material3.NavigationBarItem
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.navigation.NavHostController
import androidx.navigation.compose.currentBackStackEntryAsState
import androidx.navigation.compose.rememberNavController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Home
import androidx.compose.material.icons.filled.Map
import androidx.compose.material.icons.filled.Person
import androidx.compose.material.icons.filled.Payments
import com.gigpulse.app.screens.*

sealed class Screen(val route: String, val label: String, val icon: ImageVector) {
    object Home: Screen("home", "Home", Icons.Filled.Home)
    object Earnings: Screen("earnings", "Earnings", Icons.Filled.Payments)
    object Hotspots: Screen("hotspots", "Hotspots", Icons.Filled.Map)
    object Profile: Screen("profile", "Profile", Icons.Filled.Person)
}

@Composable
fun AppNavBar(navController: NavHostController) {
    val items = listOf(Screen.Home, Screen.Earnings, Screen.Hotspots, Screen.Profile)
    val backStackEntry = navController.currentBackStackEntryAsState()
    NavigationBar {
        items.forEach { screen ->
            val selected = backStackEntry.value?.destination?.route == screen.route
            NavigationBarItem(
                selected = selected,
                onClick = { navController.navigate(screen.route) },
                icon = { Icon(screen.icon, contentDescription = screen.label) },
                label = { Text(screen.label) }
            )
        }
    }
}

@Composable
fun AppNavHost(navController: NavHostController = rememberNavController()) {
    NavHost(navController, startDestination = Screen.Home.route) {
        composable(Screen.Home.route) { HomeScreen() }
        composable(Screen.Earnings.route) { EarningsScreen() }
        composable(Screen.Hotspots.route) { HotspotsScreen() }
        composable(Screen.Profile.route) { ProfileScreen() }
    }
}
