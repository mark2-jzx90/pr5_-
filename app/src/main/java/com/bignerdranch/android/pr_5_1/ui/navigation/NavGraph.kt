package com.bignerdranch.android.pr_5_1.ui.navigation

import androidx.compose.runtime.Composable
import androidx.navigation.NavHostController
import androidx.navigation.NavType
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import androidx.navigation.navArgument
import com.bignerdranch.android.pr_5_1.ui.screens.DetailScreen
import com.bignerdranch.android.pr_5_1.ui.screens.ListScreen

@Composable
fun NavGraph(
    isDark: Boolean,
    onThemeChange: () -> Unit,
    navController: NavHostController = rememberNavController()
) {
    NavHost(
        navController = navController,
        startDestination = "list"
    ) {
        // Экран со списком специальностей
        composable("list") {
            ListScreen(
                isDark = isDark,
                onThemeChange = onThemeChange,
                onSpecialtyClick = { id ->
                    navController.navigate("detail/$id")
                }
            )
        }

        // Экран с подробной информацией
        composable(
            route = "detail/{specialtyId}",
            arguments = listOf(navArgument("specialtyId") { type = NavType.IntType })
        ) { entry ->
            val specialtyId = entry.arguments?.getInt("specialtyId") ?: 1
            DetailScreen(
                specialtyId = specialtyId,
                onBack = { navController.popBackStack() }
            )
        }
    }
}
