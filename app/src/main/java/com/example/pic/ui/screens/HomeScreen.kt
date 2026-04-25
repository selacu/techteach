package com.example.pic.ui.screens

import android.graphics.Color
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowForward
import androidx.compose.material.icons.filled.Favorite
import androidx.compose.material.icons.filled.FavoriteBorder
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.runtime.collectAsState
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.toArgb
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.NavController
import com.example.pic.data.entity.Article
import com.example.pic.data.entity.Language
import com.example.pic.ui.navigation.Screen
import com.example.pic.ui.viewmodel.AuthViewModel
import com.example.pic.ui.viewmodel.MainViewModel
import androidx.compose.ui.graphics.Color as ComposeColor
import kotlinx.coroutines.launch

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun HomeScreen(
    navController: NavController,
    authViewModel: AuthViewModel,
    viewModel: MainViewModel = viewModel()
) {
    val languages by viewModel.allLanguages.collectAsState(initial = emptyList())
    val recommendedArticles by viewModel.recommendedArticles.collectAsState(initial = emptyList())
    val uiState by authViewModel.uiState.collectAsStateWithLifecycle()
    val coroutineScope = rememberCoroutineScope()
    
    LaunchedEffect(uiState.isLoggedIn) {
        if (uiState.isLoggedIn) {
            authViewModel.loadFavorites()
        }
    }
    
    Scaffold(
        topBar = {
            TopAppBar(
                title = {
                    Text(
                        text = "编程网校",
                        fontWeight = FontWeight.Bold,
                        fontSize = 20.sp
                    )
                },
                colors = TopAppBarDefaults.topAppBarColors(
                    containerColor = MaterialTheme.colorScheme.primaryContainer
                )
            )
        }
    ) { paddingValues ->
        LazyColumn(
            modifier = Modifier
                .fillMaxSize()
                .padding(paddingValues),
            contentPadding = PaddingValues(16.dp),
            verticalArrangement = Arrangement.spacedBy(16.dp)
        ) {
            item {
                Text(
                    text = "编程语言",
                    fontSize = 18.sp,
                    fontWeight = FontWeight.Bold
                )
            }
            
            item {
                LanguageGrid(
                    languages = languages,
                    onLanguageClick = { language ->
                        navController.navigate("${Screen.LanguageKnowledge.route}/${language.id}")
                    }
                )
            }
            
            item {
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Text(
                        text = "推荐文章",
                        fontSize = 18.sp,
                        fontWeight = FontWeight.Bold
                    )
                    TextButton(onClick = { navController.navigate(Screen.Knowledge.route) }) {
                        Text(text = "查看全部")
                        Icon(
                            imageVector = Icons.AutoMirrored.Filled.ArrowForward,
                            contentDescription = null,
                            modifier = Modifier.size(16.dp)
                        )
                    }
                }
            }
            
            items(recommendedArticles) { article ->
                val isFavorite = uiState.favoriteArticleIds.contains(article.id)
                ArticleCard(
                    article = article,
                    isFavorite = isFavorite,
                    onArticleClick = {
                        navController.navigate("${Screen.ArticleDetail.route}/${article.id}")
                    },
                    onFavoriteClick = {
                        if (uiState.isLoggedIn) {
                            coroutineScope.launch {
                                authViewModel.toggleFavorite(article.id)
                            }
                        } else {
                            navController.navigate(Screen.Login.route)
                        }
                    }
                )
            }
        }
    }
}

@Composable
fun LanguageGrid(
    languages: List<Language>,
    onLanguageClick: (Language) -> Unit
) {
    val firstRow = languages.take(4)
    val secondRow = languages.drop(4).take(4)
    
    Column(
        verticalArrangement = Arrangement.spacedBy(16.dp)
    ) {
        if (firstRow.isNotEmpty()) {
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceEvenly
            ) {
                firstRow.forEach { language ->
                    LanguageItem(
                        language = language,
                        onClick = { onLanguageClick(language) }
                    )
                }
            }
        }
        
        if (secondRow.isNotEmpty()) {
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceEvenly
            ) {
                secondRow.forEach { language ->
                    LanguageItem(
                        language = language,
                        onClick = { onLanguageClick(language) }
                    )
                }
            }
        }
    }
}

@Composable
fun LanguageItem(
    language: Language,
    onClick: () -> Unit
) {
    Column(
        horizontalAlignment = Alignment.CenterHorizontally,
        modifier = Modifier
            .clickable { onClick() }
            .padding(8.dp)
    ) {
        Box(
            modifier = Modifier
                .size(56.dp)
                .clip(CircleShape)
                .background(ComposeColor(language.color)),
            contentAlignment = Alignment.Center
        ) {
            Text(
                text = language.name.take(1),
                fontSize = 24.sp,
                fontWeight = FontWeight.Bold,
                color = ComposeColor.White
            )
        }
        
        Spacer(modifier = Modifier.height(8.dp))
        
        Text(
            text = language.name,
            fontSize = 12.sp,
            maxLines = 1
        )
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun ArticleCard(
    article: Article,
    isFavorite: Boolean,
    onArticleClick: () -> Unit,
    onFavoriteClick: () -> Unit
) {
    Card(
        modifier = Modifier.fillMaxWidth(),
        elevation = CardDefaults.cardElevation(defaultElevation = 2.dp),
        onClick = onArticleClick
    ) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(16.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Column(
                modifier = Modifier.weight(1f)
            ) {
                Text(
                    text = article.title,
                    fontSize = 16.sp,
                    fontWeight = FontWeight.Medium,
                    maxLines = 2,
                    overflow = TextOverflow.Ellipsis
                )
                
                Spacer(modifier = Modifier.height(8.dp))
                
                Text(
                    text = article.summary,
                    fontSize = 14.sp,
                    color = MaterialTheme.colorScheme.onSurfaceVariant,
                    maxLines = 3,
                    overflow = TextOverflow.Ellipsis
                )
            }
            
            IconButton(
                onClick = onFavoriteClick
            ) {
                Icon(
                    imageVector = if (isFavorite) Icons.Default.Favorite else Icons.Default.FavoriteBorder,
                    contentDescription = if (isFavorite) "取消收藏" else "收藏",
                    tint = if (isFavorite) MaterialTheme.colorScheme.error else MaterialTheme.colorScheme.onSurfaceVariant
                )
            }
        }
    }
}
