package com.example.pic.data.dao

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.Query
import com.example.pic.data.entity.QuizResult
import kotlinx.coroutines.flow.Flow

@Dao
interface QuizResultDao {
    @Query("SELECT * FROM quiz_results WHERE userId = :userId ORDER BY testDate DESC")
    fun getQuizResultsByUserId(userId: Int): Flow<List<QuizResult>>

    @Query("SELECT * FROM quiz_results WHERE userId = :userId AND languageName = :languageName ORDER BY testDate DESC")
    fun getQuizResultsByUserIdAndLanguage(userId: Int, languageName: String): Flow<List<QuizResult>>

    @Insert
    suspend fun insertQuizResult(quizResult: QuizResult)

    @Query("DELETE FROM quiz_results WHERE id = :id")
    suspend fun deleteQuizResult(id: Int)

    @Query("DELETE FROM quiz_results WHERE userId = :userId")
    suspend fun deleteAllQuizResultsByUserId(userId: Int)

    @Query("SELECT COUNT(*) FROM quiz_results WHERE userId = :userId")
    fun getQuizResultCountByUserId(userId: Int): Flow<Int>
}
