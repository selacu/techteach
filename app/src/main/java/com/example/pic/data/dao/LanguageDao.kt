package com.example.pic.data.dao

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.Query
import androidx.room.Update
import com.example.pic.data.entity.Language
import kotlinx.coroutines.flow.Flow

@Dao
interface LanguageDao {
    @Query("SELECT * FROM languages ORDER BY id ASC")
    fun getAllLanguages(): Flow<List<Language>>

    @Query("SELECT * FROM languages WHERE id = :id")
    fun getLanguageById(id: Int): Flow<Language?>

    @Insert
    suspend fun insertLanguage(language: Language)

    @Insert
    suspend fun insertLanguages(languages: List<Language>)

    @Update
    suspend fun updateLanguage(language: Language)

    @Query("DELETE FROM languages")
    suspend fun deleteAllLanguages()
}
