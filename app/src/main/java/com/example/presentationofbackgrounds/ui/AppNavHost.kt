package com.example.presentationofbackgrounds.ui

import androidx.compose.runtime.Composable
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.NavHostController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.example.presentationofbackgrounds.viewmodels.ViewerViewModel

@Composable
fun AppNavHost(
    navController: NavHostController = rememberNavController()
) {
    val viewerViewModel: ViewerViewModel = viewModel()

    NavHost(
        navController = navController,
        startDestination = "main"
    ) {
        composable(
            route = "main"
        ) {
            Main(
                viewerViewModel,
                toViewer = { navController.navigate("viewer") }
            )
        }

        composable(
            route = "viewer"
        ) {
            ViewerBackground(
                viewerViewModel,
                toBack = { navController.navigateUp() }
            )
        }
    }
}