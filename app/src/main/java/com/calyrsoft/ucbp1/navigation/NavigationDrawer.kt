package com.calyrsoft.ucbp1.navigation

import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.*
import androidx.compose.material.icons.outlined.*
import androidx.compose.ui.graphics.vector.ImageVector

sealed class NavigationDrawer(
    val label: String,
    val selectedIcon: ImageVector,
    val unselectedIcon: ImageVector,
    val route: String) {

    data object Profile : NavigationDrawer("Profile", Icons.Filled.Home,
        Icons.Outlined.Home, Screen.Profile.route
    )
    data object Dollar : NavigationDrawer("Dollar",
        Icons.Filled.ShoppingCart, Icons.Outlined.ShoppingCart,
        Screen.Dollar.route)
    data object Github : NavigationDrawer("Github",
        Icons.Filled.Favorite, Icons.Outlined.FavoriteBorder,
        Screen.Github.route)
    data object Movie : NavigationDrawer("Movie",
        Icons.Filled.DateRange, Icons.Outlined.DateRange,
        Screen.PopularMovies.route)
    data object RealTime : NavigationDrawer("RealTime",
        Icons.Filled.AccessTime, Icons.Outlined.AccessTime,
        Screen.RealTime.route)
}