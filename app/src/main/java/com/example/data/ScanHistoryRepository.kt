package com.example.data

import com.example.model.ScanResult
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map

class ScanHistoryRepository(private val dao: ScanHistoryDao) {
    val history: Flow<List<ScanResult>> = dao.observeAll().map { entities ->
        entities.map { it.toDomain() }
    }

    suspend fun saveResult(result: ScanResult): ScanResult {
        val insertedId = dao.insert(ScanHistoryEntity.fromDomain(result))
        return result.copy(id = insertedId)
    }

    suspend fun deleteById(id: Long) {
        dao.deleteById(id)
    }

    suspend fun clearAll() {
        dao.clearAll()
    }
}
