package com.copycode.otp.ui

import android.app.Application
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.viewModelScope
import com.copycode.otp.CopyCodeApp
import com.copycode.otp.data.local.OtpHistoryEntity
import com.copycode.otp.data.settings.AppSettings
import com.copycode.otp.data.settings.ThemeMode
import com.copycode.otp.domain.otp.OtpExtractionResult
import com.copycode.otp.domain.otp.OtpExtractor
import com.copycode.otp.domain.otp.OtpMatch
import com.copycode.otp.system.ClipboardHelper
import com.copycode.otp.system.OtpMonitorService
import com.copycode.otp.system.OtpNotificationHelper
import com.copycode.otp.system.PermissionStatus
import com.copycode.otp.system.PermissionUtils
import com.copycode.otp.system.SmsInboxScanner
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.Job
import kotlinx.coroutines.delay
import kotlinx.coroutines.flow.MutableSharedFlow
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.SharedFlow
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asSharedFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.first
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.launch
import kotlinx.coroutines.withContext

sealed class HeroState {
    data object Standby : HeroState()
    data class Success(
        val match: OtpMatch,
        val displayCode: String,
        val isFreshResult: Boolean,
        val autoClearTotalSeconds: Int,
        val autoClearRemainingSeconds: Int
    ) : HeroState()

    data class Ignored(val reason: String) : HeroState()
    data class NotFound(val reason: String) : HeroState()
}

class MainViewModel(application: Application) : AndroidViewModel(application) {

    private val app = application as CopyCodeApp
    private val settingsRepo = app.settingsRepository
    private val otpRepo = app.otpRepository

    val settings: StateFlow<AppSettings> = settingsRepo.getSettingsFlow()
        .stateIn(
            scope = viewModelScope,
            started = SharingStarted.Eagerly,
            initialValue = AppSettings()
        )

    val history: StateFlow<List<OtpHistoryEntity>> = otpRepo.observeHistory()
        .stateIn(
            scope = viewModelScope,
            started = SharingStarted.WhileSubscribed(5_000L),
            initialValue = emptyList()
        )

    private val _heroState = MutableStateFlow<HeroState>(HeroState.Standby)
    val heroState: StateFlow<HeroState> = _heroState.asStateFlow()

    private val _scanResults = MutableStateFlow<List<OtpMatch>>(emptyList())
    val scanResults: StateFlow<List<OtpMatch>> = _scanResults.asStateFlow()

    private val _permissionStatus = MutableStateFlow(PermissionUtils.getStatus(application))
    val permissionStatus: StateFlow<PermissionStatus> = _permissionStatus.asStateFlow()

    val isMonitorRunning: StateFlow<Boolean> = OtpMonitorService.isRunning

    private val _snackbarMessages = MutableSharedFlow<String>(extraBufferCapacity = 4)
    val snackbarMessages: SharedFlow<String> = _snackbarMessages.asSharedFlow()

    private var countdownJob: Job? = null

    fun refreshPermissions() {
        _permissionStatus.value = PermissionUtils.getStatus(app)
    }

    fun showMessage(message: String) {
        _snackbarMessages.tryEmit(message)
    }

    fun extractFromClipboard() {
        val text = ClipboardHelper.readClipboardText(app)
        if (text.isNullOrBlank()) {
            _heroState.value = HeroState.NotFound("کلیپ‌بورد خالی است یا متنی برای استخراج ندارد.")
            _snackbarMessages.tryEmit("کلیپ‌بورد خالی است.")
            return
        }
        processText(rawText = text, sender = "کلیپ‌بورد", sourceLabel = "Manual", postNotification = true)
    }

    fun extractManual(sender: String, rawText: String) {
        processText(
            rawText = rawText,
            sender = sender.trim(),
            sourceLabel = "Manual",
            postNotification = true
        )
    }

    fun handleExternalText(rawText: String, sourceLabel: String) {
        if (rawText.isBlank()) return
        processText(
            rawText = rawText,
            sender = "",
            sourceLabel = sourceLabel,
            postNotification = true
        )
    }

