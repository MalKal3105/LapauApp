package com.example.lapauapp.data

import androidx.room.*
import kotlinx.coroutines.flow.Flow

@Dao
interface FridgeDao {

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insert(item: FridgeItem)

    @Query("SELECT * FROM fridge_items ORDER BY addedAt DESC")
    fun getAll(): Flow<List<FridgeItem>>

    @Delete
    suspend fun delete(item: FridgeItem)

    @Query("DELETE FROM fridge_items")
    suspend fun deleteAll()
}