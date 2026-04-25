package com.example.pic.data.entity

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "articles")
data class Article(
    @PrimaryKey(autoGenerate = true)
    val id: Int = 0,
    val title: String,
    val languageId: Int,
    val fileName: String,
    val summary: String,
    val createdAt: Long,
    val isRecommended: Boolean = false
)
