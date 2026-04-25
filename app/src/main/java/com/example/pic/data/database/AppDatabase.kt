package com.example.pic.data.database

import android.content.Context
import androidx.room.Database
import androidx.room.Room
import androidx.room.RoomDatabase
import com.example.pic.data.dao.ArticleDao
import com.example.pic.data.dao.LanguageDao
import com.example.pic.data.dao.UserDao
import com.example.pic.data.entity.Article
import com.example.pic.data.entity.Language
import com.example.pic.data.entity.User

@Database(
    entities = [Language::class, Article::class, User::class],
    version = 2,
    exportSchema = true
)
abstract class AppDatabase : RoomDatabase() {
    abstract fun languageDao(): LanguageDao
    abstract fun articleDao(): ArticleDao
    abstract fun userDao(): UserDao

    companion object {
        @Volatile
        private var INSTANCE: AppDatabase? = null

        fun getDatabase(context: Context): AppDatabase {
            return INSTANCE ?: synchronized(this) {
                val instance = Room.databaseBuilder(
                    context.applicationContext,
                    AppDatabase::class.java,
                    "programming_school_db"
                ).fallbackToDestructiveMigration().build()
                INSTANCE = instance
                instance
            }
        }
    }
}
