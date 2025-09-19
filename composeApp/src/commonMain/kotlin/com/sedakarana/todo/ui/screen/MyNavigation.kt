package com.sedakarana.todo.ui.screen

import androidx.compose.runtime.Composable
import androidx.navigation.NavType
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import androidx.navigation.navArgument
import com.sedakarana.todo.data.entity.Task
import kotlinx.serialization.json.Json
import kotlinx.serialization.decodeFromString

@Composable
fun MyNavigation() {
    val navController = rememberNavController()
    NavHost(navController = navController, startDestination = "main") {
        composable("main") {
            Main(navController = navController)
        }
        composable("add") {
            Add(navController = navController)
        }
        composable(
            "detail/{task}",
            arguments = listOf(
                navArgument("task") { type = NavType.StringType }
            )
        ) {
            val json = it.arguments?.getString("task")!!
            val task = Json.decodeFromString<Task>(json)
            Detail(navController = navController, task = task)
        }
    }
}