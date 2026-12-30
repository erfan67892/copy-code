package com.copycode.otp.data.settings

import android.content.Context
import androidx.datastore.core.DataStore
import androidx.datastore.preferences.core.Preferences
import androidx.datastore.preferences.core.booleanPreferencesKey
import androidx.datastore.preferences.core.edit
import androidx.datastore.preferences.core.emptyPreferences
import androidx.datastore.preferences.core.intPreferencesKey
import androidx.datastore.preferences.core.longPreferencesKey
import androidx.datastore.preferences.core.stringPreferencesKey
import androidx.datastore.preferences.core.stringSetPreferencesKey
import androidx.datastore.preferences.preferencesDataStore
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.catch
import kotlinx.coroutines.flow.map
import java.io.IOException

private val Context.copyCodeDataStore: DataStore<Preferences> by preferencesDataStore(
    name = "copy_code_settings"
)

class SettingsRepository(private val context: Context) {

    private object Keys {
        val THEME_MODE = stringPreferencesKey("theme_mode")
        val AUTO_LISTEN_SMS = booleanPreferencesKey("auto_listen_sms")
        val BACKGROUND_MONITOR_ENABLED = booleanPreferencesKey("background_monitor_enabled")
        val AUTO_COPY_OVERLAY_ENABLED = booleanPreferencesKey("auto_copy_overlay_enabled")
        val AUTO_COPY_NOTIFICATION = booleanPreferencesKey("auto_copy_from_notification_listener")
        val KEEP_ORIGINAL_DIGITS = booleanPreferencesKey("keep_original_digits")
        val AUTO_CLEAR_SECONDS = intPreferencesKey("auto_clear_seconds")
        val SHOW_TOAST = booleanPreferencesKey("show_toast_on_copy")
        val SILENT_NOTIFICATION = booleanPreferencesKey("silent_notification")
        val HISTORY_ENABLED = booleanPreferencesKey("history_enabled")
        val IGNORED_SENDERS = stringSetPreferencesKey("ignored_senders")
        val IGNORED_KEYWORDS = stringSetPreferencesKey("ignored_keywords")

        // Offline diagnostics
        val DIAG_LAST_SMS_MS = longPreferencesKey("diag_last_sms_ms")
        val DIAG_LAST_NOTIF_MS = longPreferencesKey("diag_last_notif_ms")
        val DIAG_LAST_SMS_ID = longPreferencesKey("diag_last_sms_id")
        val DIAG_LAST_SOURCE = stringPreferencesKey("diag_last_source")
        val DIAG_LAST_STATUS = stringPreferencesKey("diag_last_status")
        val DIAG_LAST_REASON = stringPreferencesKey("diag_last_reason")
        val DIAG_LAST_ERROR = stringPreferencesKey("diag_last_error")
    }

    fun getSettingsFlow(): Flow<AppSettings> = context.copyCodeDataStore.data
        .catch { exception ->
            if (exception is IOException) {
                emit(emptyPreferences())
            } else {
                throw exception
            }
        }
        .map { prefs ->
            AppSettings(
                themeMode = ThemeMode.fromName(prefs[Keys.THEME_MODE]),
                autoListenSms = prefs[Keys.AUTO_LISTEN_SMS] ?: true,
                backgroundMonitorEnabled = prefs[Keys.BACKGROUND_MONITOR_ENABLED] ?: true,
                autoCopyOverlayEnabled = prefs[Keys.AUTO_COPY_OVERLAY_ENABLED] ?: true,
                autoCopyFromNotificationListener = prefs[Keys.AUTO_COPY_NOTIFICATION] ?: false,
                keepOriginalDigits = prefs[Keys.KEEP_ORIGINAL_DIGITS] ?: false,
                autoClearSeconds = prefs[Keys.AUTO_CLEAR_SECONDS] ?: 60,
                showToastOnCopy = prefs[Keys.SHOW_TOAST] ?: true,
                silentNotification = prefs[Keys.SILENT_NOTIFICATION] ?: false,
                historyEnabled = prefs[Keys.HISTORY_ENABLED] ?: true,
                ignoredSenders = prefs[Keys.IGNORED_SENDERS] ?: emptySet(),
                ignoredKeywords = prefs[Keys.IGNORED_KEYWORDS] ?: emptySet(),
                diagnostics = DiagnosticsState(
                    lastSmsBroadcastMillis = prefs[Keys.DIAG_LAST_SMS_MS] ?: 0L,
                    lastNotificationMillis = prefs[Keys.DIAG_LAST_NOTIF_MS] ?: 0L,
                    lastSmsId = prefs[Keys.DIAG_LAST_SMS_ID] ?: 0L,
                    lastSource = prefs[Keys.DIAG_LAST_SOURCE] ?: "—",
                    lastParserStatus = prefs[Keys.DIAG_LAST_STATUS] ?: "—",
                    lastParserReason = prefs[Keys.DIAG_LAST_REASON] ?: "",
                    lastError = prefs[Keys.DIAG_LAST_ERROR] ?: ""
                )
            )
        }

