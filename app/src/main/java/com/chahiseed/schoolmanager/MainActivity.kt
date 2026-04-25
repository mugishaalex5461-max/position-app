package com.chahiseed.schoolmanager

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.chahiseed.schoolmanager.data.AppRepository
import com.chahiseed.schoolmanager.ui.SchoolAppScaffold
import com.chahiseed.schoolmanager.ui.SchoolTheme
import com.chahiseed.schoolmanager.ui.screens.DetailScreen
import com.chahiseed.schoolmanager.ui.screens.DashboardScreen
import com.chahiseed.schoolmanager.ui.screens.LoginScreen

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            SchoolTheme {
                SchoolManagerApp()
            }
        }
    }
}

@Composable
fun SchoolManagerApp() {
    val navController = rememberNavController()
    var signedIn by remember { mutableStateOf(false) }

    NavHost(
        navController = navController,
        startDestination = if (signedIn) "dashboard" else "login"
    ) {
        composable("login") {
            LoginScreen(
                onLogin = {
                    signedIn = true
                    navController.navigate("dashboard") {
                        popUpTo("login") { inclusive = true }
                    }
                }
            )
        }
        composable("dashboard") {
            SchoolAppScaffold(
                onOpenDetail = { moduleId -> navController.navigate("detail/$moduleId") },
                onLogout = {
                    signedIn = false
                    navController.navigate("login") {
                        popUpTo("dashboard") { inclusive = true }
                    }
                }
            )
        }
        composable("detail/{moduleId}") { backStackEntry ->
            val moduleId = backStackEntry.arguments?.getString("moduleId").orEmpty()
            DetailScreen(
                module = AppRepository.getModule(moduleId),
                onBack = { navController.popBackStack() }
            )
        }
    }
}
