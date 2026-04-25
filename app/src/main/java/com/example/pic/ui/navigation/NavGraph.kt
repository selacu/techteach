package com.example.pic.ui.navigation

import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.navigation.NavHostController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.navArgument
import com.example.pic.ui.screens.ArticleDetailScreen
import com.example.pic.ui.screens.ArticleUploadScreen
import com.example.pic.ui.screens.AdminLoginScreen
import com.example.pic.ui.screens.CustomerServiceScreen
import com.example.pic.ui.screens.EnrolledClassesScreen
import com.example.pic.ui.screens.ExamScreen
import com.example.pic.ui.screens.FavoritesScreen
import com.example.pic.ui.screens.HistoryResultsScreen
import com.example.pic.ui.screens.HomeScreen
import com.example.pic.ui.screens.KnowledgeScreen
import com.example.pic.ui.screens.LoginScreen
import com.example.pic.ui.screens.PaymentScreen
import com.example.pic.ui.screens.ProfileScreen
import com.example.pic.ui.screens.QuizScreen
import com.example.pic.ui.screens.RegisterScreen
import com.example.pic.ui.viewmodel.AuthViewModel

@Composable
fun SetupNavGraph(
    navController: NavHostController,
    authViewModel: AuthViewModel,
    startDestination: String = Screen.Home.route,
    modifier: Modifier = Modifier
) {
    NavHost(
        navController = navController,
        startDestination = startDestination,
        modifier = modifier
    ) {
        composable(route = Screen.Home.route) {
            HomeScreen(
                navController = navController,
                authViewModel = authViewModel
            )
        }
        
        composable(route = Screen.Knowledge.route) {
            KnowledgeScreen(navController = navController)
        }
        
        composable(route = Screen.Exam.route) {
            ExamScreen(navController = navController)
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
                articleId = articleId,
                authViewModel = authViewModel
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
        
        composable(
            route = Screen.Payment.route + "/{className}/{languageName}/{price}",
            arguments = listOf(
                navArgument("className") { type = androidx.navigation.NavType.StringType },
                navArgument("languageName") { type = androidx.navigation.NavType.StringType },
                navArgument("price") { type = androidx.navigation.NavType.StringType }
            )
        ) { backStackEntry ->
            val className = backStackEntry.arguments?.getString("className") ?: ""
            val languageName = backStackEntry.arguments?.getString("languageName") ?: ""
            val priceStr = backStackEntry.arguments?.getString("price") ?: "0.0"
            val price = priceStr.toDoubleOrNull() ?: 0.0
            
            PaymentScreen(
                navController = navController,
                authViewModel = authViewModel,
                className = className,
                languageName = languageName,
                price = price
            )
        }
        
        composable(route = Screen.EnrolledClasses.route) {
            EnrolledClassesScreen(
                navController = navController,
                authViewModel = authViewModel
            )
        }
        
        composable(
            route = Screen.Quiz.route + "/{languageName}",
            arguments = listOf(
                navArgument("languageName") { type = androidx.navigation.NavType.StringType }
            )
        ) { backStackEntry ->
            val languageName = backStackEntry.arguments?.getString("languageName") ?: ""
            QuizScreen(
                navController = navController,
                authViewModel = authViewModel,
                languageName = languageName
            )
        }
        
        composable(route = Screen.HistoryResults.route) {
            HistoryResultsScreen(
                navController = navController,
                authViewModel = authViewModel
            )
        }
        
        composable(route = Screen.Favorites.route) {
            FavoritesScreen(
                navController = navController,
                authViewModel = authViewModel
            )
        }
        
        composable(route = Screen.CustomerService.route) {
            CustomerServiceScreen(
                navController = navController,
                authViewModel = authViewModel
            )
        }
        
        composable(route = Screen.AdminLogin.route) {
            AdminLoginScreen(
                navController = navController
            )
        }
        
        composable(route = Screen.ArticleUpload.route) {
            ArticleUploadScreen(
                navController = navController
            )
        }
    }
}