    suspend fun setThemeMode(mode: ThemeMode) {
        context.copyCodeDataStore.edit { it[Keys.THEME_MODE] = mode.name }
    }

    suspend fun setAutoListenSms(enabled: Boolean) {
        context.copyCodeDataStore.edit { it[Keys.AUTO_LISTEN_SMS] = enabled }
    }

    suspend fun setBackgroundMonitorEnabled(enabled: Boolean) {
        context.copyCodeDataStore.edit { it[Keys.BACKGROUND_MONITOR_ENABLED] = enabled }
    }

    suspend fun setAutoCopyOverlayEnabled(enabled: Boolean) {
        context.copyCodeDataStore.edit { it[Keys.AUTO_COPY_OVERLAY_ENABLED] = enabled }
    }

    suspend fun setAutoCopyFromNotificationListener(enabled: Boolean) {
        context.copyCodeDataStore.edit { it[Keys.AUTO_COPY_NOTIFICATION] = enabled }
    }

    suspend fun setKeepOriginalDigits(keep: Boolean) {
        context.copyCodeDataStore.edit { it[Keys.KEEP_ORIGINAL_DIGITS] = keep }
    }

    suspend fun setAutoClearSeconds(seconds: Int) {
        context.copyCodeDataStore.edit { it[Keys.AUTO_CLEAR_SECONDS] = seconds }
    }

    suspend fun setShowToastOnCopy(show: Boolean) {
        context.copyCodeDataStore.edit { it[Keys.SHOW_TOAST] = show }
    }

    suspend fun setSilentNotification(silent: Boolean) {
        context.copyCodeDataStore.edit { it[Keys.SILENT_NOTIFICATION] = silent }
    }

    suspend fun setHistoryEnabled(enabled: Boolean) {
        context.copyCodeDataStore.edit { it[Keys.HISTORY_ENABLED] = enabled }
    }

    suspend fun addIgnoredSender(value: String) {
        val clean = value.trim()
        if (clean.isEmpty()) return
        context.copyCodeDataStore.edit { prefs ->
            val current = prefs[Keys.IGNORED_SENDERS]?.toMutableSet() ?: mutableSetOf()
            current.add(clean)
            prefs[Keys.IGNORED_SENDERS] = current
        }
    }

    suspend fun removeIgnoredSender(value: String) {
        context.copyCodeDataStore.edit { prefs ->
            val current = prefs[Keys.IGNORED_SENDERS]?.toMutableSet() ?: mutableSetOf()
            current.remove(value)
            prefs[Keys.IGNORED_SENDERS] = current
        }
    }

    suspend fun addIgnoredKeyword(value: String) {
        val clean = value.trim()
        if (clean.isEmpty()) return
        context.copyCodeDataStore.edit { prefs ->
            val current = prefs[Keys.IGNORED_KEYWORDS]?.toMutableSet() ?: mutableSetOf()
            current.add(clean)
            prefs[Keys.IGNORED_KEYWORDS] = current
        }
    }

    suspend fun removeIgnoredKeyword(value: String) {
        context.copyCodeDataStore.edit { prefs ->
            val current = prefs[Keys.IGNORED_KEYWORDS]?.toMutableSet() ?: mutableSetOf()
            current.remove(value)
            prefs[Keys.IGNORED_KEYWORDS] = current
        }
    }

    suspend fun updateLastSmsId(smsId: Long) {
        context.copyCodeDataStore.edit { prefs ->
            prefs[Keys.DIAG_LAST_SMS_ID] = smsId
        }
    }

    suspend fun recordDiagnostics(
        source: String,
        parserStatus: String,
        parserReason: String = "",
        errorMessage: String = "",
        smsBroadcastMillis: Long? = null,
        notificationMillis: Long? = null,
        lastSmsId: Long? = null
    ) {
        context.copyCodeDataStore.edit { prefs ->
            if (smsBroadcastMillis != null) {
                prefs[Keys.DIAG_LAST_SMS_MS] = smsBroadcastMillis
            }
            if (notificationMillis != null) {
                prefs[Keys.DIAG_LAST_NOTIF_MS] = notificationMillis
            }
            if (lastSmsId != null) {
                prefs[Keys.DIAG_LAST_SMS_ID] = lastSmsId
            }
            prefs[Keys.DIAG_LAST_SOURCE] = source
            prefs[Keys.DIAG_LAST_STATUS] = parserStatus
            prefs[Keys.DIAG_LAST_REASON] = parserReason
            prefs[Keys.DIAG_LAST_ERROR] = errorMessage
        }
    }
}
