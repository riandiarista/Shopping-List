package com.example.shoppinglist.navigation

import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Home
import androidx.compose.material.icons.filled.Person
import androidx.compose.ui.graphics.vector.ImageVector

sealed class Screen(val route: String, val icon: ImageVector? = null, val title: String? = null) {
    object Home : Screen("home", Icons.Default.Home, "Home")
    object Profile : Screen("profile", Icons.Default.Person, "Profile")
    object Settings : Screen("settings", title = "Settings")
}