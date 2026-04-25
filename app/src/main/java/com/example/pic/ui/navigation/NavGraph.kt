package com.example.pic.ui.navigation

import androidx.compose.runtime.Composable
import androidx.navigation.NavHostController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import com.example.pic.ui.screens.ArticleDetailScreen
import com.example.pic.ui.screens.ExamScreen
import com.example.pic.ui.screens.HomeScreen
import com.example.pic.ui.screens.KnowledgeScreen
import com.example.pic.ui.screens.LoginScreen
import com.example.pic.ui.screens.ProfileScreen
import com.example.pic.ui.screens.RegisterScreen
import com.example.pic.ui.viewmodel.AuthViewModel

@Composable
fun SetupNavGraph(
    navController: NavHostController,
    authViewModel: AuthViewModel,
    startDestination: String = Screen.Home.route
) {
    NavHost(
        navController = navController,
        startDestination = startDestination
    ) {
        composable(route = Screen.Home.route) {
            HomeScreen(navController = navController)
        }
        
        composable(route = Screen.Knowledge.route) {
            KnowledgeScreen(navController = navController)
        }
        
        composable(route = Screen.Exam.route) {
            ExamScreen()
        }
        
        composable(route = Screen.Profile.route) {
            ProfileScreen(
                navController = navController,
                authViewModel = authViewModel
            )
        }
        
        composable(route = Screen.Login.route) {
            LoginScreen(
                navController = navController,
                authViewModel = authViewModel
            )
        }
        
        composable(route = Screen.Register.route) {
            RegisterScreen(
                navController = navController,
                authViewModel = authViewModel
            )
        }
        
        composable(
            route = Screen.ArticleDetail.route + "/{articleId}",
            arguments = listOf(
                androidx.navigation.navArgument("articleId") {
                    type = androidx.navigation.NavType.IntType
                }
            )
        ) { backStackEntry ->
            val articleId = backStackEntry.arguments?.getInt("articleId") ?: 0
            ArticleDetailScreen(
                navController = navController,
                articleId = articleId
            )
        }
        
        composable(
            route = Screen.LanguageKnowledge.route + "/{languageId}",
            arguments = listOf(
                androidx.navigation.navArgument("languageId") {
                    type = androidx.navigation.NavType.IntType
                }
            )
        ) { backStackEntry ->
            val languageId = backStackEntry.arguments?.getInt("languageId") ?: 0
            KnowledgeScreen(
                navController = navController,
                initialLanguageId = languageId
            )
        }
    }
}
