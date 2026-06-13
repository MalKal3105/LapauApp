package com.example.lapauapp.data

import androidx.room.*
import kotlinx.coroutines.flow.Flow

// ── DAO — defines all database operations ─────────────────────
@Dao
interface DonationDao {

    // ── Insert a donation ─────────────────────────────────────
    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insert(donation: DonationEntity)

    // ── Get all donations as Flow (auto updates UI) ───────────
    @Query("SELECT * FROM donations ORDER BY timestamp DESC")
    fun getAll(): Flow<List<DonationEntity>>

    // ── Delete a donation ─────────────────────────────────────
    @Delete
    suspend fun delete(donation: DonationEntity)

    // ── Delete all donations ──────────────────────────────────
    @Query("DELETE FROM donations")
    suspend fun deleteAll()

    // ── Get total donation count ──────────────────────────────
    @Query("SELECT COUNT(*) FROM donations")
    fun getTotalCount(): Flow<Int>
}