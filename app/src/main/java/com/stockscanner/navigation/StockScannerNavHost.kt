package com.stockscanner.navigation

import androidx.compose.foundation.layout.padding
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.List
import androidx.compose.material.icons.filled.History
import androidx.compose.material.icons.filled.Home
import androidx.compose.material.icons.filled.Radar
import androidx.compose.material.icons.filled.Settings
import androidx.compose.material.icons.filled.Star
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.hilt.navigation.compose.hiltViewModel
import androidx.navigation.NavDestination.Companion.hierarchy
import androidx.navigation.NavGraph.Companion.findStartDestination
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.currentBackStackEntryAsState
import androidx.navigation.compose.rememberNavController
import com.stockscanner.AppIntentBus
import com.stockscanner.screens.*
import com.stockscanner.viewmodel.*

sealed class BottomNavItem(val screen: Screen, val icon: ImageVector, val label: String) {
    data object Home : BottomNavItem(Screen.Dashboard, Icons.Default.Home, "Home")
    data object Scanner : BottomNavItem(Screen.Scanner, Icons.Default.Radar, "Scanner")
    data object Watchlist : BottomNavItem(Screen.Watchlist, Icons.Default.Star, "Watchlist")
    data object Results : BottomNavItem(Screen.Results, Icons.AutoMirrored.Filled.List, "Results")
    data object History : BottomNavItem(Screen.History, Icons.Default.History, "History")
    data object Settings : BottomNavItem(Screen.Settings, Icons.Default.Settings, "Settings")
}

@Composable
fun StockScannerNavHost(openResultsOnLaunch: Boolean = false) {
    val navController = rememberNavController()
    val navBackStackEntry by navController.currentBackStackEntryAsState()
    val currentDestination = navBackStackEntry?.destination
    
    val mainViewModel = hiltViewModel<MainViewModel>()
    val authState by mainViewModel.authState.collectAsState()

    val bottomItems = listOf(
        BottomNavItem.Home,
        BottomNavItem.Scanner,
        BottomNavItem.Watchlist,
        BottomNavItem.Results,
        BottomNavItem.History,
        BottomNavItem.Settings
    )

    LaunchedEffect(authState) {
        if (authState == AuthState.Unauthenticated) {
            navController.navigate(Screen.Login.route) {
                popUpTo(0) { inclusive = true }
            }
        }
    }

    LaunchedEffect(Unit) {
        AppIntentBus.openResultsRequests.collect {
            navController.navigate(Screen.Results.route) {
                popUpTo(navController.graph.findStartDestination().id) { saveState = true }
                launchSingleTop = true
                restoreState = true
            }
        }
    }

    Scaffold(
        bottomBar = {
            // Only show bottom bar on main functional screens
            val currentRoute = currentDestination?.route
            val showBottomBar = (bottomItems.any { it.screen.route == currentRoute } || currentRoute == Screen.Dashboard.route) 
                                && authState == AuthState.Authenticated
            
            if (showBottomBar) {
                NavigationBar {
                    bottomItems.forEach { item ->
                        val isSelected = currentDestination?.hierarchy?.any { it.route == item.screen.route } == true
                        NavigationBarItem(
                            icon = { Icon(item.icon, contentDescription = item.label) },
                            label = { Text(item.label) },
                            selected = isSelected,
                            onClick = {
                                navController.navigate(item.screen.route) {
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
    ) { innerPadding ->
        NavHost(
            navController = navController,
            startDestination = Screen.Splash.route,
            modifier = Modifier.padding(innerPadding)
        ) {
            composable(Screen.Splash.route) {
                SplashScreen(
                    viewModel = hiltViewModel<SplashViewModel>(),
                    onGoDashboard = {
                        navController.navigate(Screen.Dashboard.route) {
                            popUpTo(Screen.Splash.route) { inclusive = true }
                        }
                    },
                    onGoConnect = {
                        navController.navigate(Screen.Login.route) {
                            popUpTo(Screen.Splash.route) { inclusive = true }
                        }
                    }
                )
            }
            composable(Screen.Dashboard.route) {
                DashboardScreen(
                    viewModel = hiltViewModel<DashboardViewModel>(),
                    onOpenScanner = { navController.navigate(Screen.Scanner.route) },
                    onOpenSettings = { navController.navigate(Screen.Settings.route) },
                    onOpenResults = { navController.navigate(Screen.Results.route) },
                    onOpenWatchlist = { navController.navigate(Screen.Watchlist.route) },
                    onLogout = {
                        mainViewModel.logout()
                        navController.navigate(Screen.Login.route) {
                            popUpTo(0) { inclusive = true }
                        }
                    }
                )
            }
            composable(Screen.Scanner.route) {
                ScannerScreen(
                    viewModel = hiltViewModel<ScannerViewModel>(),
                    onShowResults = {
                        navController.navigate(Screen.Results.route) {
                            popUpTo(navController.graph.findStartDestination().id) {
                                saveState = true
                            }
                            launchSingleTop = true
                            restoreState = true
                        }
                    },
                    onBack = { navController.popBackStack() }
                )
            }
            composable(Screen.Settings.route) {
                ScannerSettingsScreen(
                    viewModel = hiltViewModel<SettingsViewModel>(),
                    onBack = { navController.popBackStack() }
                )
            }
            composable(Screen.Results.route) {
                ResultsScreen(
                    viewModel = hiltViewModel<ResultsViewModel>(),
                    onBack = { navController.popBackStack() }
                )
            }
            composable(Screen.Watchlist.route) {
                WatchlistScreen(
                    viewModel = hiltViewModel<SettingsViewModel>(),
                    onBack = { navController.popBackStack() }
                )
            }
            composable(Screen.History.route) {
                HistoryScreen(onBack = { navController.popBackStack() })
            }
            composable(Screen.Login.route) {
                val authViewModel = hiltViewModel<AuthViewModel>()
                LoginScreen(
                    viewModel = authViewModel,
                    onNavigateToRegister = { 
                        authViewModel.resetState()
                        navController.navigate(Screen.Register.route) 
                    },
                    onLoginSuccess = { 
                        mainViewModel.checkAuth()
                        navController.navigate(Screen.Dashboard.route) {
                            popUpTo(Screen.Login.route) { inclusive = true }
                        }
                    }
                )
            }
            composable(Screen.Register.route) {
                val authViewModel = hiltViewModel<AuthViewModel>()
                RegisterScreen(
                    viewModel = authViewModel,
                    onNavigateToLogin = { 
                        authViewModel.resetState()
                        navController.popBackStack() 
                    },
                    onRegisterSuccess = {
                        // After registration, go to Login instead of Dashboard
                        navController.navigate(Screen.Login.route) {
                            popUpTo(Screen.Register.route) { inclusive = true }
                        }
                    }
                )
            }
        }
    }
}
