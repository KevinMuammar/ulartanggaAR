package com.example.ulartanggaar.ui.navigation

import androidx.compose.runtime.Composable
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.example.ulartanggaar.ui.screen.ArScannerScreen
import com.example.ulartanggaar.ui.screen.HomeScreen
import com.example.ulartanggaar.ui.screen.SplashScreen

@Composable
fun AppNavGraph() {
    val navController = rememberNavController()

    NavHost(
        navController = navController,
        startDestination = AppRoute.Splash.route
    ) {
        composable(AppRoute.Splash.route) {
            SplashScreen(
                onFinished = {
                    navController.navigate(AppRoute.Home.route) {
                        popUpTo(AppRoute.Splash.route) { inclusive = true }
                    }
                }
            )
        }
        composable(AppRoute.Home.route) {
            HomeScreen(
                onStartScan = { navController.navigate(AppRoute.ArScanner.route) }
            )
        }
        composable(AppRoute.ArScanner.route) {
            ArScannerScreen(
                onBack = { navController.popBackStack() }
            )
        }
    }
}