    private fun processText(
        rawText: String,
        sender: String,
        sourceLabel: String,
        postNotification: Boolean
    ) {
        viewModelScope.launch {
            // Always read directly from DataStore so defaults never override saved preferences on cold start
            val currentSettings = settingsRepo.getSettingsFlow().first()
            val result = withContext(Dispatchers.Default) {
                OtpExtractor.extract(
                    rawMessage = rawText,
                    sender = sender,
                    ignoredSenders = currentSettings.ignoredSenders,
                    ignoredKeywords = currentSettings.ignoredKeywords
                )
            }

            when (result) {
                is OtpExtractionResult.Success -> {
                    val match = result.match
                    val displayCode = if (currentSettings.keepOriginalDigits) match.originalCode else match.code

                    if (currentSettings.historyEnabled) {
                        withContext(Dispatchers.IO) {
                            otpRepo.saveMatch(match, source = sourceLabel)
                        }
                    }

                    settingsRepo.recordDiagnostics(
                        source = sourceLabel,
                        parserStatus = "Success",
                        parserReason = "${match.serviceName} (${match.confidence}%)"
                    )

                    val copied = ClipboardHelper.copySensitive(app, "OTP", displayCode)
                    startAutoClearCountdown(currentSettings.autoClearSeconds, copied)

                    _heroState.value = HeroState.Success(
                        match = match,
                        displayCode = displayCode,
                        isFreshResult = true,
                        autoClearTotalSeconds = currentSettings.autoClearSeconds,
                        autoClearRemainingSeconds = currentSettings.autoClearSeconds
                    )

                    // Avoid duplicate Toast + Snackbar on manual copy
                    if (copied) {
                        notifyCopyFeedback(currentSettings, "کد ${match.serviceName} کپی شد: $displayCode")
                    }

                    if (postNotification) {
                        OtpNotificationHelper.postOtpNotification(
                            context = app,
                            match = match,
                            codeToDisplay = displayCode,
                            silent = currentSettings.silentNotification
                        )
                    }
                }

                is OtpExtractionResult.Ignored -> {
                    countdownJob?.cancel()
                    _heroState.value = HeroState.Ignored(result.reason)
                    settingsRepo.recordDiagnostics(
                        source = sourceLabel,
                        parserStatus = "Ignored",
                        parserReason = result.reason
                    )
                }

                is OtpExtractionResult.NotFound -> {
                    countdownJob?.cancel()
                    _heroState.value = HeroState.NotFound(result.reason)
                    settingsRepo.recordDiagnostics(
                        source = sourceLabel,
                        parserStatus = "NotFound",
                        parserReason = result.reason
                    )
                }
            }
        }
    }

    fun scanSmsInbox() {
        refreshPermissions()
        viewModelScope.launch {
            val currentSettings = settingsRepo.getSettingsFlow().first()
            val matches = withContext(Dispatchers.IO) {
                SmsInboxScanner.scanRecentOtp(
                    context = app,
                    ignoredSenders = currentSettings.ignoredSenders,
                    ignoredKeywords = currentSettings.ignoredKeywords,
                    scanLimit = 20,
                    maxResults = 5
                )
            }
            _scanResults.value = matches
            if (matches.isEmpty()) {
                _snackbarMessages.tryEmit("در ۲۰ پیامک اخیر کد تاییدی پیدا نشد.")
            } else {
                _snackbarMessages.tryEmit("${matches.size} کد تایید از صندوق پیامک یافت شد.")
            }
        }
    }

    fun copyCodeDirectly(code: String, serviceName: String) {
        viewModelScope.launch {
            val currentSettings = settingsRepo.getSettingsFlow().first()
            val copied = ClipboardHelper.copySensitive(app, "OTP", code)
            if (copied) {
                startAutoClearCountdown(currentSettings.autoClearSeconds, scheduleAlarm = true)
                notifyCopyFeedback(currentSettings, "کد $serviceName کپی شد: $code")
            }
        }
    }

    fun sendNotificationForHero() {
        val currentHero = _heroState.value
        if (currentHero !is HeroState.Success) return
        viewModelScope.launch {
            val currentSettings = settingsRepo.getSettingsFlow().first()
            OtpNotificationHelper.postOtpNotification(
                context = app,
                match = currentHero.match,
                codeToDisplay = currentHero.displayCode,
                silent = currentSettings.silentNotification
            )
            _snackbarMessages.tryEmit("اعلان کد تایید ارسال شد.")
        }
    }

    fun clearClipboardImmediately() {
        countdownJob?.cancel()
        ClipboardHelper.clearClipboardNow(app)
        val current = _heroState.value
        if (current is HeroState.Success) {
            _heroState.value = current.copy(autoClearRemainingSeconds = 0)
        }
        _snackbarMessages.tryEmit("کلیپ‌بورد بلافاصله پاک‌سازی شد.")
    }

