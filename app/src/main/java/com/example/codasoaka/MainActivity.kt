package com.example.codasoaka

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.unit.dp
import androidx.navigation.NavDestination.Companion.hierarchy
import androidx.navigation.NavGraph.Companion.findStartDestination
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.currentBackStackEntryAsState
import androidx.navigation.compose.rememberNavController
import com.example.codasoaka.ui.checkin.CheckInScreen
import com.example.codasoaka.ui.dashboard.DashboardScreen
import com.example.codasoaka.ui.performance.PerformanceScreen
import com.example.codasoaka.ui.komentar.KomentarScreen
import com.example.codasoaka.ui.settings.SettingsScreen
import com.example.codasoaka.ui.task.TaskScreen
import com.example.codasoaka.ui.theme.Typography
import com.example.codasoaka.ui.splash.SplashScreen
import com.example.codasoaka.ui.components.AppBottomBar
import com.example.codasoaka.ui.components.Screen

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            MaterialTheme(typography = Typography) {
                var showSplash by remember { mutableStateOf(true) }

                if (showSplash) {
                    SplashScreen(onTimeout = { showSplash = false })
                } else {
                    MainScreen()
                }
            }
        }
    }
}

@Composable
fun MainScreen() {
    val navController = rememberNavController()

    Scaffold(
        bottomBar = { AppBottomBar(navController = navController) }
    ) { innerPadding ->
        NavHost(
            navController,
            startDestination = Screen.Beranda.route,
            Modifier.padding(innerPadding)
        ) {
            composable(Screen.Beranda.route) { DashboardScreen(navController) }
            composable(Screen.CheckIn.route) { CheckInScreen(navController) }
            composable(Screen.Komentar.route) { KomentarScreen() }
            composable(Screen.Settings.route) { SettingsScreen() }
            composable("performance_detail") { PerformanceScreen(onBack = { navController.popBackStack() }) }
            composable("task") { TaskScreen(onBack = { navController.popBackStack() }) }
        }
    }
}
