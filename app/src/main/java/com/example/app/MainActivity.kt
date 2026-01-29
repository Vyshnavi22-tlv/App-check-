package com.example.app   // keep

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            MaterialTheme {
                AppNavHost()
            }
        }
    }
}

@Composable
fun AppNavHost() {
    val navController = rememberNavController()

    NavHost(
        navController = navController,
        startDestination = NavRoutes.AUTH
    ) {
        composable(NavRoutes.AUTH) {
            AuthScreen(
                onAuthSuccess = {
                    navController.navigate(NavRoutes.DASHBOARD) {
                        popUpTo(NavRoutes.AUTH) { inclusive = true }
                    }
                }
            )
        }

        composable(NavRoutes.DASHBOARD) {
            DashboardScreen(
                onOpenGroupFinder = {
                    navController.navigate(NavRoutes.GROUP_FINDER)
                }
            )
        }

        composable(NavRoutes.GROUP_FINDER) {
            StudyGroupFinderScreen(
                onBack = { navController.popBackStack() },
                onOpenRoom = { groupId, groupTitle ->
                    navController.navigate(
                        "private_room/$groupId/${groupTitle}"
                    )
                }
            )
        }
        composable(
            route = NavRoutes.PRIVATE_ROOM
        ) { backStackEntry ->
            val groupId = backStackEntry.arguments?.getString("groupId") ?: ""
            val groupTitle = backStackEntry.arguments?.getString("groupTitle") ?: "Room"

            PrivateRoomScreen(
                groupId = groupId,
                title = groupTitle,
                onBack = { navController.popBackStack() }
            )
        }

    }
}
