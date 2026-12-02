package com.example.task11.ui.navigation

import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Scaffold
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.example.task11.ui.apps.AppsScreen
import com.example.task11.ui.details.AppDetailsScreen

@Composable
fun AppNavHost(modifier: Modifier = Modifier) {
    val navController = rememberNavController()
    NavHost(navController = navController, startDestination = AppsRoute, modifier = modifier) {
        composable<AppsRoute> {
            Scaffold(modifier = Modifier.fillMaxSize()) { innerPadding ->
                AppsScreen(
                    onAppClick = { appId -> navController.navigate(AppDetailsRoute(appId)) },
                    modifier = Modifier.padding(innerPadding),
                )
            }
        }
        composable<AppDetailsRoute> {
            AppDetailsScreen(onBackClick = navController::popBackStack)
        }
    }
}
