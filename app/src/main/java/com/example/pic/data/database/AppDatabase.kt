package com.example.pic.data.database

import android.content.Context
import androidx.room.Database
import androidx.room.Room
import androidx.room.RoomDatabase
import com.example.pic.data.dao.ArticleDao
import com.example.pic.data.dao.LanguageDao
import com.example.pic.data.entity.Article
import com.example.pic.data.entity.Language

@Database(
    entities = [Language::class, Article::class],
    version = 1,
    exportSchema = true
)
abstract class AppDatabase : RoomDatabase() {
    abstract fun languageDao(): LanguageDao
    abstract fun articleDao(): ArticleDao

    companion object {
        @Volatile
        private var INSTANCE: AppDatabase? = null

        fun getDatabase(context: Context): AppDatabase {
            return INSTANCE ?: synchronized(this) {
                val instance = Room.databaseBuilder(
                    context.applicationContext,
                    AppDatabase::class.java,
                    "programming_school_db"
                ).build()
                INSTANCE = instance
                instance
            }
        }
    }
}
