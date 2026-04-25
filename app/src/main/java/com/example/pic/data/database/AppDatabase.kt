package com.example.pic.data.database

import android.content.Context
import androidx.room.Database
import androidx.room.Room
import androidx.room.RoomDatabase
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

@Database(
    entities = [Language::class, Article::class, User::class, EnrolledClass::class, QuizResult::class, Favorite::class],
    version = 5,
    exportSchema = true
)
abstract class AppDatabase : RoomDatabase() {
    abstract fun languageDao(): LanguageDao
    abstract fun articleDao(): ArticleDao
    abstract fun userDao(): UserDao
    abstract fun enrolledClassDao(): EnrolledClassDao
    abstract fun quizResultDao(): QuizResultDao
    abstract fun favoriteDao(): FavoriteDao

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
