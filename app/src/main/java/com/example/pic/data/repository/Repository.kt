package com.example.pic.data.repository

import com.example.pic.data.dao.ArticleDao
import com.example.pic.data.dao.EnrolledClassDao
import com.example.pic.data.dao.FavoriteDao
import com.example.pic.data.dao.LanguageDao
import com.example.pic.data.dao.QuizResultDao
import com.example.pic.data.dao.UserDao
import com.example.pic.data.entity.Article
import com.example.pic.data.entity.EnrolledClass
import com.example.pic.data.entity.Favorite
import com.example.pic.data.entity.Language
import com.example.pic.data.entity.QuizResult
import com.example.pic.data.entity.User
import kotlinx.coroutines.flow.Flow

class Repository(
    private val languageDao: LanguageDao,
    private val articleDao: ArticleDao,
    private val userDao: UserDao,
    private val enrolledClassDao: EnrolledClassDao,
    private val quizResultDao: QuizResultDao,
    private val favoriteDao: FavoriteDao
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
    
    fun getEnrolledClassesByUserId(userId: Int): Flow<List<EnrolledClass>> = 
        enrolledClassDao.getEnrolledClassesByUserId(userId)
    
    fun getEnrolledClassCountByUserId(userId: Int): Flow<Int> = 
        enrolledClassDao.getEnrolledClassCountByUserId(userId)
    
    suspend fun isClassEnrolled(userId: Int, className: String): Boolean = 
        enrolledClassDao.isClassEnrolled(userId, className) != null
    
    suspend fun enrollClass(userId: Int, className: String, languageName: String, price: Double): Boolean {
        if (isClassEnrolled(userId, className)) {
            return false
        }
        val enrolledClass = EnrolledClass(
            userId = userId,
            className = className,
            languageName = languageName,
            price = price
        )
        enrolledClassDao.insertEnrolledClass(enrolledClass)
        return true
    }
    
    fun getQuizResultsByUserId(userId: Int): Flow<List<QuizResult>> = 
        quizResultDao.getQuizResultsByUserId(userId)
    
    fun getQuizResultsByUserIdAndLanguage(userId: Int, languageName: String): Flow<List<QuizResult>> = 
        quizResultDao.getQuizResultsByUserIdAndLanguage(userId, languageName)
    
    suspend fun insertQuizResult(quizResult: QuizResult) = 
        quizResultDao.insertQuizResult(quizResult)
    
    fun getQuizResultCountByUserId(userId: Int): Flow<Int> = 
        quizResultDao.getQuizResultCountByUserId(userId)
    
    fun getFavoritesByUserId(userId: Int): Flow<List<Favorite>> = 
        favoriteDao.getFavoritesByUserId(userId)
    
    fun getFavoriteArticleIdsByUserId(userId: Int): Flow<List<Int>> = 
        favoriteDao.getFavoriteArticleIdsByUserId(userId)
    
    fun getFavoriteCountByUserId(userId: Int): Flow<Int> = 
        favoriteDao.getFavoriteCountByUserId(userId)
    
    suspend fun isFavorite(userId: Int, articleId: Int): Boolean = 
        favoriteDao.isFavorite(userId, articleId)
    
    suspend fun toggleFavorite(userId: Int, articleId: Int): Boolean {
        val isFavorited = favoriteDao.isFavorite(userId, articleId)
        return if (isFavorited) {
            favoriteDao.deleteFavoriteByUserIdAndArticleId(userId, articleId)
            false
        } else {
            val favorite = Favorite(userId = userId, articleId = articleId)
            favoriteDao.insertFavorite(favorite)
            true
        }
    }
}
