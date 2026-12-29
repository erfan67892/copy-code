package com.copycode.otp.data.repository

import com.copycode.otp.data.local.OtpHistoryDao
import com.copycode.otp.data.local.OtpHistoryEntity
import com.copycode.otp.domain.otp.OtpMatch
import kotlinx.coroutines.flow.Flow

class OtpRepository(
    private val dao: OtpHistoryDao
) {
    fun observeHistory(): Flow<List<OtpHistoryEntity>> = dao.observeRecent()

    suspend fun saveMatch(match: OtpMatch, source: String) {
        dao.insert(
            OtpHistoryEntity(
                code = match.code,
                originalCode = match.originalCode,
                serviceName = match.serviceName,
                categoryName = match.category.labelFa,
                iconKey = match.iconKey,
                accentHex = match.accentHex,
                sender = match.sender,
                confidence = match.confidence,
                source = source,
                timestampMillis = match.timestampMillis
            )
        )
        dao.trimToMax(MAX_HISTORY_SIZE)
    }

    suspend fun deleteById(id: Long) {
        dao.deleteById(id)
    }

    suspend fun deleteAll() {
        dao.deleteAll()
    }

    companion object {
        const val MAX_HISTORY_SIZE = 20
    }
}
