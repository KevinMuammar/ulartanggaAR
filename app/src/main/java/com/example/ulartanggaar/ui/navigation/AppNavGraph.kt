package com.example.ulartanggaar.ui.navigation

import androidx.compose.runtime.Composable
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import androidx.compose.runtime.remember
import androidx.compose.ui.platform.LocalContext
import com.example.ulartanggaar.data.pref.OnboardingPrefs
import com.example.ulartanggaar.ui.screen.ArScannerScreen
import com.example.ulartanggaar.ui.screen.HomeScreen
import com.example.ulartanggaar.ui.screen.OnboardingScreen
import com.example.ulartanggaar.ui.screen.SplashScreen

@Composable
fun AppNavGraph() {
    val navController = rememberNavController()
    val context = LocalContext.current
    val onboardingPrefs = remember { OnboardingPrefs(context) }

    NavHost(
        navController = navController,
        startDestination = AppRoute.Splash.route
    ) {
        composable(AppRoute.Splash.route) {
            SplashScreen(
                onFinished = {
                    val nextRoute = if (onboardingPrefs.isOnboardingFinished()) {
                        AppRoute.Home.route
                    } else {
                        AppRoute.Onboarding.route
                    }
                    navController.navigate(nextRoute) {
                        popUpTo(AppRoute.Splash.route) { inclusive = true }
                    }
                }
            )
        }
        composable(AppRoute.Onboarding.route) {
            OnboardingScreen(
                onFinished = {
                    onboardingPrefs.setOnboardingFinished(true)
                    navController.navigate(AppRoute.Home.route) {
                        popUpTo(AppRoute.Onboarding.route) { inclusive = true }
                    }
                }
            )
        }
        composable(AppRoute.Home.route) {
            HomeScreen(
                onStartScan = { navController.navigate(AppRoute.ArScanner.route) },
                onShowHelp = { navController.navigate(AppRoute.Onboarding.route) }
            )
        }
        composable(AppRoute.ArScanner.route) {
            ArScannerScreen(
                onBack = { navController.popBackStack() }
            )
        }
    }
}
