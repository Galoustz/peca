package com.example.peca.data

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import kotlinx.coroutines.flow.Flow

@Dao
interface SymptomLogDao {

    @Query("SELECT * FROM symptom_log ORDER BY date DESC")
    fun getAll(): Flow<List<SymptomLog>>

    @Query("SELECT * FROM symptom_log WHERE date = :date LIMIT 1")
    suspend fun getByDate(date: String): SymptomLog?

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insert(log: SymptomLog)

    @Query("DELETE FROM symptom_log")
    suspend fun deleteAll()
}