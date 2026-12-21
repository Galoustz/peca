package com.example.peca.data

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "user_cycle")
data class UserCycle(
    @PrimaryKey(autoGenerate = true) val id: Int = 0,
    val startDate: Long,      // epoch millis (tarehe ya kuanza period)
    val cycleLength: Int = 28 // siku za mzunguko
)