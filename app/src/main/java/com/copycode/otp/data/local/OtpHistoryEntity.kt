package com.copycode.otp.data.local

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "otp_history")
data class OtpHistoryEntity(
    @PrimaryKey(autoGenerate = true)
    val id: Long = 0,
    val code: String,
    val originalCode: String,
    val serviceName: String,
    val categoryName: String,
    val iconKey: String,
    val accentHex: Long,
    val sender: String,
    val confidence: Int,
    val source: String,
    val timestampMillis: Long
)
