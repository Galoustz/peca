package com.example.peca.data

import android.content.Context
import androidx.room.Database
import androidx.room.Room
import androidx.room.RoomDatabase

@Database(
    entities = [UserCycle::class, WellnessTip::class, SymptomLog::class],
    version = 2,
    exportSchema = false
)
abstract class PecaDatabase : RoomDatabase() {

    abstract fun userCycleDao(): UserCycleDao
    abstract fun wellnessTipDao(): WellnessTipDao
    abstract fun symptomLogDao(): SymptomLogDao

    companion object {
        @Volatile
        private var INSTANCE: PecaDatabase? = null

        fun getInstance(context: Context): PecaDatabase {
            return INSTANCE ?: synchronized(this) {
                Room.databaseBuilder(
                    context.applicationContext,
                    PecaDatabase::class.java,
                    "peca_database"
                )
                    .fallbackToDestructiveMigration()
                    .build()
                    .also { INSTANCE = it }
            }
        }
    }
}