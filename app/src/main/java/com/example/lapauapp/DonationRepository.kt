package com.example.lapauapp.data

import kotlinx.coroutines.flow.Flow

// ── Repository — connects ViewModel to DAO ────────────────────
class DonationRepository(private val dao: DonationDao) {

    // ── Get all donations as Flow ─────────────────────────────
    val allDonations: Flow<List<DonationEntity>> = dao.getAll()

    // ── Get total count ───────────────────────────────────────
    val totalCount: Flow<Int> = dao.getTotalCount()

    // ── Insert ────────────────────────────────────────────────
    suspend fun insert(donation: DonationEntity) {
        dao.insert(donation)
    }

    // ── Delete ────────────────────────────────────────────────
    suspend fun delete(donation: DonationEntity) {
        dao.delete(donation)
    }

    // ── Delete all ────────────────────────────────────────────
    suspend fun deleteAll() {
        dao.deleteAll()
    }
}