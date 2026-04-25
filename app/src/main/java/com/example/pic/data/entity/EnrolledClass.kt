package com.example.pic.data.entity

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "enrolled_classes")
data class EnrolledClass(
    @PrimaryKey(autoGenerate = true)
    val id: Int = 0,
    val userId: Int,
    val className: String,
    val languageName: String,
    val price: Double,
    val enrolledAt: Long = System.currentTimeMillis()
)
