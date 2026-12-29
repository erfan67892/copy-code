package com.copycode.otp.data.local

import android.content.Context
import androidx.room.Database
import androidx.room.Room
import androidx.room.RoomDatabase

@Database(
    entities = [OtpHistoryEntity::class],
    version = 1,
    exportSchema = true
)
abstract class CopyCodeDatabase : RoomDatabase() {
    abstract fun otpHistoryDao(): OtpHistoryDao

    companion object {
        @Volatile
        private var instance: CopyCodeDatabase? = null

        fun getInstance(context: Context): CopyCodeDatabase {
            return instance ?: synchronized(this) {
                instance ?: Room.databaseBuilder(
                    context.applicationContext,
                    CopyCodeDatabase::class.java,
                    "copy_code_offline.db"
                ).fallbackToDestructiveMigration()
                    .build()
                    .also { instance = it }
            }
        }
    }
}
