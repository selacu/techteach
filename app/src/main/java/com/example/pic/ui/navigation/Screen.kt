package com.example.pic.ui.navigation

sealed class Screen(val route: String) {
    object Home : Screen("home")
    object Knowledge : Screen("knowledge")
    object Exam : Screen("exam")
    object Profile : Screen("profile")
    object ArticleDetail : Screen("article_detail")
    object LanguageKnowledge : Screen("language_knowledge")
    object Login : Screen("login")
    object Register : Screen("register")
    object Payment : Screen("payment")
    object EnrolledClasses : Screen("enrolled_classes")
    object Quiz : Screen("quiz")
    object HistoryResults : Screen("history_results")
    object Favorites : Screen("favorites")
    object CustomerService : Screen("customer_service")
    object AdminLogin : Screen("admin_login")
    object ArticleUpload : Screen("article_upload")
}
