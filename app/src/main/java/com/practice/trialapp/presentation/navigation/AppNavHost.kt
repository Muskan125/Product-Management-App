package com.practice.trialapp.presentation.navigation

import androidx.compose.runtime.Composable
import androidx.navigation.NavHostController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.practice.trialapp.presentation.Screen1
import com.practice.trialapp.presentation.Screen2
import com.practice.trialapp.presentation.Screen3
import com.practice.trialapp.presentation.Screen4


@Composable
fun AppNavHost(
    navController: NavHostController = rememberNavController()
) {
    NavHost(navController = navController, startDestination = AppRoutes.Screen1) {
        composable<AppRoutes.Screen1> {
            Screen1(
                onNavigateToScreen = { navController.navigate(AppRoutes.Screen2) }
            )
        }
        composable<AppRoutes.Screen2> {
            Screen2(
                onNavigateToScreen = { navController.navigate(AppRoutes.Screen3) }
            )
        }
        composable<AppRoutes.Screen3> {
            Screen3(
                onNavigateToScreen = { navController.navigate(AppRoutes.Screen4) }
            )
        }
        composable<AppRoutes.Screen4>{
            Screen4(
                onNavigateToScreen = {navController.navigate(AppRoutes.Screen1)}
            )
        }
    }
}