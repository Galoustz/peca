package com.example.peca.data

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "symptom_log")
data class SymptomLog(
    @PrimaryKey(autoGenerate = true) val id: Int = 0,
    val date: String,       // "2026-12-14"
    val symptoms: String,   // "Cramps,Headache"
    val mood: String,       // "Happy"
    val notes: String
)