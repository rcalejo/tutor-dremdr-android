package com.dremdr.tutor.navigation

import androidx.compose.runtime.Composable
import androidx.navigation.NavType
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import androidx.navigation.navArgument
import com.dremdr.tutor.ui.screens.HomeScreen
import com.dremdr.tutor.ui.screens.ModuleScreen
import com.dremdr.tutor.ui.screens.QuizScreen
import com.dremdr.tutor.ui.screens.ChatScreen

object Routes {
    const val HOME = "home"
    const val MODULE = "module/{moduleId}"
    const val QUIZ = "quiz/{moduleId}/{disciplina}"
    const val CHAT = "chat/{moduleId}"

    fun module(id: Int) = "module/$id"
    fun quiz(moduleId: Int, disciplina: String) = "quiz/$moduleId/$disciplina"
    fun chat(moduleId: Int) = "chat/$moduleId"
}

@Composable
fun TutorNavHost() {
    val navController = rememberNavController()

    NavHost(navController = navController, startDestination = Routes.HOME) {

        composable(Routes.HOME) {
            HomeScreen(
                onModuleClick = { moduleId ->
                    navController.navigate(Routes.module(moduleId))
                }
            )
        }

        composable(
            Routes.MODULE,
            arguments = listOf(navArgument("moduleId") { type = NavType.IntType })
        ) { backStackEntry ->
            val moduleId = backStackEntry.arguments?.getInt("moduleId") ?: 1
            ModuleScreen(
                moduleId = moduleId,
                onQuizClick = { disciplina ->
                    navController.navigate(Routes.quiz(moduleId, disciplina))
                },
                onChatClick = {
                    navController.navigate(Routes.chat(moduleId))
                },
                onBack = { navController.popBackStack() }
            )
        }

        composable(
            Routes.QUIZ,
            arguments = listOf(
                navArgument("moduleId") { type = NavType.IntType },
                navArgument("disciplina") { type = NavType.StringType }
            )
        ) { backStackEntry ->
            val moduleId = backStackEntry.arguments?.getInt("moduleId") ?: 1
            val disciplina = backStackEntry.arguments?.getString("disciplina") ?: "F"
            QuizScreen(
                moduleId = moduleId,
                disciplina = disciplina,
                onBack = { navController.popBackStack() }
            )
        }

        composable(
            Routes.CHAT,
            arguments = listOf(navArgument("moduleId") { type = NavType.IntType })
        ) { backStackEntry ->
            val moduleId = backStackEntry.arguments?.getInt("moduleId") ?: 1
            ChatScreen(
                moduleId = moduleId,
                onBack = { navController.popBackStack() }
            )
        }
    }
}
