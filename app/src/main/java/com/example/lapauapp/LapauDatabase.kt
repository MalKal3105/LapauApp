package com.example.lapauapp.data

import android.content.Context
import androidx.room.Database
import androidx.room.Room
import androidx.room.RoomDatabase

// ── Room Database — singleton instance ────────────────────────
@Database(
    entities = [DonationEntity::class],
    version  = 1,
    exportSchema = false
)
abstract class LapauDatabase : RoomDatabase() {

    abstract fun donationDao(): DonationDao

    companion object {
        @Volatile
        private var INSTANCE: LapauDatabase? = null

        fun getInstance(context: Context): LapauDatabase {
            return INSTANCE ?: synchronized(this) {
                val instance = Room.databaseBuilder(
                    context.applicationContext,
                    LapauDatabase::class.java,
                    "lapau_database"
                ).build()
                INSTANCE = instance
                instance
            }
        }
    }
}