package com.example.pic.data.dao

import androidx.room.Dao
import androidx.room.Delete
import androidx.room.Insert
import androidx.room.Query
import com.example.pic.data.entity.Favorite
import kotlinx.coroutines.flow.Flow

@Dao
interface FavoriteDao {
    @Query("SELECT * FROM favorites WHERE userId = :userId ORDER BY createdAt DESC")
    fun getFavoritesByUserId(userId: Int): Flow<List<Favorite>>

    @Query("SELECT articleId FROM favorites WHERE userId = :userId")
    fun getFavoriteArticleIdsByUserId(userId: Int): Flow<List<Int>>

    @Query("SELECT COUNT(*) FROM favorites WHERE userId = :userId")
    fun getFavoriteCountByUserId(userId: Int): Flow<Int>

    @Query("SELECT * FROM favorites WHERE userId = :userId AND articleId = :articleId LIMIT 1")
    suspend fun getFavoriteByUserIdAndArticleId(userId: Int, articleId: Int): Favorite?

    @Insert
    suspend fun insertFavorite(favorite: Favorite)

    @Delete
    suspend fun deleteFavorite(favorite: Favorite)

    @Query("DELETE FROM favorites WHERE userId = :userId AND articleId = :articleId")
    suspend fun deleteFavoriteByUserIdAndArticleId(userId: Int, articleId: Int)

    @Query("SELECT EXISTS(SELECT 1 FROM favorites WHERE userId = :userId AND articleId = :articleId)")
    suspend fun isFavorite(userId: Int, articleId: Int): Boolean
}
