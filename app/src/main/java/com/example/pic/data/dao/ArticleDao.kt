package com.example.pic.data.dao

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.Query
import androidx.room.Update
import com.example.pic.data.entity.Article
import kotlinx.coroutines.flow.Flow

@Dao
interface ArticleDao {
    @Query("SELECT * FROM articles ORDER BY createdAt DESC")
    fun getAllArticles(): Flow<List<Article>>

    @Query("SELECT * FROM articles WHERE languageId = :languageId ORDER BY createdAt DESC")
    fun getArticlesByLanguageId(languageId: Int): Flow<List<Article>>

    @Query("SELECT * FROM articles WHERE isRecommended = 1 ORDER BY createdAt DESC")
    fun getRecommendedArticles(): Flow<List<Article>>

    @Query("SELECT * FROM articles WHERE id = :id")
    fun getArticleById(id: Int): Flow<Article?>

    @Insert
    suspend fun insertArticle(article: Article)

    @Insert
    suspend fun insertArticles(articles: List<Article>)

    @Update
    suspend fun updateArticle(article: Article)

    @Query("DELETE FROM articles")
    suspend fun deleteAllArticles()
}
