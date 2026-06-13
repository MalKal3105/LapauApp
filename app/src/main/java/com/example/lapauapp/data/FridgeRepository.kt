package com.example.lapauapp.data

import kotlinx.coroutines.flow.Flow

class FridgeRepository(private val dao: FridgeDao) {

    val allItems: Flow<List<FridgeItem>> = dao.getAll()

    suspend fun insert(item: FridgeItem)  = dao.insert(item)
    suspend fun delete(item: FridgeItem)  = dao.delete(item)
    suspend fun deleteAll()                = dao.deleteAll()
}