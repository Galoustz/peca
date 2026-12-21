package com.example.peca.data

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.Query
import kotlinx.coroutines.flow.Flow

@Dao
interface UserCycleDao {

    @Query("SELECT * FROM user_cycle ORDER BY startDate DESC LIMIT 1")
    fun getLatestCycle(): Flow<UserCycle?>

    @Insert
    suspend fun insert(cycle: UserCycle)

    @Query("DELETE FROM user_cycle")
    suspend fun deleteAll()
}