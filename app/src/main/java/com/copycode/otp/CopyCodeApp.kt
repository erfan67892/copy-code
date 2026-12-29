package com.copycode.otp

import android.app.Application
import com.copycode.otp.data.local.CopyCodeDatabase
import com.copycode.otp.data.repository.OtpRepository
import com.copycode.otp.data.settings.SettingsRepository
import com.copycode.otp.domain.otp.RecentOtpDeduplicator
import com.copycode.otp.system.OtpNotificationHelper

class CopyCodeApp : Application() {

    lateinit var settingsRepository: SettingsRepository
        private set

    lateinit var otpRepository: OtpRepository
        private set

    val deduplicator: RecentOtpDeduplicator = RecentOtpDeduplicator(
        maxEntries = 10,
        windowMillis = 6_000L
    )

    override fun onCreate() {
        super.onCreate()
        settingsRepository = SettingsRepository(this)
        val db = CopyCodeDatabase.getInstance(this)
        otpRepository = OtpRepository(db.otpHistoryDao())
        OtpNotificationHelper.ensureChannels(this)
    }
}
