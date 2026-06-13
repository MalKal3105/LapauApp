package com.example.lapauapp.data

import com.google.firebase.firestore.FirebaseFirestore
import com.google.firebase.firestore.Query
import kotlinx.coroutines.channels.awaitClose
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.callbackFlow
import kotlinx.coroutines.tasks.await

// ── Firebase Firestore Repository ─────────────────────────────
class FirebaseRepository {

    private val firestore  = FirebaseFirestore.getInstance()
    private val collection = firestore.collection("community_donations")

    // ── Push donation to cloud ────────────────────────────────
    suspend fun addDonation(donation: CommunityDonation): Boolean {
        return try {
            val docRef = collection.document()
            val toSave = donation.copy(id = docRef.id)
            docRef.set(toSave).await()
            true
        } catch (e: Exception) {
            e.printStackTrace()
            false
        }
    }

    // ── Fetch all donations as Flow (real-time updates) ───────
    fun getAllDonations(): Flow<List<CommunityDonation>> = callbackFlow {
        val listener = collection
            .orderBy("timestamp", Query.Direction.DESCENDING)
            .addSnapshotListener { snapshot, error ->
                if (error != null) {
                    close(error)
                    return@addSnapshotListener
                }
                if (snapshot != null) {
                    val donations = snapshot.documents.mapNotNull {
                        it.toObject(CommunityDonation::class.java)
                    }
                    trySend(donations)
                }
            }
        awaitClose { listener.remove() }
    }

    // ── Delete from cloud ─────────────────────────────────────
    suspend fun deleteDonation(id: String): Boolean {
        return try {
            collection.document(id).delete().await()
            true
        } catch (e: Exception) {
            e.printStackTrace()
            false
        }
    }
}