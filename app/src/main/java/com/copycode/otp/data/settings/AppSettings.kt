package com.copycode.otp.data.settings

enum class ThemeMode(val labelFa: String) {
    DARK("شب"),
    LIGHT("روز"),
    SYSTEM("سیستم");

    companion object {
        fun fromName(value: String?): ThemeMode {
            return entries.firstOrNull { it.name == value } ?: DARK
        }
    }
}

data class DiagnosticsState(
    val lastSmsBroadcastMillis: Long = 0L,
    val lastNotificationMillis: Long = 0L,
    val lastSmsId: Long = 0L,
    val lastSource: String = "—",
    val lastParserStatus: String = "—",
    val lastParserReason: String = "",
    val lastError: String = ""
)

data class AppSettings(
    val themeMode: ThemeMode = ThemeMode.DARK,
    val autoListenSms: Boolean = true,
    val backgroundMonitorEnabled: Boolean = true,
    val autoCopyOverlayEnabled: Boolean = true,
    val autoCopyFromNotificationListener: Boolean = false,
    val keepOriginalDigits: Boolean = false,
    val autoClearSeconds: Int = 60,
    val showToastOnCopy: Boolean = true,
    val silentNotification: Boolean = false,
    val historyEnabled: Boolean = true,
    val ignoredSenders: Set<String> = emptySet(),
    val ignoredKeywords: Set<String> = emptySet(),
    val diagnostics: DiagnosticsState = DiagnosticsState()
)
