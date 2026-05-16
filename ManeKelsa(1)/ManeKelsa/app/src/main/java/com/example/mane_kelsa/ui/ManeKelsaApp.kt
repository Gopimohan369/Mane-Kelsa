package com.example.mane_kelsa.ui

import androidx.compose.runtime.Composable
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.example.mane_kelsa.ui.screens.HomeScreen
import com.example.mane_kelsa.ui.screens.LoginScreen
import com.example.mane_kelsa.ui.screens.RoleSelectionScreen
import com.example.mane_kelsa.ui.screens.SplashScreen
import com.example.mane_kelsa.ui.screens.WorkerProfileScreen

@Composable
fun ManeKelsaApp() {
    val navController = rememberNavController()
    NavHost(navController = navController, startDestination = "splash") {
        composable("splash") {
            SplashScreen(onSplashFinished = {
                navController.navigate("role_selection") {
                    popUpTo("splash") { inclusive = true }
                }
            })
        }
        composable("login") {
            LoginScreen(onLoginSuccess = {
                navController.navigate("home") {
                    popUpTo("login") { inclusive = true }
                }
            })
        }
        composable("role_selection") {
            RoleSelectionScreen(
                onRoleSelected = { role ->
                    if (role == "Worker") {
                        navController.navigate("worker_profile")
                    } else {
                        navController.navigate("home")
                    }
                }
            )
        }
        composable("worker_profile") {
            WorkerProfileScreen(onProfileCreated = {
                navController.navigate("home") {
                    popUpTo("worker_profile") { inclusive = true }
                }
            })
        }
        composable("home") {
            HomeScreen()
        }
    }
}
