package com.example.pic.ui.viewmodel

import android.app.Application
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.viewModelScope
import com.example.pic.data.database.AppDatabase
import com.example.pic.data.entity.Article
import com.example.pic.data.entity.Language
import com.example.pic.data.repository.Repository
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch

class MainViewModel(application: Application) : AndroidViewModel(application) {
    private val repository: Repository
    
    init {
        val database = AppDatabase.getDatabase(application)
        repository = Repository(
            database.languageDao(), 
            database.articleDao(), 
            database.userDao(),
            database.enrolledClassDao(),
            database.quizResultDao(),
            database.favoriteDao()
        )
    }
    
    val allLanguages: Flow<List<Language>> = repository.getAllLanguages()
    val allArticles: Flow<List<Article>> = repository.getAllArticles()
    val recommendedArticles: Flow<List<Article>> = repository.getRecommendedArticles()
    
    fun getArticlesByLanguageId(languageId: Int): Flow<List<Article>> = 
        repository.getArticlesByLanguageId(languageId)
    
    fun getArticleById(id: Int): Flow<Article?> = repository.getArticleById(id)
    
    fun getLanguageById(id: Int): Flow<Language?> = repository.getLanguageById(id)
    
    fun insertLanguage(language: Language) {
        viewModelScope.launch {
            repository.insertLanguage(language)
        }
    }
    
    fun insertArticle(article: Article) {
        viewModelScope.launch {
            repository.insertArticle(article)
        }
    }
    
    fun insertLanguages(languages: List<Language>) {
        viewModelScope.launch {
            repository.insertLanguages(languages)
        }
    }
    
    fun insertArticles(articles: List<Article>) {
        viewModelScope.launch {
            repository.insertArticles(articles)
        }
    }
    
    fun deleteAllData() {
        viewModelScope.launch {
            repository.deleteAllArticles()
            repository.deleteAllLanguages()
        }
    }
    
    private val _selectedLanguageId = MutableStateFlow<Int?>(null)
    val selectedLanguageId: StateFlow<Int?> = _selectedLanguageId.asStateFlow()
    
    fun setSelectedLanguageId(id: Int?) {
        _selectedLanguageId.value = id
    }
}
