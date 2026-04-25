package com.example.pic.data.entity

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "users")
data class User(
    @PrimaryKey(autoGenerate = true)
    val id: Int = 0,
    val username: String,
    val password: String,
    val nickname: String? = null,
    val email: String? = null,
    val phone: String? = null,
    val avatarResId: Int? = null,
    val createdAt: Long = System.currentTimeMillis()
)
