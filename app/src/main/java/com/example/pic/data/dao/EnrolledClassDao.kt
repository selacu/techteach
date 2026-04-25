package com.example.pic.data.dao

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.Query
import com.example.pic.data.entity.EnrolledClass
import kotlinx.coroutines.flow.Flow

@Dao
interface EnrolledClassDao {
    @Query("SELECT * FROM enrolled_classes WHERE userId = :userId ORDER BY enrolledAt DESC")
    fun getEnrolledClassesByUserId(userId: Int): Flow<List<EnrolledClass>>

    @Query("SELECT COUNT(*) FROM enrolled_classes WHERE userId = :userId")
    fun getEnrolledClassCountByUserId(userId: Int): Flow<Int>

    @Query("SELECT * FROM enrolled_classes WHERE userId = :userId AND className = :className")
    suspend fun isClassEnrolled(userId: Int, className: String): EnrolledClass?

    @Insert
    suspend fun insertEnrolledClass(enrolledClass: EnrolledClass)

    @Query("DELETE FROM enrolled_classes WHERE id = :id")
    suspend fun deleteEnrolledClass(id: Int)

    @Query("DELETE FROM enrolled_classes WHERE userId = :userId")
    suspend fun deleteAllEnrolledClassesByUserId(userId: Int)
}
