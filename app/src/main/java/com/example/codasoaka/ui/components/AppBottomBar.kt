package com.example.codasoaka.ui.components

import androidx.compose.foundation.layout.size
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.unit.dp
import androidx.navigation.NavController
import androidx.navigation.NavDestination.Companion.hierarchy
import androidx.navigation.NavGraph.Companion.findStartDestination
import androidx.navigation.compose.currentBackStackEntryAsState
import com.example.codasoaka.R

sealed class Screen(val route: String, val label: String, val iconRes: Int, val selectedIconRes: Int) {
    object Beranda : Screen("beranda", "Beranda", R.drawable.icon, R.drawable.icon_select)
    object CheckIn : Screen("checkin", "Check", R.drawable.check, R.drawable.check_select)
    object Komentar : Screen("komentar", "Komentar", R.drawable.chat, R.drawable.comment_select)
    object Settings : Screen("settings", "Pengaturan", R.drawable.setting, R.drawable.setting_select)
}

@Composable
fun AppBottomBar(navController: NavController) {
    val items = listOf(
        Screen.Beranda,
        Screen.CheckIn,
        Screen.Komentar,
        Screen.Settings
    )

    val navBackStackEntry by navController.currentBackStackEntryAsState()
    val currentDestination = navBackStackEntry?.destination
    val showBottomBar = items.any { it.route == currentDestination?.route }

    if (showBottomBar) {
        NavigationBar(
            containerColor = Color.White,
            tonalElevation = 8.dp
        ) {
            items.forEach { screen ->
                val selected = currentDestination?.hierarchy?.any { it.route == screen.route } == true
                NavigationBarItem(
                    icon = {
                        Icon(
                            painter = painterResource(id = if (selected) screen.selectedIconRes else screen.iconRes),
                            contentDescription = null,
                            modifier = Modifier.size(26.dp),
                            tint = Color.Unspecified
                        )
                    },
                    label = {
                        Text(
                            text = screen.label,
                            style = MaterialTheme.typography.labelLarge,
                            color = if (selected) Color(0xFF2196F3) else Color.Gray
                        )
                    },
                    selected = selected,
                    colors = NavigationBarItemDefaults.colors(
                        indicatorColor = Color.Transparent
                    ),
                    onClick = {
                        navController.navigate(screen.route) {
                            popUpTo(navController.graph.findStartDestination().id) {
                                saveState = true
                            }
                            launchSingleTop = true
                            restoreState = true
                        }
                    }
                )
            }
        }
    }
}
