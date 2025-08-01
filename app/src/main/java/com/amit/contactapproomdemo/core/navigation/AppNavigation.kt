package com.amit.contactapproomdemo.core.navigation

import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.navigation.NavHostController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import com.amit.contactapproomdemo.features.home.presentation.HomeScreen

@Composable
fun AppNavigation(navController: NavHostController,modifier: Modifier = Modifier,) {
    NavHost(navController, startDestination = AppRoutes.Home.route){
        composable(AppRoutes.Home.route){
            HomeScreen()
        }
    }

}
