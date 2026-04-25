package com.example.pic.data.repository

import com.example.pic.data.dao.ArticleDao
import com.example.pic.data.dao.LanguageDao
import com.example.pic.data.dao.UserDao
import com.example.pic.data.entity.Article
import com.example.pic.data.entity.Language
import com.example.pic.data.entity.User
import kotlinx.coroutines.flow.Flow

class Repository(
    private val languageDao: LanguageDao,
    private val articleDao: ArticleDao,
    private val userDao: UserDao
) {
    fun getAllLanguages(): Flow<List<Language>> = languageDao.getAllLanguages()
    
    fun getLanguageById(id: Int): Flow<Language?> = languageDao.getLanguageById(id)
    
    suspend fun insertLanguage(language: Language) = languageDao.insertLanguage(language)
    
    suspend fun insertLanguages(languages: List<Language>) = languageDao.insertLanguages(languages)
    
    suspend fun deleteAllLanguages() = languageDao.deleteAllLanguages()
    
    fun getAllArticles(): Flow<List<Article>> = articleDao.getAllArticles()
    
    fun getArticlesByLanguageId(languageId: Int): Flow<List<Article>> = 
        articleDao.getArticlesByLanguageId(languageId)
    
    fun getRecommendedArticles(): Flow<List<Article>> = articleDao.getRecommendedArticles()
    
    fun getArticleById(id: Int): Flow<Article?> = articleDao.getArticleById(id)
    
    suspend fun insertArticle(article: Article) = articleDao.insertArticle(article)
    
    suspend fun insertArticles(articles: List<Article>) = articleDao.insertArticles(articles)
    
    suspend fun deleteAllArticles() = articleDao.deleteAllArticles()
    
    fun getUserById(id: Int): Flow<User?> = userDao.getUserById(id)
    
    fun getUserByUsername(username: String): Flow<User?> = userDao.getUserByUsername(username)
    
    suspend fun login(username: String, password: String): User? = 
        userDao.login(username, password)
    
    suspend fun isUsernameExists(username: String): Boolean = 
        userDao.isUsernameExists(username) > 0
    
    suspend fun register(username: String, password: String, nickname: String? = null): Boolean {
        if (isUsernameExists(username)) {
            return false
        }
        val user = User(
            username = username,
            password = password,
            nickname = nickname
        )
        userDao.insertUser(user)
        return true
    }
    
    suspend fun updateUser(user: User) = userDao.updateUser(user)
    
    suspend fun deleteUser(id: Int) = userDao.deleteUser(id)
    
    suspend fun deleteAllUsers() = userDao.deleteAllUsers()
}
