package com.example.peca.data

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.Query
import kotlinx.coroutines.flow.Flow

@Dao
interface WellnessTipDao {

    @Query("SELECT * FROM wellness_tip ORDER BY cachedAt DESC LIMIT 1")
    fun getLatestTip(): Flow<WellnessTip?>

    @Insert
    suspend fun insert(tip: WellnessTip)

    @Query("DELETE FROM wellness_tip")
    suspend fun deleteAll()
}