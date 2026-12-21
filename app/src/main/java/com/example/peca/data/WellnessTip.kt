package com.example.peca.data

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "wellness_tip")
data class WellnessTip(
    @PrimaryKey(autoGenerate = true) val id: Int = 0,
    val tipText: String,
    val cachedAt: Long
)