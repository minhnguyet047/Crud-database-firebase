package com.example.demo

import androidx.compose.runtime.Composable
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.example.demo.ui.*
import com.example.demo.ui.UpdateCourseScreen


@Composable
fun MyNavigation() {
    val navController = rememberNavController()

    NavHost(navController = navController, startDestination = "signin") {
        composable("signin") { LoginScreen(navController) }
        composable("signup") { SignUpScreen(navController) }
        composable("home") { CourseListScreen(navController) }
        composable("add") { AddCourseScreen(navController) }
        composable("update/{courseId}") { backStackEntry ->
            val id = backStackEntry.arguments?.getString("courseId") ?: ""
            UpdateCourseScreen(navController, id)
        }
    }
}
