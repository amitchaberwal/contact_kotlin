package com.amit.contactapproomdemo.core.navigation

sealed class AppRoutes(val route: String) {
    data object Home: AppRoutes("home")
}
