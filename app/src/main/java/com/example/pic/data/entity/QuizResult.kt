package com.example.pic.data.entity

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "quiz_results")
data class QuizResult(
    @PrimaryKey(autoGenerate = true)
    val id: Int = 0,
    val userId: Int,
    val languageName: String,
    val score: Int,
    val totalQuestions: Int,
    val correctAnswers: Int,
    val testDate: Long = System.currentTimeMillis()
)
