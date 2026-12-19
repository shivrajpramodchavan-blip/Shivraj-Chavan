package com.example.data

import androidx.room.Entity
import androidx.room.PrimaryKey
import com.example.model.RedFlag
import com.example.model.RiskLevel
import com.example.model.ScanResult
import com.example.model.ScanType

@Entity(tableName = "scan_history")
data class ScanHistoryEntity(
    @PrimaryKey(autoGenerate = true) val id: Long = 0L,
    val scanType: String,
    val inputPreview: String,
    val callerNumber: String,
    val riskScore: Int,
    val riskLevel: String,
    val triggeredFlagsCsv: String,
    val isTrustedOfficial: Boolean,
    val timestamp: Long
) {
    fun toDomain(): ScanResult {
        val parsedType = runCatching { ScanType.valueOf(scanType) }.getOrDefault(ScanType.MESSAGE)
        val parsedLevel = runCatching { RiskLevel.valueOf(riskLevel) }.getOrDefault(RiskLevel.fromScore(riskScore))
        val parsedFlags = if (triggeredFlagsCsv.isBlank()) {
            emptyList()
        } else {
            triggeredFlagsCsv.split(",").mapNotNull { name ->
                runCatching { RedFlag.valueOf(name.trim()) }.getOrNull()
            }
        }
        return ScanResult(
            id = id,
            scanType = parsedType,
            inputPreview = inputPreview,
            callerNumber = callerNumber,
            riskScore = riskScore,
            riskLevel = parsedLevel,
            triggeredFlags = parsedFlags,
            isTrustedOfficial = isTrustedOfficial,
            timestamp = timestamp
        )
    }

    companion object {
        fun fromDomain(result: ScanResult): ScanHistoryEntity = ScanHistoryEntity(
            id = result.id,
            scanType = result.scanType.name,
            inputPreview = result.inputPreview,
            callerNumber = result.callerNumber,
            riskScore = result.riskScore,
            riskLevel = result.riskLevel.name,
            triggeredFlagsCsv = result.triggeredFlags.joinToString(",") { it.name },
            isTrustedOfficial = result.isTrustedOfficial,
            timestamp = result.timestamp
        )
    }
}
