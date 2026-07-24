package com.example.jetpack.Class13NavBar

import androidx.compose.runtime.Composable
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController

@Composable
fun NavHostClass() {
    val navController = rememberNavController()

    NavHost(
        navController = navController,
        startDestination = NavClass.Home,
    ) {
        composable<NavClass.Home> {
            NavBarHomeScreen(navController)
        }
        composable<NavClass.Notification> {
            NavBarNotificationScreen(navController)
        }
        composable<NavClass.Search> {
            NavBarSearchScreen(navController)
        }
        composable<NavClass.Profile> {
            NavBarProfileScreen(navController)
        }
    }
}

