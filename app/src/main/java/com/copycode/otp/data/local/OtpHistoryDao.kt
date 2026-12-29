package com.copycode.otp.data.local

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import kotlinx.coroutines.flow.Flow

@Dao
interface OtpHistoryDao {

    @Query("SELECT * FROM otp_history ORDER BY timestampMillis DESC LIMIT 20")
    fun observeRecent(): Flow<List<OtpHistoryEntity>>

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insert(entity: OtpHistoryEntity): Long

    @Query(
        """
        DELETE FROM otp_history
        WHERE id NOT IN (
            SELECT id FROM otp_history ORDER BY timestampMillis DESC LIMIT :maxRows
        )
        """
    )
    suspend fun trimToMax(maxRows: Int = 20)

    @Query("DELETE FROM otp_history WHERE id = :id")
    suspend fun deleteById(id: Long)

    @Query("DELETE FROM otp_history")
    suspend fun deleteAll()
}
