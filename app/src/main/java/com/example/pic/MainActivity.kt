package com.example.pic

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.compose.currentBackStackEntryAsState
import androidx.navigation.compose.rememberNavController
import com.example.pic.data.entity.Article
import com.example.pic.data.entity.Language
import com.example.pic.ui.components.BottomNavigationBar
import com.example.pic.ui.navigation.SetupNavGraph
import com.example.pic.ui.theme.PicTheme
import com.example.pic.ui.viewmodel.AuthViewModel
import com.example.pic.ui.viewmodel.MainViewModel
import com.example.pic.util.ArticleFileGenerator
import kotlinx.coroutines.launch

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            PicTheme {
                ProgrammingSchoolApp()
            }
        }
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun ProgrammingSchoolApp(
    mainViewModel: MainViewModel = viewModel(),
    authViewModel: AuthViewModel = viewModel()
) {
    val navController = rememberNavController()
    val navBackStackEntry by navController.currentBackStackEntryAsState()
    val currentDestination = navBackStackEntry?.destination
    val currentRoute = currentDestination?.route
    
    val shouldShowBottomBar = remember(currentRoute) {
        currentRoute in listOf("home", "knowledge", "exam", "profile")
    }
    
    val context = LocalContext.current
    val coroutineScope = rememberCoroutineScope()
    
    LaunchedEffect(Unit) {
        coroutineScope.launch {
            DataInitializer.initializeData(mainViewModel, application = context.applicationContext as android.app.Application)
        }
    }
    
    Scaffold(
        modifier = Modifier.fillMaxSize(),
        bottomBar = {
            if (shouldShowBottomBar) {
                BottomNavigationBar(navController = navController)
            }
        }
    ) { innerPadding ->
        SetupNavGraph(
            navController = navController,
            authViewModel = authViewModel,
            startDestination = "home",
            modifier = Modifier.padding(innerPadding)
        )
    }
}

object DataInitializer {
    private var isInitialized = false
    
    suspend fun initializeData(viewModel: MainViewModel, application: android.app.Application) {
        if (isInitialized) return
        
        val languages = getDefaultLanguages()
        viewModel.insertLanguages(languages)
        
        ArticleFileGenerator.generateAllArticles(application)
        
        val articles = getDefaultArticles()
        viewModel.insertArticles(articles)
        
        isInitialized = true
    }
    
    private fun getDefaultLanguages(): List<Language> {
        return listOf(
            Language(
                name = "Java",
                iconName = "java",
                color = 0xFFB07219,
                description = "Java 是一种广泛使用的编程语言"
            ),
            Language(
                name = "Kotlin",
                iconName = "kotlin",
                color = 0xFF7F52FF,
                description = "Kotlin 是现代 Android 开发的首选语言"
            ),
            Language(
                name = "Python",
                iconName = "python",
                color = 0xFF3776AB,
                description = "Python 是一种简单易学的编程语言"
            ),
            Language(
                name = "JavaScript",
                iconName = "javascript",
                color = 0xFFF7DF1E,
                description = "JavaScript 是 Web 开发的核心语言"
            ),
            Language(
                name = "C++",
                iconName = "cpp",
                color = 0xFF00599C,
                description = "C++ 是一种高性能编程语言"
            ),
            Language(
                name = "C#",
                iconName = "csharp",
                color = 0xFF239120,
                description = "C# 是微软开发的编程语言"
            ),
            Language(
                name = "Go",
                iconName = "go",
                color = 0xFF00ADD8,
                description = "Go 是 Google 开发的编程语言"
            ),
            Language(
                name = "Swift",
                iconName = "swift",
                color = 0xFFFFAC45,
                description = "Swift 是 iOS 开发的首选语言"
            )
        )
    }
    
    private fun getDefaultArticles(): List<Article> {
        val currentTime = System.currentTimeMillis()
        return listOf(
            Article(
                title = "Java 基础入门教程",
                languageId = 1,
                fileName = "java_article_1.txt",
                summary = "本文介绍 Java 编程语言的基础知识，包括变量、数据类型、运算符等核心概念。",
                createdAt = currentTime - 86400000 * 1,
                isRecommended = true
            ),
            Article(
                title = "Kotlin 协程详解",
                languageId = 2,
                fileName = "kotlin_article_1.txt",
                summary = "深入理解 Kotlin 协程的工作原理和使用方法，掌握异步编程的最佳实践。",
                createdAt = currentTime - 86400000 * 2,
                isRecommended = true
            ),
            Article(
                title = "Python 数据科学入门",
                languageId = 3,
                fileName = "python_article_1.txt",
                summary = "使用 Python 进行数据分析和可视化，学习 NumPy、Pandas 和 Matplotlib 的基本用法。",
                createdAt = currentTime - 86400000 * 3,
                isRecommended = true
            ),
            Article(
                title = "JavaScript ES6+ 新特性",
                languageId = 4,
                fileName = "javascript_article_1.txt",
                summary = "探索 JavaScript ES6 及更高版本的新特性，包括箭头函数、解构赋值、Promise 等。",
                createdAt = currentTime - 86400000 * 4,
                isRecommended = true
            ),
            Article(
                title = "C++ 智能指针详解",
                languageId = 5,
                fileName = "cpp_article_1.txt",
                summary = "理解 C++ 智能指针的工作原理，包括 unique_ptr、shared_ptr 和 weak_ptr 的使用场景。",
                createdAt = currentTime - 86400000 * 5,
                isRecommended = false
            ),
            Article(
                title = "C# ASP.NET Core Web API",
                languageId = 6,
                fileName = "csharp_article_1.txt",
                summary = "学习使用 C# 和 ASP.NET Core 构建 RESTful Web API，掌握路由、控制器、模型绑定等概念。",
                createdAt = currentTime - 86400000 * 6,
                isRecommended = false
            ),
            Article(
                title = "Go 并发编程指南",
                languageId = 7,
                fileName = "go_article_1.txt",
                summary = "深入理解 Go 语言的并发模型，学习 goroutine、channel 和 sync 包的使用方法。",
                createdAt = currentTime - 86400000 * 7,
                isRecommended = false
            ),
            Article(
                title = "Swift UI 入门教程",
                languageId = 8,
                fileName = "swift_article_1.txt",
                summary = "学习使用 SwiftUI 构建 iOS 应用界面，掌握声明式 UI 编程的核心概念和最佳实践。",
                createdAt = currentTime - 86400000 * 8,
                isRecommended = false
            )
        )
    }
}
