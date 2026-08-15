package com.stockscanner.navigation

sealed class Screen(val route: String) {
    data object Splash : Screen("splash")
    data object Dashboard : Screen("dashboard")
    data object Scanner : Screen("scanner")
    data object Settings : Screen("settings")
    data object Results : Screen("results")
    data object Watchlist : Screen("watchlist")
    data object History : Screen("history")
    data object Login : Screen("login")
    data object Register : Screen("register")
}
