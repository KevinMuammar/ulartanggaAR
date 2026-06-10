package com.example.ulartanggaar.ui.navigation

sealed class AppRoute(val route: String) {
    data object Splash : AppRoute("splash")
    data object Onboarding : AppRoute("onboarding")
    data object Home : AppRoute("home")
    data object ArScanner : AppRoute("ar_scanner")
}