    private fun startAutoClearCountdown(seconds: Int, scheduleAlarm: Boolean) {
        countdownJob?.cancel()
        if (seconds <= 0) return
        if (scheduleAlarm) {
            ClipboardHelper.scheduleAutoClear(app, seconds)
        }
        countdownJob = viewModelScope.launch {
            var remaining = seconds
            while (remaining > 0) {
                delay(1_000L)
                remaining--
                val current = _heroState.value
                if (current is HeroState.Success) {
                    _heroState.value = current.copy(autoClearRemainingSeconds = remaining)
                } else {
                    break
                }
            }
        }
    }

    private fun notifyCopyFeedback(currentSettings: AppSettings, message: String) {
        if (currentSettings.showToastOnCopy) {
            ClipboardHelper.showToast(app, message)
        } else {
            _snackbarMessages.tryEmit(message)
        }
    }

    fun deleteHistoryItem(id: Long) {
        viewModelScope.launch(Dispatchers.IO) { otpRepo.deleteById(id) }
    }

    fun deleteAllHistory() {
        viewModelScope.launch(Dispatchers.IO) { otpRepo.deleteAll() }
    }

    fun setThemeMode(mode: ThemeMode) {
        viewModelScope.launch { settingsRepo.setThemeMode(mode) }
    }

    fun toggleDarkLight() {
        viewModelScope.launch {
            val current = settingsRepo.getSettingsFlow().first()
            val next = if (current.themeMode == ThemeMode.LIGHT) ThemeMode.DARK else ThemeMode.LIGHT
            settingsRepo.setThemeMode(next)
        }
    }

    fun syncMonitorService() {
        viewModelScope.launch {
            val current = settingsRepo.getSettingsFlow().first()
            if (current.autoListenSms && current.backgroundMonitorEnabled) {
                OtpMonitorService.start(app)
            } else {
                OtpMonitorService.stop(app)
            }
        }
    }

    fun setAutoListenSms(enabled: Boolean) {
        viewModelScope.launch {
            settingsRepo.setAutoListenSms(enabled)
            val current = settingsRepo.getSettingsFlow().first()
            if (enabled && current.backgroundMonitorEnabled) {
                OtpMonitorService.start(app)
            } else {
                OtpMonitorService.stop(app)
            }
        }
    }

    fun setBackgroundMonitorEnabled(enabled: Boolean) {
        viewModelScope.launch {
            settingsRepo.setBackgroundMonitorEnabled(enabled)
            val current = settingsRepo.getSettingsFlow().first()
            if (enabled && current.autoListenSms) {
                OtpMonitorService.start(app)
            } else {
                OtpMonitorService.stop(app)
            }
        }
    }

    fun setAutoCopyOverlayEnabled(enabled: Boolean) {
        viewModelScope.launch { settingsRepo.setAutoCopyOverlayEnabled(enabled) }
    }

    fun setAutoCopyFromNotificationListener(enabled: Boolean) {
        viewModelScope.launch { settingsRepo.setAutoCopyFromNotificationListener(enabled) }
    }

    fun setKeepOriginalDigits(keep: Boolean) {
        viewModelScope.launch { settingsRepo.setKeepOriginalDigits(keep) }
    }

    fun setAutoClearSeconds(seconds: Int) {
        viewModelScope.launch { settingsRepo.setAutoClearSeconds(seconds) }
    }

    fun setShowToastOnCopy(show: Boolean) {
        viewModelScope.launch { settingsRepo.setShowToastOnCopy(show) }
    }

    fun setSilentNotification(silent: Boolean) {
        viewModelScope.launch { settingsRepo.setSilentNotification(silent) }
    }

    fun setHistoryEnabled(enabled: Boolean) {
        viewModelScope.launch { settingsRepo.setHistoryEnabled(enabled) }
    }

    fun addIgnoredSender(value: String) {
        viewModelScope.launch { settingsRepo.addIgnoredSender(value) }
    }

    fun removeIgnoredSender(value: String) {
        viewModelScope.launch { settingsRepo.removeIgnoredSender(value) }
    }

    fun addIgnoredKeyword(value: String) {
        viewModelScope.launch { settingsRepo.addIgnoredKeyword(value) }
    }

    fun removeIgnoredKeyword(value: String) {
        viewModelScope.launch { settingsRepo.removeIgnoredKeyword(value) }
    }

    override fun onCleared() {
        super.onCleared()
        countdownJob?.cancel()
    }
}
